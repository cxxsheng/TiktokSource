package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend;
import com.ss.android.ugc.aweme.recuserdialog.IRecommendDialogService;
import com.ss.android.ugc.aweme.service.RelationServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0fpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146260fpF implements IMergeMiniGameGardenTaskDepend {
    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend
    public final boolean checkContactsGrantStatus() {
        if (C19343610fH.LIZIZ.LIZIZ().LIZLLL() != 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend
    public final boolean applyContactsPermission() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LIZ(null, "permission_enter");
        C0W3K c0w3kLIZIZ = C19343610fH.LIZIZ.LIZIZ();
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_minigame_garden_task_request_permission");
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ("mini_game");
        C0W32 c0w32 = new C0W32(currentActivity, tokenCertWith, c1146250fpE.LIZ());
        c0w32.LIZLLL = 2;
        c0w32.LJFF = false;
        c0w32.LJI = false;
        c0w32.LJ = new InterfaceC19353310gq() { // from class: X.0fpG
            @Override // X.InterfaceC19353310gq
            public final void onFail() {
                booleanRef.element = false;
                C1146260fpF c1146260fpF = this;
                Boolean bool = Boolean.FALSE;
                c1146260fpF.getClass();
                C1146260fpF.LIZ(bool, "permission_result");
            }

            @Override // X.InterfaceC19353310gq
            public final void onSuccess() {
                booleanRef.element = true;
                C1146260fpF c1146260fpF = this;
                Boolean bool = Boolean.TRUE;
                c1146260fpF.getClass();
                C1146260fpF.LIZ(bool, "permission_result");
            }
        };
        c0w3kLIZIZ.LJI(c0w32.LIZ());
        return booleanRef.element;
    }

    public static void LIZ(Boolean bool, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_garden_game_task");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str);
        if (bool != null) {
            if (bool.booleanValue()) {
                str2 = "confirm";
            } else {
                str2 = "deny";
            }
            eventMapBuilderNewBuilder.appendParam("status", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_permission", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameGardenTaskDependImpl", "com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.MiniGameGardenTaskDependImpl", "mobContractDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameGardenTaskDepend
    public final void openRecommendFriends(Context context, final IMergeMiniGameGardenTaskDepend.OnGardenDialogDismissListener onGardenDialogDismissListener) {
        Context context2;
        if (context instanceof FragmentActivity) {
            context2 = context;
        } else {
            context2 = null;
        }
        if (context2 != null) {
            IRecommendDialogService recommendDialogService = RelationServiceImpl.createIRelationServicebyMonsterPlugin(false).getRecommendDialogService();
            if (recommendDialogService != null) {
                recommendDialogService.LIZ(new InterfaceC1145690foK() { // from class: X.0fpH
                    @Override // X.InterfaceC1145690foK
                    public final void LIZ(int i, String dataMsg) {
                        Intrinsics.checkNotNullParameter(dataMsg, "dataMsg");
                        IMergeMiniGameGardenTaskDepend.OnGardenDialogDismissListener onGardenDialogDismissListener2 = onGardenDialogDismissListener;
                        if (onGardenDialogDismissListener2 != null) {
                            boolean z = true;
                            if (i != 1) {
                                z = false;
                            }
                            onGardenDialogDismissListener2.onDismiss(z, dataMsg);
                        }
                    }
                }, (FragmentActivity) context);
                return;
            }
            return;
        }
        if (onGardenDialogDismissListener == null) {
            return;
        }
        onGardenDialogDismissListener.onDismiss(false, "");
    }
}
