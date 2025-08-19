package X;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1AMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2182431AMs extends RecyclerView.ViewHolder {
    public final ImageView a;
    public CloseableReference<CloseableBitmap> b;
    public final /* synthetic */ C2182411AMq c;

    public final void h2(Bitmap bitmap) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
        C2182411AMq c2182411AMq = this.c;
        int i = c2182411AMq.l % c2182411AMq.f4571m.LJ;
        int width = (bitmap.getWidth() * i) / this.c.f4571m.LJ;
        if (i != 0 && width > 0 && width < bitmap.getWidth()) {
            marginLayoutParams.width = i;
            this.a.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, bitmap.getHeight()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2182431AMs(C2182411AMq c2182411AMq, ViewGroup viewGroup) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1e3b, viewGroup, false));
        this.c = c2182411AMq;
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.npl);
    }

    public final void i2(CloseableReference<CloseableBitmap> closeableReference, boolean z) {
        Bitmap underlyingBitmap = closeableReference.get().getUnderlyingBitmap();
        if (underlyingBitmap != null && !underlyingBitmap.isRecycled() && this.a != null) {
            CloseableReference.closeSafely(this.b);
            this.b = closeableReference;
            this.a.setImageBitmap(underlyingBitmap);
            if (!z) {
                return;
            }
            h2(underlyingBitmap);
        }
    }
}
