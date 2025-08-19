package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C342380DNp extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int d = 0;
    public final C1886380z4z a;
    public final SimpleDraweeView b;
    public final SimpleDraweeView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C342380DNp(View itemView, C1886380z4z c1886380z4z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c1886380z4z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sm__res_0x7f0a7b15);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sm4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(itemView, null, null, 6, null);
        accessibilityDelegateCompatImpl.setDescription("商品大图");
        ViewCompat.setAccessibilityDelegate(itemView, accessibilityDelegateCompatImpl);
    }
}
