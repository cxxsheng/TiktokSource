package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QzD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692480QzD extends RecyclerView.ViewHolder implements InterfaceC692490QzE {
    public final ImageView a;
    public final StyleTextView b;
    public final View c;
    public final ImageView d;
    public final View e;
    public final /* synthetic */ C692470QzC f;

    @Override // X.InterfaceC692490QzE
    public final void l() {
        this.a.setVisibility(8);
        StyleTextView styleTextView = this.b;
        Context context = styleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        styleTextView.setText(h2(context));
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        this.e.setVisibility(0);
        LLLIIII(0.0f);
        LLLLZLLLI(0.34f);
        setScale(1.0f);
    }

    @Override // X.InterfaceC692490QzE
    public final void LLLIIII(float f) {
        this.d.setAlpha(f);
    }

    @Override // X.InterfaceC692490QzE
    public final void LLLLZLLLI(float f) {
        this.itemView.setAlpha(f);
    }

    @Override // X.InterfaceC692490QzE
    public final void setScale(float f) {
        this.itemView.setScaleX(f);
        this.itemView.setScaleY(f);
    }

    public final String h2(Context context) {
        String string = context.getString(R.string.__res_0x7f117a50);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Object[] objArr = new Object[1];
        List<C692500QzF> list = this.f.a;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("models");
            list = null;
        }
        objArr[0] = Float.valueOf(list.get(getAdapterPosition()).LIZ);
        String str = String.format(string, Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // X.InterfaceC692490QzE
    public final void A(boolean z) {
        float f;
        this.a.setVisibility(0);
        List<C692500QzF> list = this.f.a;
        List<C692500QzF> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("models");
            list = null;
        }
        if (list.get(getAdapterPosition()).LIZJ != null) {
            ImageView imageView = this.a;
            List<C692500QzF> list3 = this.f.a;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("models");
            } else {
                list2 = list3;
            }
            imageView.setImageBitmap(list2.get(getAdapterPosition()).LIZJ);
        }
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        this.e.setVisibility(8);
        float f2 = 0.0f;
        float f3 = 1.0f;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        LLLIIII(f);
        if (!z) {
            f2 = 1.0f;
        }
        LLLLZLLLI(f2);
        if (z) {
            f3 = 1.1f;
        }
        setScale(f3);
    }

    @Override // X.InterfaceC692490QzE
    public final void LLIIJLIL(boolean z) {
        float f;
        this.a.setVisibility(8);
        StyleTextView styleTextView = this.b;
        Context context = styleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        styleTextView.setText(h2(context));
        this.b.setVisibility(0);
        this.c.setVisibility(0);
        this.e.setVisibility(8);
        LLLIIII(0.0f);
        float f2 = 1.0f;
        if (z) {
            f = 0.34f;
        } else {
            f = 1.0f;
        }
        LLLLZLLLI(f);
        if (!z) {
            f2 = 1.1f;
        }
        setScale(f2);
    }

    @Override // X.InterfaceC692490QzE
    public final void n1(boolean z, boolean z2) {
        this.f.LLLLIL(getLayoutPosition(), this, z, z2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C692480QzD(C692470QzC c692470QzC, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = c692470QzC;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mz8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._29n_res_0x7f0abdab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ba8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nhw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bbx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}
