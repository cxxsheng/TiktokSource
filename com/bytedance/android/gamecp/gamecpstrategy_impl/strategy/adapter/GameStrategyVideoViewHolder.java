package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter;

import X.C19602411fv;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19670511qu;
import X.C19705111wU;
import X.C19713211xn;
import X.C1HGH;
import X.C826900WPd;
import X.InterfaceC1678100tf3;
import X.InterfaceC19710211xJ;
import X.InterfaceC19711711xY;
import Y.AConsumerS126S0100000_39;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.CommentExpandableTextView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.FeedContentType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameStrategyVideoViewHolder extends RecyclerView.ViewHolder implements InterfaceC1678100tf3 {
    public static final /* synthetic */ int S = 0;
    public int A;
    public String B;
    public long C;
    public InterfaceC19710211xJ D;
    public long E;
    public int F;
    public long G;
    public int H;
    public final CompositeDisposable I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC19711711xY f5494J;
    public boolean K;
    public final int L;
    public final int M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public final int f5495O;
    public final boolean P;
    public final Lazy Q;
    public final Lazy R;
    public final String a;
    public final boolean b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final IAwemeCard e;
    public final TextView f;
    public final TextView g;
    public final View h;
    public final TextView i;
    public final CommentExpandableTextView j;
    public final ImageView k;
    public final ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final ConstraintLayout f5496m;
    public final ConstraintLayout n;
    public final ConstraintLayout o;
    public final ImageView p;
    public final TextView q;
    public final ImageView r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f5497t;
    public final TextView u;
    public final ImageView v;
    public final TextView w;
    public int x;
    public IFeedPlayerController y;
    public C19713211xn z;

    public final void k2() {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZ.LJIIL(this.d, GPTrackAction.CLICK, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", "on")), new HashMap(), false, 0.0f);
    }

    public final void l2() {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZ.LJIIL(this.d, GPTrackAction.CLICK, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", "off")), new HashMap(), false, 0.0f);
    }

    public final void o2() {
        if (this.H == 0) {
            this.r.setImageDrawable(C826900WPd.LJFF(this.f5495O));
        } else {
            this.r.setImageDrawable(C826900WPd.LJFF(this.N));
        }
        TextView textView = this.s;
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11357d);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        textView.setText(C1HGH.LIZ(Long.valueOf(this.G), strLJIIJ));
    }

    public final void p2() {
        long commentCount;
        TextView textView = this.u;
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11357e);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        InterfaceC19710211xJ interfaceC19710211xJ = this.D;
        if (interfaceC19710211xJ != null) {
            commentCount = interfaceC19710211xJ.getCommentCount();
        } else {
            commentCount = 0;
        }
        textView.setText(C1HGH.LIZ(Long.valueOf(commentCount), strLJIIJ));
    }

    public final void q2() {
        if (this.F == 0) {
            this.p.setImageDrawable(C826900WPd.LJFF(this.M));
        } else {
            this.p.setImageDrawable(C826900WPd.LJFF(this.L));
        }
        TextView textView = this.q;
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11357f);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        textView.setText(C1HGH.LIZ(Long.valueOf(this.E), strLJIIJ));
    }

    public final void r2() {
        IFeedPlayerController iFeedPlayerController = this.y;
        if (iFeedPlayerController != null) {
            if (iFeedPlayerController.isMute()) {
                this.k.setImageResource(R.drawable.__res_0x7f08224a);
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                GamecpTracker.LJJIIZI(this.k, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", "off")));
            } else {
                this.k.setImageResource(R.drawable.__res_0x7f08224c);
                GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
                GamecpTracker.LJJIIZI(this.k, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", "on")));
            }
        }
    }

    @Override // X.InterfaceC1678100tf3
    public final void f(long j) {
        String aid;
        if (!this.K && j >= 30000) {
            this.K = true;
            GameCPLogger.LIZJ("AwemeCard", "report");
            InterfaceC19711711xY interfaceC19711711xY = this.f5494J;
            if (interfaceC19711711xY != null) {
                int i = this.x;
                InterfaceC19710211xJ interfaceC19710211xJ = this.D;
                if (interfaceC19710211xJ == null || (aid = interfaceC19710211xJ.getAid()) == null) {
                    aid = "";
                }
                interfaceC19711711xY.LIZIZ(i, aid);
            }
        }
    }

    public final void j2(Function0<Unit> function0) {
        if (!HostProxy.getHostService().getUserService().user().isLogin()) {
            this.I.add(HostProxy.getHostService().getUserService().user().LIZIZ(this.itemView.getContext(), new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(function0, (Function0<Unit>) 297), 73), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(13), 73)));
        } else {
            function0.invoke();
        }
    }

    public final void i2(ImageView imageView, TextView textView) {
        if (this.P) {
            if (textView != null) {
                textView.setTextSize(0, ((Number) this.Q.getValue()).floatValue());
            }
            if (imageView != null) {
                C19670511qu.LJIIIIZZ(imageView, ((Number) this.R.getValue()).intValue());
                C19670511qu.LIZLLL(imageView, ((Number) this.R.getValue()).intValue());
            }
        }
    }

    @Override // X.InterfaceC1678100tf3
    public final void u1(long j, boolean z) {
        String authorNickName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" onPlayStop  aweme = ");
        InterfaceC19710211xJ interfaceC19710211xJ = this.D;
        if (interfaceC19710211xJ != null) {
            authorNickName = interfaceC19710211xJ.getAuthorNickName();
        } else {
            authorNickName = null;
        }
        sb.append(authorNickName);
        sb.append("  watchTime = ");
        sb.append(j / 1000);
        GameCPLogger.LIZJ("AwemeCard", StringBuilderCache.release(sb));
        m2(j, z);
    }

    public final void m2(long j, boolean z) {
        String authorNickName;
        String str;
        String aid;
        String str2;
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" logVideoPlayDuration  aweme = ");
        InterfaceC19710211xJ interfaceC19710211xJ = this.D;
        if (interfaceC19710211xJ != null) {
            authorNickName = interfaceC19710211xJ.getAuthorNickName();
        } else {
            authorNickName = null;
        }
        sb.append(authorNickName);
        sb.append("  duration = ");
        sb.append(j - this.C);
        GameCPLogger.LIZJ("AwemeCard", StringBuilderCache.release(sb));
        InterfaceC19710211xJ interfaceC19710211xJ2 = this.D;
        int i = this.x;
        String enterFrom = this.a;
        String rank = String.valueOf(this.A);
        String label = this.B;
        long j2 = j - this.C;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(rank, "rank");
        Intrinsics.checkNotNullParameter(label, "label");
        if (i == FeedContentType.VIDEO.getType()) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "picture";
        }
        Pair[] pairArr = new Pair[12];
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        currentUserId.toString();
        pairArr[0] = TuplesKt.to("user_id", currentUserId);
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(C19705111wU.LIZIZ));
        pairArr[2] = TuplesKt.to("anchor_id", String.valueOf(C19705111wU.LIZJ));
        pairArr[3] = TuplesKt.to("game_id", String.valueOf(C19705111wU.LIZLLL));
        pairArr[4] = TuplesKt.to("game_name", String.valueOf(C19705111wU.LJ));
        pairArr[5] = TuplesKt.to("enter_from", enterFrom);
        if (interfaceC19710211xJ2 != null) {
            aid = interfaceC19710211xJ2.getAid();
        } else {
            aid = null;
        }
        pairArr[6] = TuplesKt.to("item_id", aid);
        pairArr[7] = TuplesKt.to("item_type", str);
        pairArr[8] = TuplesKt.to("rank", rank);
        pairArr[9] = TuplesKt.to("label", label);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[10] = TuplesKt.to("if_finished", str2);
        pairArr[11] = TuplesKt.to("duration", String.valueOf(j2 / 1000));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Integer num = C19705111wU.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        C19602411fv.LIZIZ(false, iIntValue, "livesdk_game_promote_user_detail_video_pic_play_duration", mapMutableMapOf, null);
        this.C = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameStrategyVideoViewHolder(View itemView, String enterFrom, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = enterFrom;
        this.b = z;
        if (z && Intrinsics.areEqual(enterFrom, "promote_detail_walkthrough")) {
            itemView.setBackground(C826900WPd.LJFF(R.drawable.__res_0x7f082279));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = frameLayout2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bn_res_0x7f0abe9b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bq_res_0x7f0abe9e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dss);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bk_res_0x7f0abe98);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bl_res_0x7f0abe99);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.j = (CommentExpandableTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mmc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dq3), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dok);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.l = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dnu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.f5496m = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dns);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.n = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dse);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.o = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nmk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.p = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bm_res_0x7f0abe9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.q = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nme);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.r = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bi_res_0x7f0abe96);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.s = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nmj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.f5497t = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bj_res_0x7f0abe97);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nml);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3bp_res_0x7f0abe9d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.w = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        this.x = FeedContentType.VIDEO.getType();
        this.A = -1;
        this.B = "";
        this.I = new CompositeDisposable();
        if (z) {
            i = R.drawable.__res_0x7f082245;
        } else {
            i = R.drawable.__res_0x7f082244;
        }
        this.L = i;
        if (z) {
            i2 = R.drawable.__res_0x7f082249;
        } else {
            i2 = R.drawable.__res_0x7f082248;
        }
        this.M = i2;
        if (z) {
            i3 = R.drawable.__res_0x7f082241;
        } else {
            i3 = R.drawable.__res_0x7f082240;
        }
        this.N = i3;
        if (z) {
            i4 = R.drawable.__res_0x7f08223f;
        } else {
            i4 = R.drawable.__res_0x7f08223e;
        }
        this.f5495O = i4;
        IAwemeCard iAwemeCardLJFF = HostProxy.getHostService().getStrategyService().LJFF();
        this.e = iAwemeCardLJFF;
        if (iAwemeCardLJFF != null) {
            iAwemeCardLJFF.LIZLLL(frameLayout2, z);
            iAwemeCardLJFF.LIZ(frameLayout, z);
        }
        if (HostProxy.getHostService().getHostAppService().getFontScale() > 1.15f) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.P = z2;
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(75));
        this.R = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(157));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.InterfaceC19710211xJ r18, int r19, com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController r20, int r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategyVideoViewHolder.h2(X.11xJ, int, com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController, int, java.lang.String):void");
    }
}
