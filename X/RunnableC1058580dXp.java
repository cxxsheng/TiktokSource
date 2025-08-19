package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0dXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1058580dXp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC1059230dYs a;

    public RunnableC1058580dXp(ViewTreeObserverOnGlobalLayoutListenerC1059230dYs viewTreeObserverOnGlobalLayoutListenerC1059230dYs) {
        this.a = viewTreeObserverOnGlobalLayoutListenerC1059230dYs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1052230dNa.LIZJ("KeyboardPopupWindow: show");
        ViewTreeObserverOnGlobalLayoutListenerC1059230dYs viewTreeObserverOnGlobalLayoutListenerC1059230dYs = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC1059230dYs, viewTreeObserverOnGlobalLayoutListenerC1059230dYs.b, 0, 0, 0);
    }
}
