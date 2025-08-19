package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMNewShootTogetherDetailDialog;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569790MGg {
    public static IMNewShootTogetherDetailDialog LIZ(FragmentActivity activity, final IExternalSTService.AIPhotoDetailParticipateParams param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMNewShootTogetherCardDetailDialog, param=");
        sb.append(param);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        IMNewShootTogetherDetailDialog iMNewShootTogetherDetailDialog = new IMNewShootTogetherDetailDialog();
        iMNewShootTogetherDetailDialog.setInnerParams(param);
        iMNewShootTogetherDetailDialog.setStatusUpdateCallback(new InterfaceC420260GTd() { // from class: X.0Gmo
            @Override // X.InterfaceC420260GTd
            public final boolean LIZ(int i, IMNewShootTogetherDetailDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                InterfaceC420260GTd onStatusUpdate = param.getOnStatusUpdate();
                if (onStatusUpdate != null && onStatusUpdate.LIZ(i, dialog)) {
                    return true;
                }
                return false;
            }
        });
        iMNewShootTogetherDetailDialog.setIActionCallback(new InterfaceC1250704oA() { // from class: X.0MGn
            @Override // X.InterfaceC1250704oA
            public final void LIZIZ() {
                Function0<Unit> dismissAction = param.getDismissAction();
                if (dismissAction != null) {
                    dismissAction.invoke();
                }
            }

            @Override // X.InterfaceC1250704oA
            public final void LIZLLL() {
                Function0<Unit> shareAction = param.getShareAction();
                if (shareAction != null) {
                    shareAction.invoke();
                }
            }

            @Override // X.InterfaceC1250704oA
            public final void LIZ(Function0<Unit> dismissCallback) {
                Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
                param.getBtnClickAction().invoke(dismissCallback);
            }

            @Override // X.InterfaceC1250704oA
            public final void LIZJ(Function0<Unit> dismissCallback) {
                Intrinsics.checkNotNullParameter(dismissCallback, "dismissCallback");
                Function1<Function0<Unit>, Unit> participateAction = param.getParticipateAction();
                if (participateAction != null) {
                    participateAction.invoke(dismissCallback);
                }
            }
        });
        try {
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            C1389640m9n.LIZ(supportFragmentManager, iMNewShootTogetherDetailDialog, "open");
            return iMNewShootTogetherDetailDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.imn2", "op", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMNewShootTogetherDetailDialog show dialog error ");
            sb2.append(e.getMessage());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return iMNewShootTogetherDetailDialog;
        }
    }
}
