package X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0z3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1885520z3b implements InterfaceC1884840z2V {
    public final /* synthetic */ C1884810z2S LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ ImageRequest LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ SimpleDraweeView LJ;

    @Override // X.InterfaceC1884840z2V
    public final void decodeResult(Bitmap bitmap) {
        ScalingUtils.ScaleType actualImageScaleType;
        if (bitmap != null) {
            int targetWidth = this.LIZ.getTargetWidth();
            int targetHeight = this.LIZ.getTargetHeight();
            if (this.LJ.getHierarchy() != null) {
                actualImageScaleType = this.LJ.getHierarchy().getActualImageScaleType();
            } else {
                actualImageScaleType = ScalingUtils.ScaleType.FIT_CENTER;
            }
            final C1620730sAW c1620730sAW = new C1620730sAW(bitmap, targetWidth, targetHeight, actualImageScaleType);
            if (this.LJ.getRootView() != null) {
                TimonTransmit.android_view_View_post(this.LJ, new Runnable() { // from class: X.0z3e
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        C1885520z3b c1885520z3b = this.b;
                        long j = jUptimeMillis - c1885520z3b.LIZIZ;
                        ImageRequest imageRequest = c1885520z3b.LIZJ;
                        if (imageRequest != null) {
                            imageRequest.setPreviewDecodeTime(j);
                            this.b.LIZJ.setPreviewDecodeEnd(SystemClock.uptimeMillis());
                        }
                        this.b.LJ.getHierarchy().setPlaceholderImage(c1620730sAW, ScalingUtils.ScaleType.FIT_XY);
                    }
                });
                return;
            }
            ImageRequest imageRequest = this.LIZJ;
            if (imageRequest == null) {
                return;
            }
            imageRequest.setPreviewError(this.LIZLLL);
        }
    }

    public C1885520z3b(SimpleDraweeView simpleDraweeView, C1884810z2S c1884810z2S, long j, ImageRequest imageRequest, String str) {
        this.LJ = simpleDraweeView;
        this.LIZ = c1884810z2S;
        this.LIZIZ = j;
        this.LIZJ = imageRequest;
        this.LIZLLL = str;
    }
}
