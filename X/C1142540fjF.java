package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.PraiseDialogExperiment;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142540fjF extends AbstractC1142590fjK {
    public TransmitHandler d;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel params, CompletionBlock callback, XBridgePlatformType type) {
        IGoldBoosterService iGoldBoosterServiceLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            if (((Number) PraiseDialogExperiment.LIZ.getValue()).intValue() == 1) {
                if (this.d == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "WithDrawSuccessMethod_handle_mHandler");
                    this.d = transmitHandler;
                }
                if (C462610HyK.LIZ.LIZ == null && (iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ()) != null) {
                    iGoldBoosterServiceLIZ.initPraiseSDK(ApplicationHolder.getApplication());
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                AccountProxyService.userService().getCurUserId();
                IGoldBoosterService iGoldBoosterServiceLIZ2 = GoldBoosterDowngradeImpl.LIZ();
                if (currentActivity != null) {
                    C462600HyJ.LIZ.getClass();
                    ALog.e("WithDrawSuccessMethod", "tryShowPraiseDialog fail, not match local condition");
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1142620fjN.class);
                    InterfaceC1142620fjN interfaceC1142620fjN = (InterfaceC1142620fjN) xBaseModelCreateXModel;
                    interfaceC1142620fjN.setCode(-1);
                    interfaceC1142620fjN.setMsg("tryShowPraiseDialog fail, not match local condition");
                    callback.onFailure(-1, "tryShowPraiseDialog fail, not match local condition", (XBaseResultModel) xBaseModelCreateXModel);
                    if (iGoldBoosterServiceLIZ2 != null) {
                        iGoldBoosterServiceLIZ2.sendPraiseDialogCallbackEvent(0, "not match local condition");
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.idl4.wit", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryShowPraiseDialog fail: ");
            sb.append(e.getMessage());
            ALog.e("WithDrawSuccessMethod", StringBuilderCache.release(sb));
            XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1142620fjN.class);
            InterfaceC1142620fjN interfaceC1142620fjN2 = (InterfaceC1142620fjN) xBaseModelCreateXModel2;
            interfaceC1142620fjN2.setCode(-2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryShowPraiseDialog fail: ");
            sb2.append(e.getMessage());
            interfaceC1142620fjN2.setMsg(StringBuilderCache.release(sb2));
            callback.onFailure(-2, "tryShowPraiseDialog fail", (XBaseResultModel) xBaseModelCreateXModel2);
            IGoldBoosterService iGoldBoosterServiceLIZ3 = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ3 != null) {
                iGoldBoosterServiceLIZ3.sendPraiseDialogCallbackEvent(0, String.valueOf(e.getMessage()));
            }
        }
    }
}
