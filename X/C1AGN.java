package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGN, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AGN<Item> extends C1078600e47 {
    public final C2180391AEw<Item, ?, ?> b;
    public final C784040UiV c;

    public void h2(C1ADX c1adx) {
        if (c1adx == null) {
            this.c.LIZ.setVisibility(8);
        } else if (c1adx instanceof C1ADG) {
            this.c.LIZ(1);
        } else if (c1adx instanceof C1ADJ) {
            this.c.LIZ(3);
        } else if (c1adx instanceof C1ADF) {
            this.c.LIZ(0);
        } else if (c1adx instanceof C1ADH) {
            this.c.LIZ(2);
        }
        if (this.itemView.getVisibility() == 8) {
            if (this.itemView.getTag(R.id.jao) == null) {
                ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                this.itemView.setTag(R.id.jao, Integer.valueOf(layoutParams.height));
                this.itemView.setTag(R.id.jap, Integer.valueOf(layoutParams.width));
                layoutParams.height = 0;
                layoutParams.width = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
                return;
            }
            return;
        }
        if (this.itemView.getTag(R.id.jao) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
        Object tag = this.itemView.getTag(R.id.jao);
        if (tag != null) {
            layoutParams2.height = ((Integer) tag).intValue();
            Object tag2 = this.itemView.getTag(R.id.jap);
            if (tag2 != null) {
                layoutParams2.width = ((Integer) tag2).intValue();
                this.itemView.setTag(R.id.jao, null);
                this.itemView.setTag(R.id.jap, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1AGN(View view, C2180391AEw<Item, ?, ?> manager) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.b = manager;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.c = new C784040UiV(itemView);
    }
}
