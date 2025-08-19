package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.AnimaXPlayer;
import com.lynx.animax.util.AnimaXLog;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.1Bfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215001Bfr extends BroadcastReceiver {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC2349141Gqj LIZ;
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

    public C2215001Bfr(TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj) {
        this.LIZ = textureViewSurfaceTextureListenerC2349141Gqj;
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
        AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb));
        AnimaXPlayer animaXPlayer = this.LIZ.f4926m;
        animaXPlayer.LIZIZ.LIZ.post(new Runnable() { // from class: X.1Bfs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("detect screen unlock, force redraw ");
                sb2.append(this);
                sb2.append(" run");
                AnimaXLog.LIZIZ("AnimaXView", StringBuilderCache.release(sb2));
                if (this.a.LIZ.getVisibility() == 0) {
                    this.a.LIZ.setVisibility(4);
                    this.a.LIZ.setVisibility(0);
                }
            }
        });
    }
}
