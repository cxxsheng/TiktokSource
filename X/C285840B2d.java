package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.PlaceHolder;
import com.bytedance.android.live.ui.CenterScrollLayoutManager;
import com.bytedance.android.live.ui.FadingEdgeRecyclerview;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285840B2d extends RecyclerView.Adapter<C0B2R> {
    public static final /* synthetic */ int f = 0;
    public final RecyclerView a;
    public final C286060B2z b;
    public final Fragment c;
    public final C286050B2y d;
    public final LinkedList<FeedItem> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C0B2R holder = (C0B2R) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.l2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.e.size() <= i) {
            return -1;
        }
        return this.e.get(i).type;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0B2R viewHolder2 = (C0B2R) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        FeedItem feedItem = this.e.get(i);
        Intrinsics.checkNotNullExpressionValue(feedItem, "get(...)");
        viewHolder2.h2(i, feedItem);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), C285880B2h.LIZ(i), parent, false);
        if (i == 1) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C0B2X(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, this.a, this.d);
        }
        if (i == 24) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C0B2Y(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, this.a, this.d);
        }
        if (i == 11) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            final RecyclerView recyclerView = this.a;
            final C286050B2y c286050B2y = this.d;
            return new C0B2R(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, recyclerView, c286050B2y) { // from class: X.0B2e
                public final TextView j;

                @Override // X.C0B2R
                public final void l2() {
                }

                @Override // X.C0B2R
                public final void h2(int i2, FeedItem feedItem) {
                    String str;
                    Intrinsics.checkNotNullParameter(feedItem, "feedItem");
                    TextView textView = this.j;
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((char) 8212);
                        PlaceHolder placeHolder = feedItem.placeHolder;
                        if (placeHolder != null) {
                            str = placeHolder.msg;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        sb.append((char) 8212);
                        textView.setText(StringBuilderCache.release(sb));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, recyclerView, c286050B2y);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "rootView");
                    Intrinsics.checkNotNullParameter(this, "adapter");
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yds);
                }
            };
        }
        if (i == 10000) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            final RecyclerView recyclerView2 = this.a;
            final C286050B2y c286050B2y2 = this.d;
            return new C0B2R(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, recyclerView2, c286050B2y2) { // from class: X.0B2f
                public final LiveDoubleColorBallAnimationView j;

                @Override // X.C0B2R
                public final void l2() {
                }

                @Override // X.C0B2R
                public final void h2(int i2, FeedItem feedItem) {
                    Intrinsics.checkNotNullParameter(feedItem, "feedItem");
                    this.j.setVisibility(0);
                    this.j.startAnimate();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, recyclerView2, c286050B2y2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "rootView");
                    Intrinsics.checkNotNullParameter(this, "adapter");
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.history_loading_ball);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    this.j = (LiveDoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
            };
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        final RecyclerView recyclerView3 = this.a;
        final C286050B2y c286050B2y3 = this.d;
        return new C0B2R(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, recyclerView3, c286050B2y3) { // from class: X.0B2g
            @Override // X.C0B2R
            public final void h2(int i2, FeedItem feedItem) {
                Intrinsics.checkNotNullParameter(feedItem, "feedItem");
            }

            @Override // X.C0B2R
            public final void l2() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, recyclerView3, c286050B2y3);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "rootView");
                Intrinsics.checkNotNullParameter(this, "adapter");
                Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
            }
        };
    }

    public C285840B2d(FadingEdgeRecyclerview recyclerView, CenterScrollLayoutManager layoutManager, C286060B2z c286060B2z, Fragment fragment, C286050B2y c286050B2y) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = recyclerView;
        this.b = c286060B2z;
        this.c = fragment;
        this.d = c286050B2y;
        this.e = new LinkedList<>();
    }
}
