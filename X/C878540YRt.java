package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.shortvideo.widget.ShapedRemoteImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0YRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878540YRt extends RecyclerView.Adapter<C878550YRu> {
    public final Context a;
    public final InterfaceC878570YRw b;
    public List<? extends Music> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return R.layout.__res_0x7f0d3088;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C878540YRt(Context context, InterfaceC878570YRw musicListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicListener, "musicListener");
        this.a = context;
        this.b = musicListener;
        List<? extends Music> listEmptyList = Collections.emptyList();
        Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList(...)");
        this.c = listEmptyList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new C878550YRu(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3088, p0), this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C878550YRu p0 = (C878550YRu) viewHolder;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Music item = this.c.get(i);
        Context activity = this.a;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        p0.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(activity, "activity");
        p0.g = item;
        p0.d.setText(String.valueOf(item.getMusicName()));
        final ShapedRemoteImageView draweeView = p0.c;
        final UrlModel coverMedium = item.getCoverMedium();
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        TimonTransmit.android_view_View_post(draweeView, new Runnable() { // from class: X.0YRv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (draweeView.getMeasuredHeight() > 0 && draweeView.getMeasuredWidth() > 0) {
                    RemoteImageView remoteImageView = draweeView;
                    FrescoHelper.LIZLLL(remoteImageView, coverMedium, remoteImageView.getMeasuredWidth(), draweeView.getMeasuredHeight(), null);
                } else {
                    FrescoHelper.LJIIJJI(coverMedium, draweeView);
                }
            }
        });
        TextView textView = p0.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0QY6.LIZ(item.getDuration() * 1000));
        sb.append(" / ");
        sb.append(C865630Xqo.LIZ(item.getUserCount()));
        sb.append(p0.itemView.getContext().getString(R.string.__res_0x7f11b5b0));
        textView.setText(StringBuilderCache.release(sb));
        ViewOnClickListenerC878510YRq viewOnClickListenerC878510YRq = p0.h;
        viewOnClickListenerC878510YRq.i = p0.g;
        viewOnClickListenerC878510YRq.LIZIZ();
        this.b.LIZLLL(i, item);
    }
}
