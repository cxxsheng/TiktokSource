package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.cardentry.ProfileCardEntryServiceManger;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107N, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C107N extends C107W {
    public boolean f;

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.107O
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                String strLJIIL;
                C107N c107n = this.a;
                if (c107n.f) {
                    c107n.f = false;
                    ProfileCardEntryServiceManger profileCardEntryServiceMangerLJFF = ProfileCardEntryServiceManger.LJFF();
                    User curUser = AccountProxyService.userService().getCurUser();
                    profileCardEntryServiceMangerLJFF.getClass();
                    List<? extends CardEntry> listLIZLLL = ProfileCardEntryServiceManger.LIZLLL(curUser);
                    if (listLIZLLL == null || (strLJIIL = this.a.LJIIL(listLIZLLL)) == null) {
                        strLJIIL = "";
                    }
                    if (StringExtKt.isNotNullOrEmpty(strLJIIL)) {
                        this.a.LIZJ().setHintText(strLJIIL);
                    } else {
                        C107N c107n2 = this.a;
                        c107n2.LIZJ().setHintText(c107n2.LJ(R.string.__res_0x7f116d86));
                    }
                }
            }
        });
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, C107N.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileCardEntryServiceManger.LJFF().getClass();
        if (!C410370FwG.LIZ(ProfileCardEntryServiceManger.LIZ(user))) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_expand_service_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModule", "visibility", "(Lcom/ss/android/ugc/aweme/profile/model/User;)Z", "0");
            return true;
        }
        return false;
    }

    @Override // X.C107W
    public final void LJI(User user) {
        String strLJIIL;
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f116e77));
        LIZJ().setHintText(LJ(R.string.__res_0x7f116d86));
        ProfileCardEntryServiceManger.LJFF().getClass();
        List<? extends CardEntry> listLIZLLL = ProfileCardEntryServiceManger.LIZLLL(user);
        if (listLIZLLL == null || (strLJIIL = LJIIL(listLIZLLL)) == null) {
            strLJIIL = "";
        }
        if (StringExtKt.isNotNullOrEmpty(strLJIIL)) {
            LIZJ().setHintText(strLJIIL);
        }
    }

    public final String LJIIL(List<? extends CardEntry> list) {
        boolean z;
        if (C410370FwG.LIZ(list)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            CardEntry cardEntry = (CardEntry) it.next();
            EditPageInfoStruct editPageInfoStruct = cardEntry.editPageInfo;
            if (editPageInfoStruct != null) {
                Intrinsics.checkNotNull(editPageInfoStruct);
                if (editPageInfoStruct.title != null) {
                    EditPageInfoStruct editPageInfoStruct2 = cardEntry.editPageInfo;
                    Intrinsics.checkNotNull(editPageInfoStruct2);
                    sb.append(editPageInfoStruct2.title);
                    sb.append((char) 12289);
                }
            }
        }
        if (sb.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (sb.length() > 13) {
            sb.delete(13, sb.length());
            sb.append("...");
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        sb.delete(sb.length() - 1, sb.length());
        String string3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    public static void LJIIJJI(C107N c107n, View view) {
        String simpleName;
        c107n.getClass();
        TrackerAttributionWrapper.LIZLLL("edit_expand_service_click", "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModule", "com.ss.android.ugc.aweme.profile.edit.fragment.module.EditCardServiceItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_EditCardServiceItemModule__onClick$___twin___", "(Landroid/view/View;)V", "0");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c107n.LIZJ().getContext(), "//profile_edit_card_entry_v2");
        smartRouteBuildRoute.withParam("enter_method", "edit_profile");
        smartRouteBuildRoute.withParam("edit_mode", true);
        smartRouteBuildRoute.open();
        c107n.f = true;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c107n.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.mod.EditCardServiceItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_EditCardServiceItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
