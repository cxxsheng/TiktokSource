package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishThumbnailContainer;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U3Y, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U3Y extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C752010TVc> a = new ArrayList(0);
    public C0TJN b;
    public C0TJO c;
    public View.OnClickListener d;
    public InterfaceC766370Tv6 e;
    public View.OnClickListener f;
    public Integer g;
    public boolean h;
    public float i;
    public final /* synthetic */ ImagePublishThumbnailContainer j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.h) {
            return this.a.size() + 1;
        }
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.h && i == this.a.size()) {
            return 2;
        }
        return 1;
    }

    public C0U3Y(ImagePublishThumbnailContainer imagePublishThumbnailContainer) {
        Boolean bool;
        this.j = imagePublishThumbnailContainer;
        boolean z = false;
        if (imagePublishThumbnailContainer.getAddButtonListLast() && ((bool = imagePublishThumbnailContainer.n) == null || !bool.booleanValue())) {
            z = true;
        }
        this.h = z;
        this.i = 1.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0335, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m_u_res_0x7f0a5973);
            ImagePublishThumbnailContainer imagePublishThumbnailContainer = this.j;
            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            imageView.getLayoutParams().width = imagePublishThumbnailContainer.getThumbnailItemSize();
            imageView.getLayoutParams().height = imagePublishThumbnailContainer.getThumbnailItemSize();
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            C2268221DjV.LIZ().getUiService().getClass();
            if (TiktokSkinHelper.isNightMode()) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0806f0);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                builderNewBuilder.cornersRadius(UIUtils.dip2Px(context, 8.0f));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            } else {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0806ef);
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
                Context context2 = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                builderNewBuilder2.cornersRadius(UIUtils.dip2Px(context2, 8.0f));
                lightenImageRequestBuilderLoad2.circle(builderNewBuilder2.build());
                lightenImageRequestBuilderLoad2.intoImageView(imageView);
                lightenImageRequestBuilderLoad2.display();
            }
            return new RecyclerView.ViewHolder(viewGroup) { // from class: X.0U3g
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewGroup);
                    Intrinsics.checkNotNullParameter(viewGroup, "itemView");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0336, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.lim);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = this.j.getThumbnailItemSize();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = this.j.getThumbnailItemSize();
        return new C0U3T(frameLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0357  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(final androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0U3Y.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
