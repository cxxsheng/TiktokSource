package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873020Y6n extends SearchMultiVideoItemViewHolder {
    public static final int A = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 16.0f);
    public final InterfaceC872300Y3t k;
    public final C0Y11 l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2512m;
    public final C0B3T n;
    public final SearchVideoView o;
    public final LinearGradientDraweeView p;
    public final TextView q;
    public final SmartImageView r;
    public final SmartImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f2513t;
    public final View u;
    public Map<String, ? extends Object> v;
    public Aweme w;
    public ItemMobParam x;
    public final ViewOnClickListenerC872970Y6i y;
    public C872980Y6j z;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final ImageView j2() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final SearchVideoView l2() {
        return this.o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C873020Y6n(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager, C0B3T lynxCallback) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.k = mContainerStatusProvider;
        this.l = mPlayVideoObserver;
        this.f2512m = parent;
        this.n = lynxCallback;
        SearchVideoView searchVideoView = (SearchVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        this.o = searchVideoView;
        this.p = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t58);
        this.r = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t2y);
        this.s = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t2z);
        this.f2513t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.txr);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ttx);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        this.y = new ViewOnClickListenerC872970Y6i(context, c0y8u, lynxCallback);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0282  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(java.lang.String r12, com.ss.android.ugc.aweme.discover.model.SearchHorizontalData r13, java.util.Map<java.lang.String, ? extends java.lang.Object> r14, int r15, com.ss.android.ugc.aweme.search.mob.ItemMobParam r16, boolean r17, int r18, java.lang.Integer r19) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C873020Y6n.p2(java.lang.String, com.ss.android.ugc.aweme.discover.model.SearchHorizontalData, java.util.Map, int, com.ss.android.ugc.aweme.search.mob.ItemMobParam, boolean, int, java.lang.Integer):void");
    }
}
