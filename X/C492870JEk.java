package X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.minigame.merge.miniapp.view.LaunchLoadingView;

/* renamed from: X.0JEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492870JEk implements BdpImageService.GetBitmapListener {
    public final /* synthetic */ LaunchLoadingView LIZ;

    public C492870JEk(LaunchLoadingView launchLoadingView) {
        this.LIZ = launchLoadingView;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService.GetBitmapListener
    public final void consume(String str, Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        C0J9U.LIZJ(new RunnableC492810JEe(this, bitmap), Math.max(0L, 2000 - (SystemClock.uptimeMillis() - this.LIZ.a.longValue())));
    }
}
