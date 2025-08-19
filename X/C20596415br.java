package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.view.coupon.ECNewCouponLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15br, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20596415br extends RecyclerView.ViewHolder {
    public final InterfaceC20597715c4 a;
    public final ECNewCouponLayout b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C20596415br(ViewGroup parentView, InterfaceC20597715c4 interfaceC20597715c4) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Context context = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0e17, parentView, false));
        this.a = interfaceC20597715c4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gx__res_0x7f0a30cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ECNewCouponLayout eCNewCouponLayout = (ECNewCouponLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = eCNewCouponLayout;
        eCNewCouponLayout.setCouponHandler(new InterfaceC560430Lri() { // from class: X.15c3
            @Override // X.InterfaceC560430Lri
            public final void Gf(C08NX c08nx) {
                InterfaceC20597715c4 interfaceC20597715c42 = this.LIZ.a;
                if (interfaceC20597715c42 != null) {
                    interfaceC20597715c42.Gf(c08nx);
                }
            }

            @Override // X.InterfaceC560430Lri
            public final void O9(C562240Lud coupon) {
                Intrinsics.checkNotNullParameter(coupon, "coupon");
                InterfaceC20597715c4 interfaceC20597715c42 = this.LIZ.a;
                if (interfaceC20597715c42 != null) {
                    interfaceC20597715c42.O9(coupon);
                }
            }
        });
    }
}
