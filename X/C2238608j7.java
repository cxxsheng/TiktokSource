package X;

import X.AbstractC2238508j6;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08j7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2238608j7<T extends UrlModel, VH extends AbstractC2238508j6<T>> extends RecyclerView.Adapter<VH> {
    public boolean b;
    public final List<T> a = new ArrayList();
    public int c = 1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (((ArrayList) this.a).size() > 1 && this.b) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c;
    }

    public final int getRealPosition(int i) {
        int size = ((ArrayList) this.a).size();
        if (size == 0) {
            return 0;
        }
        if (this.b) {
            return (i + size) % size;
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC2238508j6 holder = (AbstractC2238508j6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = ((ArrayList) this.a).get(getRealPosition(i));
        if (obj != null) {
            holder.h2(obj);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        AbstractC2238508j6<UrlModel> abstractC2238508j6;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            final SmartImageView smartImageView = new SmartImageView(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(-1, -1));
            abstractC2238508j6 = new AbstractC2238508j6<UrlModel>(smartImageView) { // from class: X.08j5
                public final View b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(smartImageView);
                    Intrinsics.checkNotNullParameter(smartImageView, "itemView");
                    this.b = smartImageView;
                }

                @Override // X.AbstractC2238508j6
                public final void h2(UrlModel urlModel) {
                    SmartImageView smartImageView2;
                    UrlModel data = urlModel;
                    Intrinsics.checkNotNullParameter(data, "data");
                    View view = this.b;
                    if ((view instanceof SmartImageView) && (smartImageView2 = (SmartImageView) view) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(data.getUrlList()));
                        lightenImageRequestBuilderLoad.LJIJJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b.getContext(), R.color.__res_0x7f06187b));
                        lightenImageRequestBuilderLoad.into(smartImageView2);
                        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                        builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                        lightenImageRequestBuilderLoad.display();
                        this.b.setOutlineProvider(null);
                    }
                }
            };
        } else {
            abstractC2238508j6 = null;
        }
        Intrinsics.checkNotNull(abstractC2238508j6, "null cannot be cast to non-null type VH of com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSwiperAdapter");
        return abstractC2238508j6;
    }
}
