package X;

import Y.ACListenerS0S1200000_2;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.NearbyJankOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh.BaseStaggeredGridTimelineViewHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926510a6o extends BaseStaggeredGridTimelineViewHolder implements InterfaceC926540a6r, InterfaceC1012830cM2, InterfaceC926550a6s, InterfaceC1008010cEG {
    public static final int g1 = UnitUtils.dp2px(20.0d);
    public final InterfaceC1477705jg C;
    public final View D;
    public final DmtTextView E;
    public final Lazy F;
    public final View G;
    public final SmartImageView H;
    public final DmtTextView H0;
    public final SmartImageView I;

    /* renamed from: J, reason: collision with root package name */
    public final ViewGroup f2716J;
    public final SmartImageView K;
    public final SmartImageView L;
    public int L0;
    public final SmartImageView M;
    public final SmartImageView N;

    /* renamed from: O, reason: collision with root package name */
    public final DmtTextView f2717O;
    public final RecyclerView P;
    public boolean P0;
    public final DmtTextView Q;
    public final FrameLayout R;
    public final FrameLayout S;
    public final FrameLayout T;
    public final SmartImageView U;
    public final DmtTextView V;
    public InterfaceC926570a6u V0;
    public final RecyclerView W;

    /* renamed from: X, reason: collision with root package name */
    public final View f2718X;

    /* renamed from: Y, reason: collision with root package name */
    public final SmartAvatarImageView f2719Y;
    public final FrameLayout Z;
    public final boolean b1;

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void LJJLJ() {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void LJLLI() {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void setAttached(boolean z) {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.AbstractC874350YBq
    public final void u2() {
        this.P0 = true;
    }

    @Override // X.AbstractC874350YBq
    public final void v2(float f) {
    }

    @Override // X.AbstractC1331410kds, X.InterfaceC1332560kfj
    public final void w0() {
    }

    @Override // X.AbstractC874350YBq
    public final void w2() {
    }

    @Override // X.InterfaceC926580a6v
    public final InterfaceC926570a6u A0() {
        return this.V0;
    }

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        p2();
    }

    @Override // X.InterfaceC926570a6u
    public final void LLLILZ() {
        C926560a6t.LIZ(this);
    }

    @Override // X.InterfaceC1012830cM2
    public final View LLZZZIL() {
        return this.D;
    }

    @Override // X.AbstractC874350YBq
    public final boolean t2() {
        return this.P0;
    }

    @Override // X.InterfaceC1012830cM2
    public final DmtTextView v0() {
        return this.E;
    }

    @Override // X.InterfaceC1012830cM2
    public final boolean LLILIL() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1008010cEG
    public final void u() {
        InterfaceC1477705jg interfaceC1477705jg = this.C;
        if (interfaceC1477705jg != null) {
            interfaceC1477705jg.onClick(this.itemView, (Aweme) this.a, this.i);
        }
    }

    @Override // com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh.BaseStaggeredGridTimelineViewHolder
    public final void A2() {
        this.H.animate().alpha(0.0f).start();
        this.v = false;
    }

    @Override // com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh.BaseStaggeredGridTimelineViewHolder
    public final void H2() {
        this.v = true;
        this.H.animate().alpha(1.0f).start();
    }

    public final boolean I2() {
        LiveNearbyTVInfo liveNearbyTVInfo;
        if (this.a != 0) {
            Room room = this.x;
            String str = null;
            if (room != null && room.tvInfo != null) {
                if (room != null && (liveNearbyTVInfo = room.tvInfo) != null) {
                    str = liveNearbyTVInfo.statesDesc;
                }
                if (StringUtilsKt.isNonNullOrEmpty(str)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final String r2() {
        String aid;
        T t2 = this.a;
        if (t2 == 0 || TextUtils.isEmpty(((Aweme) t2).getAid()) || (aid = ((Aweme) this.a).getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.AbstractC874350YBq
    public final String s2() {
        boolean zBooleanValue;
        SmartImageView smartImageView = this.U;
        if (smartImageView != null && smartImageView.getVisibility() == 0) {
            if (LLILIL()) {
                zBooleanValue = C1012790cLy.LIZIZ.LIZIZ();
            } else {
                Object liveSettingValue = LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("relation_lable_switch", Boolean.FALSE);
                Intrinsics.checkNotNull(liveSettingValue, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) liveSettingValue).booleanValue();
            }
            if (zBooleanValue) {
                int i = this.L0;
                if (i != 1) {
                    if (i == 2) {
                        return "friends";
                    }
                    return null;
                }
                return "follow";
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0239  */
    @Override // X.AbstractC874350YBq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q2() {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C926510a6o.q2():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019e  */
    /* JADX WARN: Type inference failed for: r3v11, types: [X.08bq, androidx.recyclerview.widget.RecyclerView$Adapter] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.08bq, androidx.recyclerview.widget.RecyclerView$Adapter] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.08bq, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // X.AbstractC874350YBq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C926510a6o.p2():void");
    }

    @Override // X.InterfaceC926570a6u
    public final void LLJZ(Room room) {
        C926560a6t.LIZJ(this, room);
    }

    @Override // X.InterfaceC926570a6u
    public final void U0(Aweme aweme) {
        C926560a6t.LIZIZ(this, aweme);
    }

    @Override // X.InterfaceC926580a6v
    public final void H1(C1477205jb dislikeImpl) {
        Intrinsics.checkNotNullParameter(dislikeImpl, "dislikeImpl");
        this.V0 = dislikeImpl;
    }

    @Override // X.InterfaceC1012830cM2
    public final void m1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Schedulers.io().scheduleDirect(new RunnableC1013330cMq(aweme));
    }

    @Override // com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh.BaseStaggeredGridTimelineViewHolder
    public final void F2(LifecycleOwner owner) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.F2(owner);
        InterfaceC909240Zex interfaceC909240Zex = this.n;
        if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getPlayComplete().observe(owner, new AObjectS160S0100000_22(this, 249));
        }
    }

    public final void J2(User user) throws NumberFormatException {
        long j;
        int size;
        String str;
        List list = ArraysKt___ArraysKt.toList(C926530a6q.LIZ);
        String uid = user.getUid();
        if (!Lists.isEmpty(list)) {
            if (uid == null) {
                j = 0;
            } else {
                try {
                    j = Long.parseLong(uid);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.nea79", "gaulivba", "java/lang/Exception", ProfileManager.VERSION);
                    size = 0;
                }
            }
            size = (int) (j % list.size());
            if (size >= 0) {
                if (size >= list.size()) {
                }
                str = (String) list.get(size);
                if (str == null && str.length() > 0 && this.K != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                    lightenImageRequestBuilderLoad.callerId("StaggeredGridTimelineV2ViewHolder");
                    lightenImageRequestBuilderLoad.into(this.K);
                    lightenImageRequestBuilderLoad.display();
                    return;
                }
                return;
            }
            size = 0;
            str = (String) list.get(size);
            if (str == null) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFollowEvent(FollowStatus followStatus) {
        String str;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        int i = this.L0;
        if ((i != 1 && i != 2) || !((Aweme) this.a).isLive()) {
            return;
        }
        this.U.setVisibility(8);
        Room room = this.x;
        String str2 = null;
        if (room != null) {
            str = room.videoFeedTag;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            DmtTextView dmtTextView = this.V;
            Room room2 = this.x;
            if (room2 != null) {
                str2 = room2.videoFeedTag;
            }
            dmtTextView.setText(str2);
        } else {
            this.V.setText(R.string.__res_0x7f11859e);
        }
        this.V.setVisibility(0);
    }

    public static void K2(View view, int i, int i2, int i3) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(i, i2, 0, i3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        view.requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C926510a6o(int i, final View itemView, InterfaceC1477705jg interfaceC1477705jg, C883750Yew c883750Yew, final String str) {
        C669180Q6n c669180Q6n;
        super(str, i, itemView, c883750Yew);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.C = interfaceC1477705jg;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3o2_res_0x7f0ac0b9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3o0_res_0x7f0ac0b7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.E = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
        this.F = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.notmaintenance.staggered.feed.adapter.vh.NearbyStaggeredGridLiveViewHolder$mIsBindOptEnable$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (NearbyJankOptAB.LIZLLL && Intrinsics.areEqual("homepage_fresh", str)) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fb8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.G = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.H = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ao2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.I = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f2716J = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dgb);
        this.K = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.df__res_0x7f0a1ad0);
        this.L = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.df__res_0x7f0a1acd);
        this.M = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.df_);
        this.N = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.df__res_0x7f0a1acf);
        this.f2717O = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dgf);
        this.P = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dge);
        this.Q = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dgg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j_z_res_0x7f0a4614);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.R = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yl_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.S = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yl__res_0x7f0aa0b6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.T = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.U = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_o_res_0x7f0a6602);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.V = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.W = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4c__res_0x7f0ac52e);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fcj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.f2718X = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f2719Y = (SmartAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.puk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.Z = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3px_res_0x7f0ac0de);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.H0 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        ILiveService liveService = TTLiveService.getLiveService();
        boolean z = false;
        if (liveService != null && (c669180Q6n = (C669180Q6n) liveService.getLiveSettingValue("live_audio_support_theme_replace", new C669180Q6n(0, 0))) != null && c669180Q6n.LIZIZ != 0) {
            z = true;
        }
        this.b1 = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS0S1200000_2(this, itemView, str, 25));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: X.0a6a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC926370a6a.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static void LIZ(ViewOnClickListenerC926370a6a viewOnClickListenerC926370a6a, View view) {
                boolean z2;
                Long lValueOf;
                Long lValueOf2;
                C926510a6o c926510a6o = viewOnClickListenerC926370a6a.a;
                String simpleName = null;
                if (c926510a6o.a != 0 && c926510a6o.C != null) {
                    Room room = c926510a6o.x;
                    if (room != null && room.isLiveTypeAudio()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ABManager.getInstance().getIntValue(true, "live_share_player_opt", 31744, 1) == 1 && ((Aweme) viewOnClickListenerC926370a6a.a.a).isLive() && !z2) {
                        viewOnClickListenerC926370a6a.a.u = true;
                    }
                    C926510a6o c926510a6o2 = viewOnClickListenerC926370a6a.a;
                    c926510a6o2.C.onClick(itemView, (Aweme) c926510a6o2.a, str);
                    if (itemView.getContext() instanceof FragmentActivity) {
                        Context context = itemView.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        C1477805jh.LIZ((FragmentActivity) context).b.setValue(Boolean.FALSE);
                    }
                    HashMap map = new HashMap();
                    map.put("anchor_id", ((Aweme) viewOnClickListenerC926370a6a.a.a).getAuthorUid());
                    User author = ((Aweme) viewOnClickListenerC926370a6a.a.a).getAuthor();
                    if (author != null) {
                        lValueOf = Long.valueOf(author.roomId);
                    } else {
                        lValueOf = null;
                    }
                    if (lValueOf == null) {
                        map.put("room_id", "");
                    } else {
                        User author2 = ((Aweme) viewOnClickListenerC926370a6a.a.a).getAuthor();
                        if (author2 != null) {
                            lValueOf2 = Long.valueOf(author2.roomId);
                        } else {
                            lValueOf2 = null;
                        }
                        map.put("room_id", String.valueOf(lValueOf2));
                    }
                    map.put("enter_from_merge", "homepage_fresh");
                    map.put("enter_method", "live_cover");
                    map.put("action_type", "click");
                    C926510a6o c926510a6o3 = viewOnClickListenerC926370a6a.a;
                    T t2 = c926510a6o3.a;
                    Intrinsics.checkNotNullExpressionValue(t2, "access$getMData$p(...)");
                    map.put("live_type", c926510a6o3.z2(AwemeUtilsKt.LIZ((Aweme) t2)));
                    T t3 = viewOnClickListenerC926370a6a.a.a;
                    Intrinsics.checkNotNullExpressionValue(t3, "access$getMData$p(...)");
                    map.put("interact_function", BaseStaggeredGridTimelineViewHolder.x2(AwemeUtilsKt.LIZ((Aweme) t3)));
                    if (viewOnClickListenerC926370a6a.a.v) {
                        map.put("live_window_cover_type", "cover");
                    } else {
                        map.put("live_window_cover_type", "window");
                    }
                    C926510a6o c926510a6o4 = viewOnClickListenerC926370a6a.a;
                    Map<String, String> mapLIZJ = C930890aDs.LIZJ(c926510a6o4.x, (Aweme) c926510a6o4.a);
                    if (mapLIZJ != null) {
                        map.putAll(mapLIZJ);
                    }
                    C1002310c54.LIZJ("livesdk_live_window_cover_click", map);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC926370a6a.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.NearbyStaggeredGridLiveViewHolder$2", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_vh_NearbyStaggeredGridLiveViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnLongClickListener() { // from class: X.051G
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C051G.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C051G c051g, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c051g.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.vh.NearbyStaggeredGridLiveViewHolder$dislikeLongClickListener$1", "com_ss_android_ugc_aweme_notmaintenance_staggered_feed_adapter_vh_NearbyStaggeredGridLiveViewHolder$dislikeLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Boolean boolValueOf = Boolean.valueOf(itemView.performLongClick());
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
