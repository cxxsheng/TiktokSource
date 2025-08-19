package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2250801CwV implements JsEventSubscriber {
    public final /* synthetic */ BdpTransferActivity a;

    public C2250801CwV(BdpTransferActivity bdpTransferActivity) {
        this.a = bdpTransferActivity;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent js2NativeEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive event changeOrientation,orientation=");
        sb.append(js2NativeEvent.getParams().getString("orientation"));
        BdpLogger.i("BdpTransferActivity", StringBuilderCache.release(sb));
        boolean zEquals = "portrait".equals(js2NativeEvent.getParams().getString("orientation"));
        if (js2NativeEvent.getParams().getBoolean("needLoadingBg")) {
            BdpPool.runOnMain(new RunnableC2250811CwW(this, zEquals ? 1 : 0));
        } else {
            final int i = zEquals ? 1 : 0;
            BdpPool.runOnMain(new Runnable() { // from class: X.1CwU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpTransferActivity bdpTransferActivity = this.b.a;
                    C496700JTd c496700JTd = bdpTransferActivity.d;
                    if (c496700JTd != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(bdpTransferActivity.e, c496700JTd);
                        BdpTransferActivity bdpTransferActivity2 = this.b.a;
                        bdpTransferActivity2.d = null;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(bdpTransferActivity2, i);
                    }
                }
            });
        }
    }
}
