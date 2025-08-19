package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiVideoViewHolder;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZF, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZF extends BaseAdapter<Aweme> {
    public final C16H1 x;
    public final Map<Integer, WeakReference<C0WZH>> y;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0 && this.x.j.getVideoDarkMode()) {
            return 0;
        }
        return 1;
    }

    public C0WZF(C16H1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.x = viewModel;
        this.y = new LinkedHashMap();
        setShowFooter(true);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF");
        LLLLLJIL(R.string.__res_0x7f11226e);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C0WZH) {
            ((C0WZH) viewHolder).bindData(i);
            this.y.put(Integer.valueOf(i), new WeakReference<>(viewHolder));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2872, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_i_res_0x7f0a8549);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        if (i == 0) {
            layoutParams.height = (int) (UIUtils.getScreenWidth(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()) * 1.3333334f);
        } else {
            layoutParams.height = (int) (((UIUtils.getScreenWidth(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()) - ((int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 9.0f))) / 2) * 1.3333334f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        return new PoiVideoViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
    }
}
