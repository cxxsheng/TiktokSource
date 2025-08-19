package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y8Z, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y8Z extends RecyclerView.Adapter<C873420Y8b> {
    public static String h;
    public final Context a;
    public final boolean b;
    public final InterfaceC549410LZw c;
    public int d;
    public View e;
    public List<? extends Aweme> f;
    public SearchAdData g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return R.layout.__res_0x7f0d3037;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C873420Y8b(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3037, p0));
    }

    public static boolean LLLLJI(List oldList, List newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        if (oldList.size() != newList.size()) {
            return true;
        }
        int size = oldList.size();
        for (int i = 0; i < size; i++) {
            Aweme aweme = (Aweme) oldList.get(i);
            Aweme aweme2 = (Aweme) newList.get(i);
            if (aweme.isCompleted || !aweme2.isCompleted || !Intrinsics.areEqual(aweme.getAid(), aweme2.getAid())) {
                return true;
            }
        }
        return false;
    }

    public final void LLLLIL(int i, View view) {
        Aweme aweme = this.f.get(i);
        if (!aweme.isCompleted) {
            this.d = i;
            this.e = view;
            EventBusWrapper.post(new C873460Y8f(true));
            return;
        }
        this.d = -1;
        this.e = null;
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            DmtToast.makeNegativeToast(this.a, R.string.network_unavailable).show();
        } else {
            h = aweme.getAid();
            this.c.LIZJ(i, view, aweme, this.f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) throws Resources.NotFoundException {
        Long lValueOf;
        UrlModel labelThumb;
        Long lValueOf2;
        final C873420Y8b viewHolder2 = (C873420Y8b) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        final Aweme aweme = this.f.get(i);
        viewHolder2.c.setText(aweme.getDesc());
        TextView textView = viewHolder2.d;
        AwemeStatistics statistics = aweme.getStatistics();
        String str = null;
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getDiggCount());
        } else {
            lValueOf = null;
        }
        textView.setText(C865630Xqo.LIZ(C0G0D.LJII(lValueOf)));
        Drawable drawable = this.a.getResources().getDrawable(R.drawable.__res_0x7f085656);
        drawable.setBounds(0, (int) UIUtils.dip2Px(this.a, 0.5f), (int) UIUtils.dip2Px(this.a, 15.0f), (int) UIUtils.dip2Px(this.a, 15.5f));
        viewHolder2.d.setCompoundDrawables(drawable, null, null, null);
        Video video = aweme.getVideo();
        if (video != null) {
            labelThumb = video.getCover();
        } else {
            labelThumb = null;
        }
        if (labelThumb == null && aweme.getImageInfos() != null) {
            List<ImageInfo> imageInfos = aweme.getImageInfos();
            Intrinsics.checkNotNull(imageInfos);
            if (imageInfos.size() > 1) {
                List<ImageInfo> imageInfos2 = aweme.getImageInfos();
                Intrinsics.checkNotNull(imageInfos2);
                labelThumb = imageInfos2.get(0).getLabelThumb();
            }
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(labelThumb));
        lightenImageRequestBuilderLoad.callerId("AwemeCardListAdapter");
        lightenImageRequestBuilderLoad.into(viewHolder2.b);
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.a, new ACListenerS7S0101000_2(i, this, 22));
        if (this.b) {
            String strLIZJ = C207520162h.LIZJ(aweme.getCreateTime() * 1000, this.a);
            viewHolder2.e.setVisibility(0);
            viewHolder2.e.setText(strLIZJ);
        } else {
            viewHolder2.e.setVisibility(8);
        }
        C1192970h2a.LIZ(viewHolder2.itemView, new Runnable() { // from class: X.0Y8a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC549410LZw interfaceC549410LZw = this.a.c;
                int i2 = i;
                View itemView = viewHolder2.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                interfaceC549410LZw.LIZ(i2, itemView, aweme, this.a.f);
            }
        });
        if (this.g != null) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context context = this.a;
            SearchAdData searchAdData = this.g;
            if (searchAdData != null) {
                lValueOf2 = Long.valueOf(searchAdData.getCreativeId());
            } else {
                lValueOf2 = null;
            }
            String strValueOf = String.valueOf(lValueOf2);
            SearchAdData searchAdData2 = this.g;
            if (searchAdData2 != null) {
                str = searchAdData2.logExtra;
            }
            iFeedRawAdLogServiceLJLLI.LJJIJLIJ(context, strValueOf, str, String.valueOf(i + 1));
        }
    }

    public C0Y8Z(Context context, boolean z, SearchAwemeCardViewHolder listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = context;
        this.b = z;
        this.c = listener;
        this.d = -1;
        this.f = new ArrayList();
    }
}
