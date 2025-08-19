package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941910aVe extends BannerViewHolder {
    public static final C941900aVd h = new IBannerViewHolderFactory() { // from class: X.0aVd
        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final String getKey() {
            return "_stub";
        }

        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final BannerViewHolder newInstance(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View view = new View(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
            return new C941910aVe(view);
        }
    };

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C941910aVe(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
