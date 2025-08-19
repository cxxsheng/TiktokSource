package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20805216Mt extends SimpleCustomPopViewTask {
    public static volatile boolean b;
    public String a = "";

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        CrashlyticsWrapper.log("LuckyFissonReflow", "LuckyFissonReflowDialog#canShowWithOtherTriggerPop() called; return false");
        return false;
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyFissonReflowDialog#dismiss() popUpUrl dismiss currentContainerId = [");
        sb.append(this.a);
        sb.append(']');
        CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb));
        String str = this.a;
        if (str != null) {
            BulletSdk.INSTANCE.close(str, "default_bid");
            this.a = "";
        }
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyFissonReflowDialog#onPopViewStateChanged() called; fromState = ");
        sb.append(fromState);
        sb.append(", toState = ");
        sb.append(toState);
        CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(C19507211Dn.LIZIZ)) {
            CrashlyticsWrapper.log(5, "LuckyFissonReflow", "LuckyFissonReflowDialog#onPopViewStateChanged() dialogUrl is null");
        } else {
            CrashlyticsWrapper.log("LuckyFissonReflow", "LuckyFissonReflowDialog#onPopViewStateChanged() 状态没被拦截");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.16Mv, java.lang.Runnable] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        String str = C19507211Dn.LIZIZ;
        if (TextUtils.isEmpty(str)) {
            CrashlyticsWrapper.log(5, "LuckyFissonReflow", "LuckyFissonReflowDialog#LuckyFissonReflow#showPopView() dialogUrl is null");
            return;
        }
        CrashlyticsWrapper.log(4, "LuckyFissonReflow", "LuckyFissonReflowDialog#showPopView() dialogRequest.show");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "LuckyReflowDialogTaskNew_showPopView_handle");
        final TransmitHandler transmitHandler2 = transmitHandler;
        final ?? r5 = new Runnable() { // from class: X.16Mv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckyFissonReflowDialog#showPopView() 延迟处理sdk的弹窗callback的问题，hasDialogCallback = ");
                sb.append(C20805216Mt.b);
                CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb));
                if (!C20805216Mt.b) {
                    CrashlyticsWrapper.log(5, "LuckyFissonReflow", "LuckyFissonReflowDialog#showPopView() 超时没有回调，手动触发给端上回调 wrapper.onDismissed()");
                    wrapper.LIZIZ();
                    C20805216Mt.b = true;
                }
            }
        };
        transmitHandler2.postDelayed(r5, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        b = false;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && currentActivity != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BulletSdk try to open, activity:");
            sb.append(currentActivity);
            CrashlyticsWrapper.log("LuckyFissonReflow", StringBuilderCache.release(sb));
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            Uri uriBuild = Uri.parse(str).buildUpon().build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
            routerOpenConfig.setUiLifecycleListener(new IBulletUILifecycleListener() { // from class: X.16Mu
                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadSuccess(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    CrashlyticsWrapper.log("LuckyFissonReflow", "LuckyFissonReflowDialog#showPopView() popUpUrl onLoadSucceed");
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onClose(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    CrashlyticsWrapper.log("LuckyFissonReflow", "LuckyFissonReflowDialog#showPopView() popUpUrl onClose");
                    C20805216Mt c20805216Mt = this.a;
                    Runnable runnable = r5;
                    C856600XcF c856600XcF = wrapper;
                    Handler handler = transmitHandler2;
                    c20805216Mt.getClass();
                    C20805216Mt.b = true;
                    c856600XcF.LIZIZ();
                    QmiHandler.removeCallbacks2(handler, runnable);
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onOpen(IBulletUIComponent component) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    this.a.a = ((AbsPopupFragment) component).containerID();
                    CrashlyticsWrapper.log("LuckyFissonReflow", "LuckyFissonReflowDialog#showPopView() popUpUrl onShow");
                    C20805216Mt c20805216Mt = this.a;
                    Runnable runnable = r5;
                    C856600XcF c856600XcF = wrapper;
                    Handler handler = transmitHandler2;
                    c20805216Mt.getClass();
                    C20805216Mt.b = true;
                    c856600XcF.LJ();
                    QmiHandler.removeCallbacks2(handler, runnable);
                }

                @Override // com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LuckyFissonReflowDialog#showPopView() popUpUrl onLoadFailed tr = [");
                    sb2.append(throwable.getMessage());
                    sb2.append(']');
                    CrashlyticsWrapper.log(5, "LuckyFissonReflow", StringBuilderCache.release(sb2));
                    C20805216Mt c20805216Mt = this.a;
                    Runnable runnable = r5;
                    C856600XcF c856600XcF = wrapper;
                    Handler handler = transmitHandler2;
                    c20805216Mt.getClass();
                    C20805216Mt.b = true;
                    c856600XcF.LIZIZ();
                    QmiHandler.removeCallbacks2(handler, runnable);
                }
            });
            bulletSdk.open(currentActivity, uriBuild, routerOpenConfig, "BDUG_BID");
            C19507211Dn.LIZIZ = "";
        }
    }
}
