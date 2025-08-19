package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E6P, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E6P extends AnnieHybridComponentDelegate {
    public final /* synthetic */ BannerWidget LIZJ;

    @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
    public final void LIZ(HybridCard hybridCard, String str) {
        String str2 = String.format("initBannerView, onLoadFailed failed, bannerId: %s, errMsg: %s", Arrays.copyOf(new Object[]{Long.valueOf(this.LIZJ.b), str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ALogger.e("BannerWidget", str2);
        ViewGroup viewGroup = this.LIZJ.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view = this.LIZJ.c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
    public final void LIZIZ(HybridCard hybridCard, View view, int i) {
        String str = String.format("initBannerView, onViewCreated success, bannerId: %s", Arrays.copyOf(new Object[]{Long.valueOf(this.LIZJ.b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ALogger.i("BannerWidget", str);
        ViewGroup viewGroup = this.LIZJ.containerView;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.LIZJ.containerView;
        if (viewGroup2 != null) {
            viewGroup2.addView(hybridCard);
        }
        ViewGroup viewGroup3 = this.LIZJ.containerView;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        View view2 = this.LIZJ.c;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.LIZJ.Jg();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1E6P(BannerWidget bannerWidget, Context context, Uri uri, int i) {
        super(context, uri, i);
        this.LIZJ = bannerWidget;
        Intrinsics.checkNotNull(context);
    }
}
