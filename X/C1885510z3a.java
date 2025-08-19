package X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0z3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1885510z3a implements InterfaceC1885460z3V {
    public final /* synthetic */ InterfaceC1885430z3S LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ C1885490z3Y LIZJ;
    public final /* synthetic */ ImageRequest LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ SimpleDraweeView LJFF;

    @Override // X.InterfaceC1885460z3V
    public final void decodeResult(Bitmap bitmap) {
        ScalingUtils.ScaleType actualImageScaleType;
        if (bitmap != null) {
            InterfaceC1885430z3S interfaceC1885430z3S = this.LIZ;
            if (interfaceC1885430z3S != null) {
                interfaceC1885430z3S.LIZIZ(SystemClock.uptimeMillis() - this.LIZIZ, bitmap);
            }
            int width = this.LIZJ.getWidth();
            int height = this.LIZJ.getHeight();
            if (this.LJFF.getHierarchy() != null) {
                actualImageScaleType = this.LJFF.getHierarchy().getActualImageScaleType();
            } else {
                actualImageScaleType = ScalingUtils.ScaleType.FIT_CENTER;
            }
            final C1620730sAW c1620730sAW = new C1620730sAW(bitmap, width, height, actualImageScaleType);
            if (this.LJFF.getRootView() != null) {
                TimonTransmit.android_view_View_post(this.LJFF, new Runnable() { // from class: X.0z3d
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        C1885510z3a c1885510z3a = this.b;
                        long j = jUptimeMillis - c1885510z3a.LIZIZ;
                        ImageRequest imageRequest = c1885510z3a.LIZLLL;
                        if (imageRequest != null) {
                            imageRequest.setPreviewDecodeTime(j);
                            this.b.LIZLLL.setPreviewDecodeEnd(SystemClock.uptimeMillis());
                        }
                        this.b.LJFF.getHierarchy().setPlaceholderImage(c1620730sAW, ScalingUtils.ScaleType.FIT_XY);
                    }
                });
                return;
            }
            return;
        }
        ImageRequest imageRequest = this.LIZLLL;
        if (imageRequest == null) {
            return;
        }
        imageRequest.setPreviewError(this.LJ);
    }

    public C1885510z3a(SimpleDraweeView simpleDraweeView, InterfaceC1885430z3S interfaceC1885430z3S, long j, C1885490z3Y c1885490z3Y, ImageRequest imageRequest, String str) {
        this.LJFF = simpleDraweeView;
        this.LIZ = interfaceC1885430z3S;
        this.LIZIZ = j;
        this.LIZJ = c1885490z3Y;
        this.LIZLLL = imageRequest;
        this.LJ = str;
    }
}
