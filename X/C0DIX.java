package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.api.accessibility.AccessibilityDelegateCompatImpl;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.shopping.product.flow.banner.VideoBannerHolder;
import com.bytedance.android.shopping.widget.RemoteRoundImageView;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIX extends RecyclerView.Adapter<C341030DIk> {
    public List<? extends ECUrlModel> a;
    public ECUrlModel b;
    public C0DJM c;
    public final C340950DIc d = new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DIc
        {
            super(null, "bind_product_flow_card", 1);
        }

        @Override // X.AbstractViewOnClickListenerC324150CgU
        public final void LIZ(View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            C0DJM c0djm = this.g.c;
            if (c0djm != null) {
                Object tag = v.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                ((Integer) tag).intValue();
                c0djm.LIZ(v);
            }
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<? extends ECUrlModel> list = this.a;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return 0 + size + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == getItemCount() - 1) {
            return 2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0ca9, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C340980DIf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d34f6, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new C341040DIl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d91, parent, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.d);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new VideoBannerHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d35, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, this.d);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        return new C340980DIf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ECUrlModel eCUrlModel;
        List<String> urlList;
        ECUrlModel eCUrlModel2;
        List<String> urlList2;
        C341030DIk bannerHolder = (C341030DIk) viewHolder;
        Intrinsics.checkNotNullParameter(bannerHolder, "bannerHolder");
        boolean z = false;
        List<String> urlList3 = null;
        Object[] objArr = 0;
        if (bannerHolder instanceof C340980DIf) {
            List<? extends ECUrlModel> list = this.a;
            if (list != null) {
                eCUrlModel = list.get(i);
            } else {
                eCUrlModel = null;
            }
            C340980DIf c340980DIf = (C340980DIf) bannerHolder;
            ECUrlModel eCUrlModel3 = this.b;
            View view = c340980DIf.b;
            if (view != null) {
                AccessibilityDelegateCompatImpl accessibilityDelegateCompatImpl = new AccessibilityDelegateCompatImpl(view, null, null, 6, null);
                accessibilityDelegateCompatImpl.b = "商品大图";
                ViewCompat.setAccessibilityDelegate(view, accessibilityDelegateCompatImpl);
            }
            ECDraweeView eCDraweeView = c340980DIf.a;
            C1886380z4z c1886380z4z = new C1886380z4z("ec_goods_feed", "ec_goods_feed_banner");
            c1886380z4z.recordBizCategory("ec_goods_feed_enable_preconnect", Integer.valueOf(!ECSettingKeys.getEC_INFLOW_ENABLE_PRECONNECT().isEmpty() ? 1 : 0));
            ImageExtensionsKt.LJJIIZ(eCDraweeView, c1886380z4z);
            ECDraweeView eCDraweeView2 = c340980DIf.a;
            if (eCUrlModel != null) {
                urlList = eCUrlModel.getUrlList();
            } else {
                urlList = null;
            }
            ImagePosition imagePosition = ImagePosition.GOODS_HEADER;
            int i2 = 28;
            ECFrescoHelper.bindImage(eCDraweeView2, eCUrlModel, new C331150Crm((List) urlList, imagePosition.getValue(), (Function0) (objArr == true ? 1 : 0), z, i2));
            if (eCUrlModel3 != null && (urlList2 = eCUrlModel3.getUrlList()) != null && (!urlList2.isEmpty()) && i == 0) {
                c340980DIf.c.setVisibility(0);
                RemoteRoundImageView remoteRoundImageView = c340980DIf.c;
                if (eCUrlModel != null) {
                    urlList3 = eCUrlModel.getUrlList();
                }
                ECFrescoHelper.bindImage(remoteRoundImageView, eCUrlModel3, new C331150Crm((List) urlList3, imagePosition.getValue(), (Function0) null, false, i2));
            } else {
                c340980DIf.c.setVisibility(8);
            }
            List<? extends ECUrlModel> list2 = this.a;
            if (list2 != null && (eCUrlModel2 = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list2, i + 1)) != null) {
                ECFrescoHelper.requestImage(eCUrlModel2, new ECFrescoHelper.Callback() { // from class: X.0DIg
                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onFailure(Exception exc) {
                    }

                    @Override // com.bytedance.android.ec.core.utils.ECFrescoHelper.Callback
                    public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                        if (dataSource != null) {
                            dataSource.close();
                        }
                    }
                });
            }
        } else if (bannerHolder instanceof VideoBannerHolder) {
            VideoBannerHolder videoBannerHolder = (VideoBannerHolder) bannerHolder;
            videoBannerHolder.b.setVisibility(0);
            ECVideoPlayer eCVideoPlayer = videoBannerHolder.a;
            if (eCVideoPlayer != null) {
                eCVideoPlayer.LJIILLIIL(false);
            }
            videoBannerHolder.c.setMute(false);
            ECFrescoHelper.bindImage(videoBannerHolder.b, (String) null, -1, -1);
        }
        bannerHolder.itemView.setTag(Integer.valueOf(i));
    }
}
