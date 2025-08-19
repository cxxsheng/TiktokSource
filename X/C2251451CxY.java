package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.window.IDialogRequest;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.settings.LuckyDogDialogOptAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1CxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251451CxY extends SimpleCustomPopViewTask {
    public static volatile boolean a;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "canShowWithOtherTriggerPop() called; return false");
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LuckyDogDialogOptAB.LIZ()) {
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "canShowBySync() 新逻辑 return true，尝试触发激励SDK的弹窗");
            return true;
        }
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "canShowBySync() 开关关闭，返回false，走旧的逻辑");
        return false;
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPopViewStateChanged() called; fromState = ");
        sb.append(fromState);
        sb.append(", toState = ");
        sb.append(toState);
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", StringBuilderCache.release(sb));
        if (!LuckyDogDialogOptAB.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPopViewStateChanged() called; 实验没命中，走旧的逻辑 fromState = ");
            sb2.append(fromState);
            sb2.append(", toState = ");
            sb2.append(toState);
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onPopViewStateChanged() called; 命中实验，走新的逻辑，fromState = ");
        sb3.append(fromState);
        sb3.append(", toState = ");
        sb3.append(toState);
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", StringBuilderCache.release(sb3));
        IDialogRequest iDialogRequest = C2251421CxV.LIZIZ;
        if (iDialogRequest == null) {
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() dialogRequest为空了");
            return;
        }
        if (toState != PopViewState.ON_FAILED && toState != PopViewState.ON_IGNORED) {
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "onPopViewStateChanged() 状态没被拦截");
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onPopViewStateChanged() 被阻塞，走新的逻辑，延迟5秒触发; toState = ");
        sb4.append(toState);
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("onPopViewStateChanged_");
        sb5.append(toState);
        C2251421CxV.LIZ(StringBuilderCache.release(sb5), String.valueOf(iDialogRequest.LIZIZ()), iDialogRequest.LIZ());
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "LuckyDialogTaskNew_onPopViewStateChanged");
        transmitHandler.postDelayed(new Runnable() { // from class: X.1CxX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2251421CxV.LIZJ();
            }
        }, 5000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Cxa, java.lang.Runnable] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        if (!LuckyDogDialogOptAB.LIZ()) {
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() called; 命中旧的，return");
            wrapper.LIZIZ();
            return;
        }
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() called; 走实验新逻辑");
        final IDialogRequest iDialogRequest = C2251421CxV.LIZIZ;
        if (iDialogRequest == null) {
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() dialogRequest为空了");
            wrapper.LIZIZ();
            return;
        }
        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() dialogRequest.show");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "LuckyDialogTaskNew_showPopView_handle");
        final TransmitHandler transmitHandler2 = transmitHandler;
        final ?? r2 = new Runnable() { // from class: X.1Cxa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showPopView() 延迟处理sdk的弹窗callback的问题，hasDialogCallback = ");
                sb.append(C2251451CxY.a);
                C1147990fs2.LIZLLL("LuckyDialogRegistryNew", StringBuilderCache.release(sb));
                if (!C2251451CxY.a) {
                    C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() 超时没有回调，手动触发给端上回调wrapper.onDismissed()");
                    wrapper.LIZIZ();
                    C2251451CxY.a = true;
                    String strValueOf = String.valueOf(iDialogRequest.LIZIZ());
                    String strLIZ = iDialogRequest.LIZ();
                    JSONObject jSONObject = new JSONObject();
                    if (strValueOf == null) {
                        strValueOf = "";
                    }
                    try {
                        jSONObject.put("pop_id", strValueOf);
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        jSONObject.put("pop_key", strLIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckydog_dialog_callback_timeout", jSONObject, "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "onDialogCallbackTimeout", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                        C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "onDialogCallbackTimeout() luckydog_dialog_callback_timeout, params = " + jSONObject);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc9", "odical1tim2", "java/lang/Throwable", ProfileManager.VERSION);
                        C1147990fs2.LIZIZ("LuckyDialogRegistryNew", th.getLocalizedMessage());
                    }
                }
            }
        };
        transmitHandler2.postDelayed(r2, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        if (C2251421CxV.LIZJ > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - C2251421CxV.LIZJ;
        } else {
            jCurrentTimeMillis = -1;
        }
        String strValueOf = String.valueOf(iDialogRequest.LIZIZ());
        String strLIZ = iDialogRequest.LIZ();
        JSONObject jSONObject = new JSONObject();
        if (strValueOf == null) {
            strValueOf = "";
        }
        try {
            jSONObject.put("pop_id", strValueOf);
            if (strLIZ == null) {
                strLIZ = "";
            }
            jSONObject.put("pop_key", strLIZ);
            jSONObject.put("duration", jCurrentTimeMillis);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("luckydog_dialog_dy_show", jSONObject, "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDialogRegistryNew", "onDialogDyShow", "(Ljava/lang/String;Ljava/lang/String;J)V", "0");
            C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "onDialogDyShow() luckydog_dialog_dy_show, params = " + jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.awe1.luc9", "odidys", "java/lang/Throwable", ProfileManager.VERSION);
            C1147990fs2.LIZIZ("LuckyDialogRegistryNew", th.getLocalizedMessage());
        }
        a = false;
        iDialogRequest.show(new IDialogCallback() { // from class: X.1Cxb
            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
            public final void onDismiss() {
                C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() onDismiss wrapper.onDismissed()");
                C2251451CxY.a = true;
                wrapper.LIZIZ();
                QmiHandler.removeCallbacks2(transmitHandler2, r2);
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
            public final void onShow() {
                C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() onShow wrapper.onShowed()");
                C2251451CxY.a = true;
                wrapper.LJ();
                QmiHandler.removeCallbacks2(transmitHandler2, r2);
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback
            public final void onDialogNotShow() {
                C1147990fs2.LIZLLL("LuckyDialogRegistryNew", "showPopView() onDialogNotShow wrapper.onIgnored()");
                C2251451CxY.a = true;
                wrapper.LIZIZ();
                QmiHandler.removeCallbacks2(transmitHandler2, r2);
                C2251421CxV.LIZ("sdk_onDialogNotShow", String.valueOf(iDialogRequest.LIZIZ()), iDialogRequest.LIZ());
            }
        });
        C2251421CxV.LIZIZ = null;
    }
}
