package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.banner.BannerViewHolder;
import com.bytedance.dux.banner.IBannerViewHolderFactory;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419890GRs extends BannerViewHolder {
    public static final C0GXN i = new IBannerViewHolderFactory() { // from class: X.0GXN
        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final String getKey() {
            C0GXN c0gxn = C419890GRs.i;
            return "infini_avatar";
        }

        @Override // com.bytedance.dux.banner.IBannerViewHolderFactory
        public final BannerViewHolder newInstance(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            SmartCircleImageView smartCircleImageView = new SmartCircleImageView(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView, new ViewGroup.LayoutParams(-1, -1));
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilderNewInstance = GenericDraweeHierarchyBuilder.newInstance(parent.getContext().getResources());
            genericDraweeHierarchyBuilderNewInstance.setPlaceholderImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            RoundingParams roundingParams = new RoundingParams();
            roundingParams.setRoundAsCircle(true);
            roundingParams.setBorder(-1, TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            genericDraweeHierarchyBuilderNewInstance.setRoundingParams(roundingParams);
            smartCircleImageView.setHierarchy(genericDraweeHierarchyBuilderNewInstance.build());
            return new C419890GRs(smartCircleImageView);
        }
    };
    public final SmartCircleImageView h;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onDetach() {
        super.onDetach();
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        long autoSwitchIntervalMs;
        super.onSelect();
        InterfaceC941710aVK interfaceC941710aVK = this.c;
        if (interfaceC941710aVK != null) {
            autoSwitchIntervalMs = interfaceC941710aVK.getAutoSwitchIntervalMs();
        } else {
            autoSwitchIntervalMs = 5000;
        }
        delayPlayDone(autoSwitchIntervalMs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C419890GRs(SmartCircleImageView imageView) {
        super(imageView);
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        this.h = imageView;
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!(data instanceof C0GQK)) {
            return;
        }
        C0GQK c0gqk = (C0GQK) data;
        boolean z2 = false;
        if (c0gqk.a.getPath().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.h.getHierarchy().setPlaceholderImage((Drawable) null);
            AVFrescoHelper.bindImage(this.h, Uri.fromFile(C1898770zOy.LIZ(c0gqk.a.getPath(), false)).toString());
            return;
        }
        if (c0gqk.a.getUrl().length() > 0) {
            z2 = true;
        }
        int i2 = R.drawable.__res_0x7f08036c;
        if (z2) {
            GenericDraweeHierarchy hierarchy = this.h.getHierarchy();
            Context context = this.h.getContext();
            int gender = c0gqk.a.getGender();
            if (gender != 0) {
                if (gender == 1) {
                    i2 = R.drawable.__res_0x7f08036a;
                }
            } else {
                i2 = R.drawable.__res_0x7f08036b;
            }
            hierarchy.setPlaceholderImage(ContextCompat.getDrawable(context, i2));
            AVFrescoHelper.bindImage(this.h, c0gqk.a.getUrl());
            return;
        }
        this.h.getHierarchy().setPlaceholderImage((Drawable) null);
        int gender2 = c0gqk.a.getGender();
        if (gender2 != 0) {
            if (gender2 == 1) {
                i2 = R.drawable.__res_0x7f08036a;
            }
        } else {
            i2 = R.drawable.__res_0x7f08036b;
        }
        SmartCircleImageView smartCircleImageView = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(this.h.getContext().getPackageName());
        sb.append('/');
        sb.append(i2);
        AVFrescoHelper.bindImage(smartCircleImageView, Uri.parse(StringBuilderCache.release(sb)).toString());
    }
}
