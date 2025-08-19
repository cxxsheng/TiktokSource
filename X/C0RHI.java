package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Banner;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHI, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RHI extends PagerAdapter {
    public final C0QPR a;
    public List<? extends Banner> b;
    public final LinkedList<View> c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<? extends Banner> list = this.b;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    public C0RHI(C2259451DOy innerListener) {
        Intrinsics.checkNotNullParameter(innerListener, "innerListener");
        this.a = innerListener;
        this.c = new LinkedList<>();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C0QRN c0qrn;
        Intrinsics.checkNotNullParameter(container, "container");
        if (!this.c.isEmpty()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = this.c.removeFirst();
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            int i2 = C0QRN.f;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d1e3d, container, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            c0qrn = new C0QRN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(c0qrn);
        } else {
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.MusicBannerViewHolder2");
            c0qrn = (C0QRN) tag;
        }
        if (getCount() > 0) {
            List<? extends Banner> list = this.b;
            Intrinsics.checkNotNull(list);
            final Banner banner = list.get(i);
            c0qrn.e = banner;
            if (banner != null && banner.getBannerUrl() != null) {
                UrlModel bannerUrl = banner.getBannerUrl();
                Intrinsics.checkNotNull(bannerUrl);
                if (!C410370FwG.LIZ(bannerUrl.getUrlList())) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(banner.getBannerUrl()));
                    lightenImageRequestBuilderLoad.LJIILIIL = 375;
                    lightenImageRequestBuilderLoad.LJIILJJIL = 90;
                    int[] iArr = c0qrn.c;
                    if (iArr.length == 2) {
                        lightenImageRequestBuilderLoad.LJIIJ = iArr[0];
                        lightenImageRequestBuilderLoad.LJIIJJI = iArr[1];
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.callerId("MusicBannerViewHolder");
                        lightenImageRequestBuilderLoad.into(c0qrn.b);
                        lightenImageRequestBuilderLoad.display();
                    } else {
                        throw new IllegalArgumentException("Lighten:the array size must be 2, first is width, second is height");
                    }
                }
            }
            c0qrn.d = i;
            ViewCompat.setAccessibilityDelegate(c0qrn.b, new AccessibilityDelegateCompat() { // from class: X.0RIZ
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    String title;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    Banner banner2 = banner;
                    if (banner2 != null) {
                        title = banner2.getTitle();
                    } else {
                        title = null;
                    }
                    info.setText(title);
                }
            });
        }
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        View view = (View) object;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        this.c.add(view);
    }
}
