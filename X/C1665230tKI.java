package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tKI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665230tKI extends AbstractC1664180tIb implements InterfaceC1661750tEg {
    public final View d;
    public final SmartImageView e;
    public final ImageView f;
    public boolean g;
    public ImageUrlStruct h;
    public Bitmap i;

    @Override // X.InterfaceC1661750tEg
    public final void onViewHolderSelected(int i) {
    }

    @Override // X.InterfaceC1661750tEg
    public final void onViewHolderUnSelected() {
    }

    @Override // X.InterfaceC1661750tEg
    public final View LIZIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1661750tEg
    public final Bitmap getBitmap() {
        Drawable drawable;
        BitmapDrawable bitmapDrawable;
        SmartImageView smartImageView = this.e;
        if (smartImageView != null) {
            drawable = smartImageView.getDrawable();
        } else {
            drawable = null;
        }
        if (!(drawable instanceof BitmapDrawable) || (bitmapDrawable = (BitmapDrawable) drawable) == null) {
            return null;
        }
        return bitmapDrawable.getBitmap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1665230tKI(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = view;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lgv);
        this.e = smartImageView;
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.mg7);
        smartImageView.setPlaceholderImage(R.drawable.__res_0x7f081464);
        View view2 = this.a;
        if (view2 != null) {
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060506));
        }
    }
}
