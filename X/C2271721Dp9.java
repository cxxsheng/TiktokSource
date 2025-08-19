package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.visionsearch.ui.image.WrappedImageLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271721Dp9 extends RecyclerView.ViewHolder implements InterfaceC2271991Dpa {
    public final float a;
    public final WrappedImageLayout b;
    public final WrappedImageLayout c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public C2271641Dp1 g;

    @Override // X.InterfaceC2271991Dpa
    public final WrappedImageLayout LLLIIIIL() {
        return this.c;
    }

    @Override // X.InterfaceC2271991Dpa
    public final void LJJLJ() {
        WrappedImageLayout wrappedImageLayout = this.c;
        C1893210zG0 c1893210zG0 = new C1893210zG0(1, null);
        wrappedImageLayout.getClass();
        C2271821DpJ.LIZLLL().LIZLLL(wrappedImageLayout.a, c1893210zG0);
    }

    @Override // X.InterfaceC2271991Dpa
    public final void LJLLI() {
        WrappedImageLayout wrappedImageLayout = this.c;
        C1893210zG0 c1893210zG0 = new C1893210zG0(0, null);
        wrappedImageLayout.getClass();
        C2271821DpJ.LIZLLL().LIZLLL(wrappedImageLayout.a, c1893210zG0);
    }

    @Override // X.InterfaceC2271991Dpa
    public final void setUserVisibleHint(boolean z) {
        WrappedImageLayout wrappedImageLayout = this.c;
        C1893210zG0 c1893210zG0 = new C1893210zG0(3, Boolean.valueOf(z));
        wrappedImageLayout.getClass();
        C2271821DpJ.LIZLLL().LIZLLL(wrappedImageLayout.a, c1893210zG0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2271721Dp9(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._11e_res_0x7f0ab611);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1pi_res_0x7f0ab433);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jt_res_0x7f0abfe5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        WrappedImageLayout wrappedImageLayout = (WrappedImageLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.c = wrappedImageLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k9o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.b = (WrappedImageLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.a = C0HK7.LIZIZ(itemView.getContext()) / 2;
        wrappedImageLayout.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L7
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 4.0f);
            }
        });
        wrappedImageLayout.setClipToOutline(true);
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1DpA
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                WrappedImageLayout wrappedImageLayout2 = this.a.c;
                C1893210zG0 c1893210zG0 = new C1893210zG0(2, Boolean.TRUE);
                wrappedImageLayout2.getClass();
                C2271821DpJ.LIZLLL().LIZLLL(wrappedImageLayout2.a, c1893210zG0);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LJJLJ();
                WrappedImageLayout wrappedImageLayout2 = this.a.c;
                C1893210zG0 c1893210zG0 = new C1893210zG0(2, Boolean.FALSE);
                wrappedImageLayout2.getClass();
                C2271821DpJ.LIZLLL().LIZLLL(wrappedImageLayout2.a, c1893210zG0);
            }
        });
    }
}
