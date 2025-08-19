package X;

import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.AlbumShowcaseStyle;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.search.view.SearchImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870030Xxu extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function1<Integer, Unit> a;
    public final Function1<Integer, Unit> b;
    public final AlbumShowcaseStyle c;
    public final boolean d;
    public List<? extends UrlModel> e;
    public final int f;
    public final int g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<? extends UrlModel> list = this.e;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return size + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int size;
        List<? extends UrlModel> list = this.e;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (i < size) {
            return this.f;
        }
        return this.g;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == this.f) {
            final View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d3030, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate);
            return new RecyclerView.ViewHolder(viewInflate) { // from class: X.0Xxw
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewInflate);
                    Intrinsics.checkNotNullParameter(viewInflate, "view");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3175, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Xxx
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        TextView textView;
        int size;
        UrlModel urlModel;
        ImageView imageView;
        SearchImageView searchImageView;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C870050Xxw) {
            List<? extends UrlModel> list = this.e;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (i >= size) {
                return;
            }
            List<? extends UrlModel> list2 = this.e;
            if (list2 != null && (urlModel = list2.get(i)) != null) {
                AlbumShowcaseStyle showcaseStyle = this.c;
                boolean z = this.d;
                holder.getClass();
                Intrinsics.checkNotNullParameter(showcaseStyle, "showcaseStyle");
                View view = holder.itemView;
                if (view != null && (searchImageView = (SearchImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_e_res_0x7f0a9eae)) != null) {
                    FrescoHelper.LIZJ(searchImageView, urlModel);
                    searchImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    searchImageView.setRadius(8.0f);
                    searchImageView.setDrawOutline(true);
                    searchImageView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(searchImageView.getContext(), R.color.__res_0x7f06001d));
                    searchImageView.getLayoutParams().width = (int) C085A.LIZIZ(showcaseStyle.getWidth());
                    searchImageView.getLayoutParams().height = (int) C085A.LIZIZ(showcaseStyle.getHeight());
                }
                View view2 = holder.itemView;
                if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xdr)) != null) {
                    if (z) {
                        imageView.setImageResource(R.drawable.__res_0x7f083048);
                        imageView.setVisibility(0);
                    } else {
                        imageView.setVisibility(8);
                    }
                }
                ISearchViewCheckShowService iSearchViewCheckShowServiceLJI = SearchViewCheckShowService.LJI();
                View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                iSearchViewCheckShowServiceLJI.LIZLLL(itemView, new Runnable() { // from class: X.0Xxv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.b.invoke(Integer.valueOf(i));
                    }
                });
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 24));
            return;
        }
        if ((holder instanceof C870060Xxx) && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.x_4_res_0x7f0a9ec8)) != null) {
            textView.setText(holder.itemView.getContext().getString(R.string.__res_0x7f112fea));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C870030Xxu(Function1<? super Integer, Unit> onItemClickListener, Function1<? super Integer, Unit> onShowLog, AlbumShowcaseStyle showcaseStyle, boolean z) {
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onShowLog, "onShowLog");
        Intrinsics.checkNotNullParameter(showcaseStyle, "showcaseStyle");
        this.a = onItemClickListener;
        this.b = onShowLog;
        this.c = showcaseStyle;
        this.d = z;
        this.f = 1;
        this.g = 2;
    }
}
