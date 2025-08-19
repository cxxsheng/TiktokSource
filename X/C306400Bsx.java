package X;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.base.ShowLoadingResultModel;
import com.bytedance.android.livesdk.utils.ProgressDialogUtil;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306400Bsx extends AbstractC306410Bsy<C306420Bsz, ShowLoadingResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Unit unit;
        Window window;
        Window window2;
        C306420Bsz params = (C306420Bsz) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        try {
            LiveLoadingDialog liveLoadingDialog = C306390Bsw.LIZ;
            if (liveLoadingDialog != null) {
                liveLoadingDialog.dismiss();
            }
            LiveLoadingDialog liveLoadingDialogLIZ = ProgressDialogUtil.LIZ(context2, strLIZ);
            C306390Bsw.LIZ = liveLoadingDialogLIZ;
            liveLoadingDialogLIZ.setCancelable(false);
            LiveLoadingDialog liveLoadingDialog2 = C306390Bsw.LIZ;
            if (liveLoadingDialog2 != null && (window2 = liveLoadingDialog2.getWindow()) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                C071L c071l = C071K.LIZJ;
                c071l.LIZ();
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1792);
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
                window2.setStatusBarColor(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window2, 0);
            }
            LiveLoadingDialog liveLoadingDialog3 = C306390Bsw.LIZ;
            if (liveLoadingDialog3 != null && (window = liveLoadingDialog3.getWindow()) != null) {
                window.setDimAmount(0.0f);
            }
            LiveLoadingDialog liveLoadingDialog4 = C306390Bsw.LIZ;
            if (liveLoadingDialog4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveLoadingDialog4);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.ut.loa11", "sloa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ShowLoadingResultModel showLoadingResultModel = new ShowLoadingResultModel();
        showLoadingResultModel.LIZ(ShowLoadingResultModel.Code.Success);
        showLoadingResultModel.LIZIZ("SUCCESS");
        finishWithResult(showLoadingResultModel);
    }
}
