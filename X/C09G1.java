package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.09G1, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09G1 extends EzLayoutViewHolder<LandscapeFeedItem> {
    public View b;
    public SmartImageView c;
    public DuxTextView d;
    public DuxTextView e;
    public DuxTextView f;
    public View g;
    public LottieAnimationView h;
    public View i;
    public View j;
    public DuxTextView k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f1320m;
    public DuxTextView n;
    public Aweme o;
    public C849320XDj p;
    public boolean q;

    public C09G1() {
        super(R.layout.__res_0x7f0d2332);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewDetachedFromWindow() {
        super.onViewDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    public static boolean h2(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme = null;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            aweme = landscapeFeedItem.getAweme();
        }
        ILongVideoPlusService.LIZ.getClass();
        return ILongVideoPlusService.Companion.LIZ().LJJ(aweme);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 c21629419e5) {
        Integer numValueOf;
        String str;
        C849320XDj c849320XDj;
        String strBl1;
        DuxTextView duxTextView;
        long diggCount;
        AwemeStatistics statistics;
        String aid = null;
        if (c21629419e5 != null && (numValueOf = Integer.valueOf(c21629419e5.LIZ)) != null && numValueOf.intValue() == 13) {
            Object obj = c21629419e5.LIZIZ;
            if ((obj instanceof String) && (str = (String) obj) != null && (c849320XDj = this.p) != null && (strBl1 = c849320XDj.bl1(str)) != null) {
                Aweme aweme = this.o;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(aid, strBl1) && (duxTextView = this.f) != null) {
                    Aweme aweme2 = this.o;
                    if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    duxTextView.setText(C1HGI.LIZIZ(diggCount));
                }
            }
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final void onViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onViewCreated(itemView);
        this.b = itemView;
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zc5);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4e2_res_0x7f0ac573);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f6k);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f6u);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p5w);
        this.h = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lottie);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4jm_res_0x7f0ac62d);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yjd);
        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yj2);
        this.l = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._420_res_0x7f0ac937);
        this.f1320m = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3xq_res_0x7f0ac21a);
        this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e8_);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01b4  */
    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(java.lang.Object r14, int r15, java.util.List r16) {
        /*
            Method dump skipped, instructions count: 963
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09G1.onBind(java.lang.Object, int, java.util.List):void");
    }
}
