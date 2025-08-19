package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.canvas.KryptonLLog;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0IOA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IOA extends BroadcastReceiver {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC1778620wHB LIZ;
    public AsyncContext _async_context;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C0IOA(TextureViewSurfaceTextureListenerC1778620wHB textureViewSurfaceTextureListenerC1778620wHB) {
        this.LIZ = textureViewSurfaceTextureListenerC1778620wHB;
    }

    public final void LIZ(Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detect screen unlock, force redraw ");
        sb.append(this);
        KryptonLLog.i("KryptonCanvasView", StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UICanvasView$2_com_lynx_canvas_UICanvasView$2__onReceive$___twin___");
        transmitHandler.post(new Runnable() { // from class: X.0IOB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("detect screen unlock, force redraw ");
                sb2.append(this);
                sb2.append(" run");
                KryptonLLog.i("KryptonCanvasView", StringBuilderCache.release(sb2));
                if (this.a.LIZ.getVisibility() == 0) {
                    this.a.LIZ.setVisibility(4);
                    this.a.LIZ.setVisibility(0);
                }
            }
        });
    }
}
