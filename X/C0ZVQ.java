package X;

import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.ss.android.ugc.aweme.feed.wormhole.WormholePreview;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ZVQ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZVQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WormholePreview a;

    public C0ZVQ(WormholePreview wormholePreview) {
        this.a = wormholePreview;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WormholePreview wormholePreview;
        AbsPlayerWidget absPlayerWidget;
        C0ZV0 c0zv0;
        this.a.log("mSurviveCheckTask run...");
        WormholePreview wormholePreview2 = this.a;
        if (wormholePreview2.LIZIZ == 2) {
            wormholePreview2.log("mSurviveCheckTask exitWormhole");
            AbsPlayerWidget absPlayerWidget2 = this.a.LIZ;
            if (absPlayerWidget2 != null) {
                absPlayerWidget2.Hi(true);
            }
            WormholePreview wormholePreview3 = this.a;
            wormholePreview3.LIZIZ = 0;
            wormholePreview3.LJJI();
        }
        WormholePreview wormholePreview4 = this.a;
        Boolean bool = Boolean.FALSE;
        wormholePreview4.getClass();
        if (((Boolean) WormholePreview.LJII(bool, "live_preview_rts_preload_setting")).booleanValue() && (absPlayerWidget = (wormholePreview = this.a).LIZ) != null && (c0zv0 = wormholePreview.LJ) != null) {
            c0zv0.LIZIZ(absPlayerWidget);
        }
    }
}
