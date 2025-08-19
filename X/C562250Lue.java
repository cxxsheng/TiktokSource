package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C562250Lue implements InterfaceC2181211AIa {
    public final ImageView LIZ;

    @Override // X.InterfaceC2181211AIa
    public ViewGroup.LayoutParams LIZIZ(ViewGroup.LayoutParams layoutParams) {
        return layoutParams;
    }

    @Override // X.InterfaceC2181211AIa
    public final void LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        parent.addView(this.LIZ);
    }

    @Override // X.InterfaceC2181211AIa
    public void setBackground(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.LIZ.setBackground(drawable);
    }

    public C562250Lue(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView imageView = new ImageView(context);
        this.LIZ = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(-1, -1));
    }
}
