package X;

import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import io.reactivex.disposables.Disposable;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331450kdw extends C1331510ke2 {
    public final View A;
    public final String B;
    public final String C;
    public final String D;
    public final boolean E;
    public final LinearLayout F;
    public final LinearLayout G;
    public final DmtTextView H;
    public final DmtTextView I;

    /* renamed from: J, reason: collision with root package name */
    public Disposable f3209J;
    public int K;
    public boolean L;
    public long M;
    public final C1331440kdv N;
    public final DmtTextView y;
    public final InterfaceC1477705jg z;

    @Override // X.C1331510ke2, X.AbstractC1331620keD
    public final void q2() {
        super.q2();
        this.b.setImageDisplayListener(this.N);
    }

    @Override // X.AbstractC874340YBp
    public final void l2(UrlModel urlModel, String str) {
        m2(urlModel, str, this.N);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1331510ke2
    public final void r2(int i, Aweme aweme, boolean z) {
        String str;
        long diggCount;
        this.L = false;
        this.M = System.currentTimeMillis();
        super.r2(i, aweme, z);
        this.K = i;
        C1330500kcP.LJIILIIL = RangesKt___RangesKt.coerceAtLeast(i, C1330500kcP.LJIILIIL);
        if (i == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.itemView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0kcV
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.itemView.getViewTreeObserver(), this);
                    if (C1330500kcP.LJ == 0) {
                        C1330500kcP.LJ = SystemClock.elapsedRealtime();
                        C1330500kcP.LIZIZ();
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
        }
        if (ABManager.getInstance().getIntValue(true, "tag_show_like_num", 31744, 0) == 1) {
            v2(aweme);
        }
        ViewUtils.LJIILIIL(this.y, 8);
        if (aweme.getOriginAuthor() == null && aweme.getMusicStarter() == null) {
            if (aweme.getIsTop() == 1) {
                if (aweme.getTextTopLabels() != null && aweme.getTextTopLabels().size() > 0) {
                    this.l.setVisibility(0);
                    this.k.setVisibility(8);
                    u2(this.l, aweme.getTextTopLabels().get(0));
                } else {
                    this.k.setVisibility(0);
                    this.l.setVisibility(8);
                }
            } else if (C2389021IXh.LIZIZ.shouldShowLabelInDetailPageAB() && IHotSpotFeedService.CC.getHotspotLabelHelper().LIZ((Aweme) this.a)) {
                this.u.bind((Aweme) this.a);
                this.f3211t.setVisibility(0);
            } else if (this.y != null) {
                if (aweme.getAuthor() != null && aweme.getAuthor().isStar()) {
                    this.y.setVisibility(0);
                    this.k.setVisibility(8);
                } else {
                    this.y.setVisibility(8);
                }
            }
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("search_id", C414130G5o.o.get(aweme.getAid()));
        eventMapBuilder.appendParam("search_result_id", aweme.getGroupId());
        eventMapBuilder.appendParam("enter_from", "challenge");
        eventMapBuilder.appendParam("token_type", UGCMonitor.TYPE_VIDEO);
        eventMapBuilder.appendParam("tag_id", this.B);
        eventMapBuilder.appendParam("search_keyword", this.C);
        if (this.E) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_nearby_tag", str);
        eventMapBuilder.appendParam("previous_page", this.D);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tag_result_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailAwemeViewHolder", "com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailAwemeViewHolder", "bind", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;IZ)V", "0");
        View view = this.w;
        if (view != null) {
            view.setVisibility(0);
            this.w.setBackground(ContextCompat.getDrawable(this.i, R.drawable.__res_0x7f080f3d));
        }
        LinearLayout linearLayout = this.F;
        if (linearLayout != null && this.G != null && this.H != null && this.A != null) {
            linearLayout.setVisibility(8);
            this.G.setVisibility(8);
            this.H.setVisibility(8);
            Context context = this.A.getContext();
            if (context instanceof FragmentActivity) {
                ChallengeDetailViewModel challengeDetailViewModelLIZ = C08SJ.LIZ((FragmentActivity) context);
                if (challengeDetailViewModelLIZ.u) {
                    this.F.setVisibility(0);
                    this.G.setVisibility(0);
                    if (aweme.getStatistics() == null) {
                        diggCount = 0;
                    } else {
                        diggCount = aweme.getStatistics().getDiggCount();
                    }
                    C1077650e2a c1077650e2a = C1077650e2a.LIZ;
                    c1077650e2a.getClass();
                    this.I.setText(C1077650e2a.LIZIZ(c1077650e2a, diggCount, "0", false, false, false, 28));
                }
                if (challengeDetailViewModelLIZ.v) {
                    this.F.setVisibility(0);
                    this.H.setVisibility(0);
                    this.H.setText(aweme.getDesc());
                }
            }
        }
    }

    public C1331450kdw(View view, String str, String str2, String str3, String str4, InterfaceC1477705jg interfaceC1477705jg, boolean z) {
        super(view, str, interfaceC1477705jg);
        this.M = System.currentTimeMillis();
        this.N = new C1331440kdv(this);
        this.h = "ChallengeDetailActivity-DetailAwemeViewHolder";
        this.v = true;
        this.y = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yx5);
        this.A = view;
        this.z = interfaceC1477705jg;
        this.B = str2;
        this.C = str3;
        this.E = z;
        this.D = str4;
        this.F = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pc__res_0x7f0a6694);
        this.G = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pgv);
        this.H = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1q8_res_0x7f0ab475);
        this.I = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15j_res_0x7f0ab6b6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p23);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS58S0100000_21(this, 10));
        }
    }
}
