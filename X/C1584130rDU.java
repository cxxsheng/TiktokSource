package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdk.widget.ui.subscribe.SubscribeExpressionSection;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1584130rDU extends RecyclerView.ViewHolder {
    public ExpressionSection a;
    public final /* synthetic */ C1584110rDS b;

    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h2(com.bytedance.android.livesdk.model.ExpressionSection r4) {
        /*
            r3 = this;
            java.lang.String r0 = "section"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3.a = r4
            X.0r1i r0 = X.C1635900sYz.LJIIJJI()
            if (r0 == 0) goto L6f
            X.04Zt r0 = r0.sQ0()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r0.getValue()
            X.0rDX r0 = (X.C1584160rDX) r0
            if (r0 == 0) goto L6f
            boolean r0 = r0.LJII
            r2 = 1
            if (r0 != r2) goto L6f
        L20:
            boolean r0 = r4 instanceof com.bytedance.android.livesdk.widget.ui.subscribe.SubscribeExpressionSection
            if (r0 == 0) goto L26
            if (r2 != 0) goto L38
        L26:
            android.view.View r1 = r3.itemView
            r0 = 2131384038(0x7f0a56e6, float:1.8388467E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.facebook.drawee.view.SimpleDraweeView r1 = (com.facebook.drawee.view.SimpleDraweeView) r1
            int r0 = r4.LIZIZ()
            r1.setImageResource(r0)
        L38:
            X.0rDS r0 = r3.b
            java.util.LinkedHashSet<java.lang.Integer> r1 = r0.f
            int r0 = r3.getAdapterPosition()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            r3.i2(r0)
            boolean r0 = r4.LIZ
            r1 = 2131383969(0x7f0a56a1, float:1.8388327E38)
            if (r0 == 0) goto L65
            if (r2 != 0) goto L5d
            android.view.View r0 = r3.itemView
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
        L5d:
            X.0rDV r0 = new X.0rDV
            r0.<init>()
            r4.LIZIZ = r0
            return
        L65:
            android.view.View r0 = r3.itemView
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
            goto L5d
        L6f:
            r2 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1584130rDU.h2(com.bytedance.android.livesdk.model.ExpressionSection):void");
    }

    public void i2(boolean z) {
        C0AY7 c0ay7;
        String str;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        C1584160rDX value;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ02;
        C1584160rDX value2;
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1162204ZtSQ02 = interfaceC1576830r1iLJIIJJI.sQ0()) != null && (value2 = interfaceC1162204ZtSQ02.getValue()) != null) {
            c0ay7 = value2.LJI;
        } else {
            c0ay7 = null;
        }
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI2 = C1635900sYz.LJIIJJI();
        boolean z2 = false;
        if (interfaceC1576830r1iLJIIJJI2 != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI2.sQ0()) != null && (value = interfaceC1162204ZtSQ0.getValue()) != null && value.LJII) {
            z2 = true;
        }
        if ((this.a instanceof SubscribeExpressionSection) && c0ay7 != null && z2) {
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mxn);
            if (z) {
                str = c0ay7.e;
            } else {
                str = c0ay7.f;
            }
            ImageLoader.LJIIJ(hSImageView, str);
        }
        this.itemView.setSelected(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1584130rDU(C1584110rDS c1584110rDS, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = c1584110rDS;
    }
}
