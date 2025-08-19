package X;

import Y.ACListenerS58S0100000_21;
import Y.AConsumerS106S0100000_19;
import Y.AObjectS312S0100000_21;
import Y.ARunnableS357S0100000_21;
import Y.ATListenerS627S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.os.Message;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeCollectEventDispatcherServiceImp;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SimpleShopSeedingModel;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.flowfeed.collect.OpenCollectExp;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedCommentLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.b;
import com.ss.android.ugc.aweme.flowfeed.utils.d;
import com.ss.android.ugc.aweme.flowfeed.utils.j;
import com.ss.android.ugc.aweme.flowfeed.utils.k;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.flowfeed.utils.r;
import com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.InteractionSizeExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoChunkClearExp;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class ViewOnAttachStateChangeListenerC868360XvD extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener, WeakHandler.IHandler, InterfaceC887930Ylg, InterfaceC869940Xxl, IPatchSupportedViewHolder {
    public TextView A;
    public DiggLayout B;
    public TextView C;
    public boolean C1;
    public String C2;
    public final boolean C3;
    public View D;
    public TextView E;
    public View F;
    public TextView G;
    public final C19442610vF G2;
    public ScrollStateObserver G3;
    public FollowUserBtn H;
    public CollectHelper H0;
    public final a0 H1;
    public WidgetManager H2;
    public AConsumerS106S0100000_19 H3;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public FollowFeedCommentLayout f2481J;
    public LongPressLayout K;
    public ImageView L;
    public CollectActionPresenter L0;
    public final WeakHandler L1;
    public TextView M;
    public TextView N;

    /* renamed from: O, reason: collision with root package name */
    public ViewGroup f2482O;
    public View P;
    public final IAwemeService P0;
    public final Rect P1;
    public GlobalDoodleConfig P2;
    public final Set<Runnable> P3;
    public ImageView Q;
    public View R;
    public View S;
    public View T;
    public final int[] T1;
    public List<Runnable> T2;
    public View U;
    public View V;
    public final IAwemeCollectEventDispatcher V0;
    public C872770Y5o V1;
    public boolean V2;
    public final RunnableC868450XvM V3;
    public CollectView W;

    /* renamed from: X, reason: collision with root package name */
    public LottieAnimationView f2483X;

    /* renamed from: Y, reason: collision with root package name */
    public TextView f2484Y;
    public View Z;
    public BaseFlowFeed a;
    public Aweme b;
    public Function0<Unit> b1;
    public final InterfaceC872300Y3t b2;
    public boolean b4;
    public List<Comment> c;
    public List<User> d;
    public C0YU2 e;
    public InterfaceC868510XvS f;
    public RemoteImageView g;
    public View g1;
    public boolean g2;
    public LottieAnimationView h;
    public View i;
    public FrameLayout j;
    public CircleImageView k;
    public MotionEvent k4;
    public AvatarImageView l;
    public MotionEvent l4;

    /* renamed from: m, reason: collision with root package name */
    public LiveCircleView f2485m;
    public final ATListenerS627S0100000_21 m4;
    public Boolean n;
    public TextView o;
    public boolean o3;
    public TextView p;
    public String p1;
    public final boolean p2;
    public RatingBar q;
    public LinearLayout r;
    public C835900Wjx s;

    /* renamed from: t, reason: collision with root package name */
    public FollowFeedTagLayout2 f2486t;
    public MentionTextView u;
    public int u1;
    public boolean u2;
    public ImageView v;
    public String v1;
    public String v2;
    public TextView w;
    public ImageView x;
    public String x1;
    public boolean x2;
    public TextView y;
    public String y1;
    public boolean y2;
    public ImageView z;

    public void E3() {
    }

    public void F3(int i) {
    }

    public void I3() {
    }

    public void J3(String str) {
    }

    public void L3() {
    }

    @Override // X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLLLLLLZIL(BaseFlowFeed baseFlowFeed) {
    }

    public boolean O2() {
        return false;
    }

    public void P3(int i) {
    }

    public Map<String, String> R2() {
        return null;
    }

    public void Z3() {
    }

    public String a3() {
        return "";
    }

    public long b3() {
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ Boolean hasLynxLoaded() {
        return Boolean.FALSE;
    }

    public void i3(View view) {
    }

    public void k3() {
    }

    public void l2() {
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPatchDataMerged(int i, DynamicPatch dynamicPatch, Map map) {
        IPatchSupportedViewHolder.CC.$default$onPatchDataMerged(this, i, dynamicPatch, map);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPositionChanged(int i, DynamicPatch dynamicPatch) {
        IPatchSupportedViewHolder.CC.$default$onPositionChanged(this, i, dynamicPatch);
    }

    public void onResume() {
        this.C1 = false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onSSRPatchUpdate(Map map) {
        IPatchSupportedViewHolder.CC.$default$onSSRPatchUpdate(this, map);
    }

    public void r2() {
    }

    public boolean r3() {
        return false;
    }

    public void s2() {
    }

    public void t3() {
    }

    public void v3() {
    }

    public void x3() {
    }

    public void z3() {
    }

    public String W2() {
        return this.p1;
    }

    public void B3() {
        QmiHandler.removeCallbacks2(this.L1, this.V3);
    }

    public void C3() {
        FollowFeedTagLayout2 followFeedTagLayout2 = this.f2486t;
        if (followFeedTagLayout2 != null) {
            followFeedTagLayout2.LJI();
        }
    }

    public int V2() {
        return getAdapterPosition();
    }

    public MovementMethod Z2() {
        return LinkMovementMethod.getInstance();
    }

    public Context getContext() {
        return this.b2.getContext();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public void resumePlayAfterPatch() {
        this.H1.LJI(true);
    }

    @Override // X.InterfaceC887930Ylg
    public final void T1() {
        FollowFeedCommentLayout followFeedCommentLayout = this.f2481J;
        if (followFeedCommentLayout == null) {
            return;
        }
        followFeedCommentLayout.LJFF();
    }

    public void W3() {
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LJIIIIZZ(W2());
        }
    }

    public void X3() {
        p pVarF3 = f3();
        if (pVarF3 != null) {
            pVarF3.LJIIJ(W2());
        }
    }

    public int c3() {
        return UIUtils.getScreenHeight(getContext());
    }

    public int d3() {
        return UIUtils.getScreenWidth(getContext());
    }

    public void g3() {
        h3();
        RemoteImageView remoteImageView = this.g;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
    }

    public final void h3() {
        LottieAnimationView lottieAnimationView = this.h;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            this.h.cancelAnimation();
        }
    }

    public void o3() {
        this.H2 = WidgetManager.of((FragmentActivity) getContext(), this.itemView);
    }

    public void onPause() {
        this.C1 = true;
        if (!q3()) {
            X3();
        }
    }

    public void z2() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.B);
        this.V1.LIZIZ(this.b);
    }

    public void C2() {
        Aweme aweme;
        if (this.H.getVisibility() == 0 && (aweme = this.b) != null && aweme.getAuthor() != null) {
            this.G2.LJ(this.b.getAuthor());
        }
    }

    public void H2() {
        ARunnableS357S0100000_21 aRunnableS357S0100000_21 = new ARunnableS357S0100000_21(this, 17);
        if (this.C3) {
            aRunnableS357S0100000_21.run();
        } else {
            ((HashSet) this.P3).add(aRunnableS357S0100000_21);
        }
    }

    public void K2() {
        z2();
        if (!r3()) {
            N0();
            if (!C433901fi.LIZIZ(this.p1)) {
                I2();
            }
        }
        u2();
        D2();
    }

    public final void K3() {
        if (this.x2 && this.b != null) {
            q.a.LIZ.LJ(p.LIZ(this.b2.getIdentifier(), this.b.getAid()));
        }
    }

    public void O3() {
        if (this.z == null) {
            return;
        }
        if (C877450YNo.LJI(this.b)) {
            this.z.setImageResource(R.drawable.__res_0x7f081f74);
        } else {
            this.z.setImageResource(R.drawable.__res_0x7f081f78);
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void l0() {
        FollowFeedCommentLayout followFeedCommentLayout;
        if (r3() && (followFeedCommentLayout = this.f2481J) != null) {
            followFeedCommentLayout.LIZIZ();
        }
        z2();
    }

    public final boolean q3() {
        p pVarF3 = f3();
        if (pVarF3 != null && pVarF3.LIZJ.LIZ(ViewCompat.MEASURED_STATE_TOO_SMALL)) {
            return true;
        }
        return false;
    }

    public void D2() {
        if (r3()) {
            return;
        }
        if (!C1975207hj.LIZ(this.b) && !C21629519e6.LJJJJZ(this.b)) {
            this.f2482O.setVisibility(8);
        } else {
            this.f2482O.setVisibility(0);
            this.N.setText(C877450YNo.LIZJ(this.b));
        }
    }

    public void F2() {
        Aweme aweme = this.b;
        if (aweme != null && aweme.getAuthor() != null && !TextUtils.isEmpty(this.b.getAuthor().getRelationLabel())) {
            this.M.setVisibility(0);
            this.M.setText(this.b.getAuthor().getRelationLabel());
        } else {
            this.M.setVisibility(8);
        }
    }

    @Override // X.InterfaceC887930Ylg
    public void N0() {
        TextView textView;
        if (C433901fi.LIZIZ(this.p1)) {
            return;
        }
        if (r3()) {
            FollowFeedCommentLayout followFeedCommentLayout = this.f2481J;
            if (followFeedCommentLayout != null) {
                followFeedCommentLayout.LIZJ();
                return;
            }
            return;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.b.getAid());
        if (awemeById == null) {
            awemeById = this.b;
        }
        String strLIZ = C877450YNo.LIZ(awemeById);
        if (TextUtils.isEmpty(strLIZ) || (textView = this.y) == null) {
            return;
        }
        textView.setText(strLIZ);
    }

    public void N2() {
        if (C877450YNo.LJII(this.b)) {
            this.z.setAlpha(0.5f);
            this.z.setEnabled(false);
        } else {
            this.z.setAlpha(1.0f);
            this.z.setEnabled(true);
        }
    }

    public boolean Q3() {
        Aweme aweme = this.b;
        if (aweme != null && aweme.getStatus() != null && this.b.getStatus().isWithGoods() && this.b.getPromotion() != null) {
            return true;
        }
        return false;
    }

    public void T3() {
        RemoteImageView remoteImageView = this.g;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        if (this.h != null) {
            RemoteImageView remoteImageView2 = this.g;
            if (remoteImageView2 != null) {
                remoteImageView2.setBackgroundResource(R.drawable.__res_0x7f081464);
            }
            this.h.setVisibility(0);
            this.h.playAnimation();
        }
    }

    public void U2() {
        b.LIZ(this.x);
        if (this.f != null) {
            HashMap map = new HashMap();
            map.put("aweme_first_frame_time", Long.valueOf(b3()));
            this.f.LJJIIJ(this.itemView, this.b, false, "click_comment_icon", map);
        }
    }

    public List<String> Y2() {
        ArrayList arrayList = new ArrayList();
        if (r3()) {
            arrayList.add(getContext().getString(R.string.__res_0x7f117fff));
        }
        if (!C21629519e6.LJJJJLL(this.b) && C10W6.LJIIL(this.b)) {
            arrayList.add(getContext().getString(R.string.__res_0x7f11b5cf));
        }
        return arrayList;
    }

    public void Y3() {
        if (this.p2 && this.u2) {
            this.P.setVisibility(0);
        } else {
            this.P.setVisibility(8);
        }
        if ("poi_page".equalsIgnoreCase(W2())) {
            if (this.u2) {
                this.P.setVisibility(0);
            } else {
                this.P.setVisibility(8);
            }
        }
    }

    public Rect getLocation() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.itemView, this.T1);
        Rect rect = this.P1;
        int[] iArr = this.T1;
        int i = iArr[0];
        rect.set(i, iArr[1], this.itemView.getWidth() + i, this.T1[1] + this.itemView.getHeight());
        return this.P1;
    }

    public void h2() {
        CircleImageView circleImageView = this.k;
        if (circleImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(circleImageView, new ACListenerS58S0100000_21(this, 97));
        }
        AvatarImageView avatarImageView = this.l;
        if (avatarImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS58S0100000_21(this, 98));
        }
        TextView textView = this.p;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 99));
        }
    }

    public void u2() {
        long collectCount;
        CollectView collectView = this.W;
        if (collectView != null) {
            CollectActionPresenter collectActionPresenter = this.L0;
            Aweme aweme = this.b;
            collectActionPresenter.aweme = aweme;
            this.H0.LIZJ = aweme;
            boolean zIsCollected = aweme.isCollected();
            if (this.b.getStatistics() == null) {
                collectCount = 0;
            } else {
                collectCount = this.b.getStatistics().getCollectCount();
            }
            collectView.LIZ(collectCount, zIsCollected, false);
            this.W.LIZIZ(new AObjectS312S0100000_21(this, 1));
        }
    }

    public void A2() {
        if (this.Q != null) {
            if (!TextUtils.equals(this.b2.getIdentifier(), "key_container_follow") && !TextUtils.equals(this.b2.getIdentifier(), "key_container_dynamic") && !TextUtils.equals(this.b2.getIdentifier(), "key_container_familiar")) {
                this.Q.setVisibility(8);
            } else if (!C877450YNo.LJI(this.b) && C10W6.LJIIL(this.b)) {
                this.Q.setVisibility(0);
            } else {
                this.Q.setVisibility(8);
            }
        }
    }

    public void I2() {
        int iLIZLLL = C877450YNo.LIZLLL(this.b);
        if (iLIZLLL != 2) {
            if (iLIZLLL != 3) {
                this.A.setVisibility(8);
                return;
            }
            this.A.setVisibility(0);
            if (!InteractionSizeExperiment.INSTANCE.isOpen()) {
                this.A.setTextSize(1, 12.0f);
            }
            this.A.setText(C877450YNo.LJ(this.b));
            return;
        }
        this.A.setVisibility(0);
        if (!InteractionSizeExperiment.INSTANCE.isOpen()) {
            this.A.setTextSize(1, 10.0f);
        }
        this.A.setText(R.string.__res_0x7f11b76a);
    }

    public void L2() {
        if (this.b == null) {
            return;
        }
        k3();
        G2();
        F2();
        N2();
        H2();
        V3();
        x2();
        if (!TextUtils.equals(this.p1, "general_search") || C433901fi.LIZ() != 1) {
            K2();
        }
        h2();
        LLLLIILLL();
        Z3();
        if (this.o3) {
            TimonTransmit.android_view_View_post(this.itemView, new ARunnableS357S0100000_21(this, 15));
        } else {
            v2();
        }
        J2();
        Y3();
        if (this.h != null) {
            RemoteImageView remoteImageView = this.g;
            if (remoteImageView != null) {
                remoteImageView.setBackgroundResource(R.drawable.__res_0x7f081464);
            }
            this.h.setVisibility(0);
            this.h.playAnimation();
        }
    }

    public void P2() {
        long j;
        Map<String, String> mapR2 = R2();
        C872770Y5o c872770Y5o = this.V1;
        String strW2 = W2();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f3() != null) {
            j = f3().LIZLLL;
        } else {
            j = 0;
        }
        c872770Y5o.LJII(jCurrentTimeMillis - j, strW2, "click_like", mapR2);
        if (this.V1 != null && this.S != null && this.itemView.getContext() != null) {
            if (this.V1.LJIILIIL) {
                this.S.setContentDescription(this.itemView.getContext().getString(R.string.__res_0x7f1130e2));
            } else {
                this.S.setContentDescription(this.itemView.getContext().getString(R.string.__res_0x7f1130e3));
            }
        }
    }

    public p f3() {
        if (this.b != null) {
            p pVarLIZJ = q.a.LIZ.LIZJ(p.LIZ(this.b2.getIdentifier(), this.b.getAid()));
            if (pVarLIZJ != null) {
                return pVarLIZJ;
            }
        }
        if (this.b == null) {
            return null;
        }
        String strLIZ = p.LIZ(this.b2.getIdentifier(), this.b.getAid());
        if (this.p2) {
            Aweme aweme = this.b;
            if (aweme == null) {
                return null;
            }
            p pVar = new p(aweme, new C0Y1C(1), strLIZ);
            q.a.LIZ.LIZLLL(pVar, strLIZ);
            return pVar;
        }
        p pVar2 = new p(this.b, new C0Y1C(256), strLIZ);
        if (!TextUtils.isEmpty(null)) {
            C868550XvW c868550XvW = C868620Xvd.LIZ;
            if (!((HashMap) c868550XvW.LIZ).isEmpty() && ((HashMap) c868550XvW.LIZ).get(null) != null) {
                pVar2.LJI = null;
            }
        }
        q.a.LIZ.LIZLLL(pVar2, strLIZ);
        return pVar2;
    }

    public void s3() {
        Aweme aweme = this.b;
        if (aweme != null && aweme.getAuthor() != null && this.b.getAuthor().isLive()) {
            User author = this.b.getAuthor();
            C930890aDs.LJI(getContext(), author.getRequestId(), author.getUid(), author.roomId, W2());
            C930890aDs.LJIIIZ(author.roomId, author.getUid(), W2(), author.getRequestId(), this.b.getAid());
        }
    }

    public void J2() {
        SimpleShopSeedingModel simpleShopSeedingModelLJIIIIZZ;
        boolean zQ3 = Q3();
        Aweme aweme = this.b;
        if (aweme == null) {
            simpleShopSeedingModelLJIIIIZZ = null;
        } else {
            simpleShopSeedingModelLJIIIIZZ = AwemeUtilKt.LJIIIIZZ(aweme);
        }
        if (zQ3) {
            this.C.setVisibility(8);
            this.D.setVisibility(8);
            return;
        }
        if (simpleShopSeedingModelLJIIIIZZ != null && !TextUtils.isEmpty(simpleShopSeedingModelLJIIIIZZ.getTitle())) {
            this.C.setVisibility(8);
            this.D.setVisibility(0);
            this.G.setText(simpleShopSeedingModelLJIIIIZZ.getTitle());
            if (!TextUtils.isEmpty(simpleShopSeedingModelLJIIIIZZ.getSeedTag())) {
                this.E.setVisibility(0);
                this.F.setVisibility(0);
                this.E.setText(simpleShopSeedingModelLJIIIIZZ.getSeedTag());
            } else {
                this.E.setVisibility(8);
                this.F.setVisibility(8);
            }
            C1027860ckH c1027860ckH = new C1027860ckH();
            c1027860ckH.LJFF = this.b.getAid();
            c1027860ckH.LJI = this.b.getAuthorUid();
            simpleShopSeedingModelLJIIIIZZ.getSeedId();
            simpleShopSeedingModelLJIIIIZZ.getTitle();
            c1027860ckH.LJ = this.p1;
            ARunnableS357S0100000_21 aRunnableS357S0100000_21 = new ARunnableS357S0100000_21(c1027860ckH, 11);
            if (this.C3) {
                aRunnableS357S0100000_21.run();
                return;
            } else {
                ((HashSet) this.P3).add(aRunnableS357S0100000_21);
                return;
            }
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.D;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // X.InterfaceC887930Ylg
    public final void LLLLIILLL() {
        if (this.s == null) {
            C835910Wjy c835910Wjy = new C835910Wjy();
            c835910Wjy.LIZ = UnitUtils.dp2px(12.0d);
            c835910Wjy.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGReverse);
            c835910Wjy.LIZJ = UnitUtils.dp2px(4.0d);
            c835910Wjy.LJFF = true;
            c835910Wjy.LJ = true;
            c835910Wjy.LJI = true;
            c835910Wjy.LIZLLL = true;
            C835900Wjx c835900Wjx = new C835900Wjx(getContext(), c835910Wjy);
            c835900Wjx.setPadding(UnitUtils.dp2px(5.0d), UnitUtils.dp2px(3.5d), UnitUtils.dp2px(5.0d), UnitUtils.dp2px(3.5d));
            this.s = c835900Wjx;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.r);
        this.r.addView(this.s);
        if (C877450YNo.LJI(this.b)) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LIZ(this.b)) {
                this.r.setVisibility(0);
                this.s.setVisibility(0);
                this.s.setText(getContext().getString(R.string.__res_0x7f118af5));
                return;
            } else if (privacyPermissionService.LJIIJJI(this.b)) {
                this.r.setVisibility(0);
                this.s.setVisibility(0);
                this.s.setText(getContext().getString(R.string.__res_0x7f113401));
                return;
            } else {
                this.s.setVisibility(8);
                this.r.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.r);
                return;
            }
        }
        PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService2.LJIIJJI(this.b) && !privacyPermissionService2.LJIILL(this.b)) {
            this.r.setVisibility(0);
            this.s.setVisibility(0);
            this.s.setText(getContext().getString(R.string.__res_0x7f113401));
        } else {
            this.s.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.r);
        }
    }

    public final void T2() {
        List<TextExtraStruct> list;
        Aweme aweme = this.b;
        if (aweme != null && aweme.getAuthor() != null && (list = this.b.getAuthor().textExtra) != null && this.p != null) {
            for (int i = 0; i < list.size(); i++) {
                TextExtraStruct textExtraStruct = list.get(i);
                int start = textExtraStruct.getStart();
                int end = textExtraStruct.getEnd();
                String searchText = textExtraStruct.getSearchText();
                String string = this.p.getText().toString();
                int length = string.length();
                if (textExtraStruct.getType() == 11 && start < end && start >= 0 && start <= length && end <= length && TextUtils.equals(searchText, string.substring(start, end))) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(this.p.getText());
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060976)), start, end, 33);
                    this.p.setText(spannableStringBuilder);
                }
            }
        }
    }

    public void V3() {
        TextView textView = this.o;
        if (textView == null) {
            return;
        }
        String strLIZIZ = C207520162h.LIZIZ(getContext(), this.b.getCreateTime() * 1000);
        if (this.b.getAnchorInfo() != null && this.b.getAnchorInfo().getType() != null && this.b.getAnchorInfo().getType().intValue() == 15 && this.b.getAnchorInfo().getExtra() != null) {
            try {
                OpenPlatformAnchorExtra openPlatformAnchorExtra = (OpenPlatformAnchorExtra) new Gson().fromJson(this.b.getAnchorInfo().getExtra(), OpenPlatformAnchorExtra.class);
                if (openPlatformAnchorExtra != null && openPlatformAnchorExtra.getBaseInfo() != null && openPlatformAnchorExtra.getBaseInfo().getAppName() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ);
                    sb.append("  ");
                    sb.append(openPlatformAnchorExtra.getBaseInfo().getAppName());
                    strLIZIZ = StringBuilderCache.release(sb);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.vh.bas70", "gtite", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        textView.setText(strLIZIZ);
    }

    public void v2() {
        FollowFeedCommentLayout followFeedCommentLayout;
        if ((Intrinsics.areEqual(this.p1, "general_search") && (C433901fi.LIZ() == 1 || C433901fi.LIZ() == 2)) || (followFeedCommentLayout = this.f2481J) == null) {
            return;
        }
        if (this.p2) {
            followFeedCommentLayout.setVisibility(0);
            this.f2481J.setPageType(this.u1);
            this.f2481J.setEventType(this.p1);
            this.f2481J.LIZ(this.b, this.c, this.d, this.f);
        } else {
            followFeedCommentLayout.setVisibility(8);
        }
        C872770Y5o c872770Y5o = this.V1;
        if (c872770Y5o != null) {
            c872770Y5o.LIZLLL = this.f2481J.getLayoutLikes();
        }
        if (this.V1 != null && this.S != null && this.itemView.getContext() != null) {
            if (this.V1.LJIILIIL) {
                this.S.setContentDescription(this.itemView.getContext().getString(R.string.__res_0x7f1130e2));
            } else {
                this.S.setContentDescription(this.itemView.getContext().getString(R.string.__res_0x7f1130e3));
            }
        }
        List<Runnable> list = this.T2;
        if (list != null) {
            ((ArrayList) list).add(new Runnable() { // from class: X.0Xqj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = this.a;
                    viewOnAttachStateChangeListenerC868360XvD.A3(viewOnAttachStateChangeListenerC868360XvD.f2481J);
                }
            });
        }
    }

    public void G2() {
        String strLIZLLL;
        boolean z;
        boolean z2;
        A2();
        C2();
        if (this.b.getAuthor() != null) {
            O3();
            if (this.p2) {
                this.i.setVisibility(0);
                if (this.b.getAuthor() != null && this.b.getAuthor().isLive()) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.e == null && this.n.booleanValue()) {
                    this.e = new C0YU2(z, this.l, this.k, this.f2485m);
                    v3();
                }
                if (this.y2 && !z) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (this.H3 == null && this.n.booleanValue() && z2) {
                    this.H3 = new AConsumerS106S0100000_19(this, 233);
                }
                UrlModel avatarThumb = null;
                if (C877450YNo.LJIIIIZZ(this.b) && this.n.booleanValue()) {
                    AvatarImageView avatarImageView = this.l;
                    if (this.b.getAuthor() != null) {
                        avatarThumb = this.b.getAuthor().getAvatarThumb();
                    }
                    int i = this.I;
                    FrescoHelper.LJI(avatarImageView, avatarThumb, i, i, "FollowViewHolderAvatar");
                    this.l.setContentDescription(getContext().getString(R.string.__res_0x7f1130e4));
                    ARunnableS357S0100000_21 aRunnableS357S0100000_21 = new ARunnableS357S0100000_21(this, 14);
                    if (this.C3) {
                        aRunnableS357S0100000_21.run();
                    } else {
                        ((HashSet) this.P3).add(aRunnableS357S0100000_21);
                    }
                } else {
                    CircleImageView circleImageView = this.k;
                    if (this.b.getAuthor() != null) {
                        avatarThumb = this.b.getAuthor().getAvatarThumb();
                    }
                    int i2 = this.I;
                    FrescoHelper.LJI(circleImageView, avatarThumb, i2, i2, "FollowViewHolderAvatar");
                }
                if (this.n.booleanValue()) {
                    this.e.LIZ(this.b.getAuthor(), this.H3, this.b);
                }
            } else {
                this.i.setVisibility(8);
            }
        }
        if (this.b.getAuthor() != null) {
            if (this.b.getAuthor() == null) {
                strLIZLLL = "";
            } else {
                strLIZLLL = UserNameUtils.LIZLLL(this.b.getAuthor());
            }
            if (!TextUtils.isEmpty(strLIZLLL)) {
                this.p.setText(strLIZLLL);
            } else {
                this.p.setText(C1345890l1E.LIZLLL(this.itemView.getContext(), 0, this.b.getNicknamePosition(), this.b.getAuthor().getNickname()));
                T2();
            }
            C0Z1W.LIZ().initStarBillBoardRank(this.p, this.b.getAuthor().getStarBillboardRank(), 4, W2(), new InterfaceC876020YIb() { // from class: X.0XvP
                @Override // X.InterfaceC876020YIb
                public final boolean onClick() {
                    ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = this.a;
                    InterfaceC868510XvS interfaceC868510XvS = viewOnAttachStateChangeListenerC868360XvD.f;
                    TextView textView = viewOnAttachStateChangeListenerC868360XvD.p;
                    View view = viewOnAttachStateChangeListenerC868360XvD.itemView;
                    Aweme aweme = viewOnAttachStateChangeListenerC868360XvD.b;
                    interfaceC868510XvS.LJIILIIL(textView, view, aweme, aweme.getAuthor());
                    return false;
                }
            });
        }
        final CharSequence text = this.p.getText();
        CircleImageView circleImageView2 = this.k;
        circleImageView2.setContentDescription(circleImageView2.getResources().getString(R.string.__res_0x7f110838, text));
        ViewCompat.setAccessibilityDelegate(this.p, new AccessibilityDelegateCompat() { // from class: X.09BF
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                if (accessibilityNodeInfoCompat != null && view != null) {
                    accessibilityNodeInfoCompat.setTooltipText(view.getResources().getString(R.string.__res_0x7f1130e1));
                    view.setContentDescription(text);
                }
            }
        });
        if (this.q != null) {
            if (!TextUtils.isEmpty(this.b.getRateScore()) && "rate".equalsIgnoreCase(this.y1)) {
                this.q.setVisibility(0);
                this.q.setStar(Float.parseFloat(this.b.getRateScore()));
            } else {
                this.q.setVisibility(8);
            }
        }
    }

    public void x2() {
        int iIndexOf;
        if (!this.b.isHashTag()) {
            this.b.convertChallengeToHashTag();
        }
        this.u.setMaxSize(55);
        String desc = this.b.getDesc();
        if (TextUtils.isEmpty(desc) && this.b.isLive() && this.b.getNewLiveRoomData() != null) {
            desc = this.b.getNewLiveRoomData().title;
        }
        if (!TextUtils.isEmpty(desc)) {
            this.u.setText(i2(desc));
            this.u.setVisibility(0);
            this.u.setSpanSize(UIUtils.sp2px(getContext(), 15.0f));
            this.u.setSpanStyle(1);
            this.u.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601f2));
            s2();
            this.u.setOnSpanTouchListener(new InterfaceC819010Vxo() { // from class: X.0XvY
                @Override // X.InterfaceC819010Vxo
                public void onTouchEvent(View view, MotionEvent motionEvent, TextExtraStruct textExtraStruct) {
                    if (motionEvent.getAction() == 0) {
                        this.a.z3();
                    }
                }
            });
            this.u.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0XiH
                @Override // X.InterfaceC1220540hl3
                public final void onClick(View view, TextExtraStruct textExtraStruct) {
                    this.LIZ.y3(view, textExtraStruct);
                }
            });
            Aweme aweme = this.b;
            W2();
            List<TextExtraStruct> listLIZ = j.LIZ(aweme);
            if (C861060XjR.LIZ) {
                MentionTextView mentionTextView = this.u;
                C861070XjS c861070XjS = new C861070XjS(true);
                mentionTextView.j = false;
                mentionTextView.LJJIFFI(listLIZ, c861070XjS);
            } else {
                this.u.LJJIFFI(listLIZ, new C861070XjS(true));
            }
            this.u.setMovementMethod(Z2());
            MentionTextView mentionTextView2 = this.u;
            mentionTextView2.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView2.getResources(), R.color.SDQuaternary));
            C1699130uCy.LIZ(this.b, this.u, true);
            if (this.u.getText() != null) {
                MentionTextView mentionTextView3 = this.u;
                mentionTextView3.setMaxSize(mentionTextView3.getText().length());
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) listLIZ;
                if (i < arrayList.size()) {
                    TextExtraStruct textExtraStruct = (TextExtraStruct) arrayList.get(i);
                    if (textExtraStruct.getType() == 11) {
                        String searchText = textExtraStruct.getSearchText();
                        String desc2 = this.b.getDesc();
                        SpannableString spannableString = new SpannableString(this.u.getText());
                        int length = spannableString.length();
                        if (searchText != null && desc2 != null && (iIndexOf = spannableString.toString().indexOf(desc2)) >= 0) {
                            textExtraStruct.setStart(textExtraStruct.getStart() + iIndexOf);
                            textExtraStruct.setEnd(textExtraStruct.getEnd() + iIndexOf);
                            int iMax = Math.max(textExtraStruct.getStart(), 0);
                            int iMin = Math.min(textExtraStruct.getEnd(), length);
                            if (iMin > iMax && TextUtils.equals(searchText, this.u.getText().toString().substring(iMax, iMin))) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060976)), iMax, iMin, 33);
                                this.u.setText(spannableString);
                            }
                        }
                    }
                    i++;
                } else {
                    return;
                }
            }
        } else {
            this.u.setText("");
            if (C1699130uCy.LIZ(this.b, this.u, true)) {
                this.u.setVisibility(0);
            } else {
                this.u.setVisibility(8);
            }
        }
    }

    public void D3(int i) {
        s3();
        W3();
    }

    public void R3(long j) {
        this.L1.postDelayed(this.V3, j);
    }

    public void handleMsg(Message message) {
        if (message.what == 0) {
            I3();
        }
    }

    public SpannableString i2(String str) {
        return e3(str);
    }

    @Override // X.InterfaceC887930Ylg
    public final void y(Aweme aweme) {
        this.V1.LIZLLL(aweme);
    }

    public void G3(View view) {
        InterfaceC868510XvS interfaceC868510XvS = this.f;
        if (interfaceC868510XvS != null) {
            View view2 = this.itemView;
            Aweme aweme = this.b;
            interfaceC868510XvS.LJIILIIL(view, view2, aweme, aweme.getAuthor());
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void Q(int i) {
        FollowFeedCommentLayout followFeedCommentLayout = this.f2481J;
        if (followFeedCommentLayout == null) {
            return;
        }
        followFeedCommentLayout.LJ(i);
    }

    public void w3(View view) {
        InterfaceC868510XvS interfaceC868510XvS = this.f;
        if (interfaceC868510XvS != null) {
            View view2 = this.itemView;
            Aweme aweme = this.b;
            interfaceC868510XvS.LJI(view, view2, aweme, aweme.getAuthor());
        }
    }

    public void A3(FollowFeedCommentLayout followFeedCommentLayout) {
        followFeedCommentLayout.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(getContext()), 1073741824), 0);
    }

    public long M2(MotionEvent motionEvent) {
        return (ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime()) + this.k4.getEventTime();
    }

    public void U3(View view) {
        b.LIZ(this.z);
        InterfaceC868510XvS interfaceC868510XvS = this.f;
        if (interfaceC868510XvS != null) {
            interfaceC868510XvS.LJIIL(this.b, view, this.itemView);
        }
    }

    public SpannableString e3(String str) {
        return C1345890l1E.LIZLLL(this.itemView.getContext(), 0, this.b.getPosition(), str);
    }

    public void j3(View view) {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4d__res_0x7f0ac553);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d11a5);
            this.h = (LottieAnimationView) viewStub.inflate();
        }
    }

    public void w2(UrlModel urlModel) {
        RemoteImageView remoteImageView = this.g;
        if (remoteImageView == null) {
            return;
        }
        FrescoHelper.LJFF(remoteImageView, urlModel, remoteImageView.getWidth(), this.g.getHeight(), null, new ControllerListener<ImageInfo>() { // from class: X.0XvZ
            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                this.LIZ.h3();
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                this.LIZ.h3();
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
                this.LIZ.h3();
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                this.LIZ.h3();
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                this.LIZ.h3();
            }
        }, "FollowViewHolderCover");
    }

    public void onViewDetachedFromWindow(View view) {
        DiggLayout diggLayout;
        this.g2 = false;
        X3();
        this.H1.LJIJJ(this.G3);
        QmiHandler.removeCallbacksAndMessages2(this.L1, null);
        if (!O2() && (diggLayout = this.B) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(diggLayout);
        }
        Function0<Unit> function0 = this.b1;
        if (function0 != null) {
            function0.invoke();
        }
        h3();
    }

    public void onViewAttachedToWindow(View view) {
        this.g2 = true;
        this.H1.LJIJI(this.G3);
        ThreadUtils.runOnUiThread(new ARunnableS357S0100000_21(this, 16));
        f3();
        IAwemeCollectEventDispatcher iAwemeCollectEventDispatcher = this.V0;
        Aweme aweme = this.b;
        String aid = "";
        if (aweme != null && aweme.getAid() != null) {
            aid = this.b.getAid();
        }
        this.b1 = iAwemeCollectEventDispatcher.LIZIZ(aid, new C1EIE() { // from class: X.0XvR
            @Override // X.C1EIE
            public final void K(String str, boolean z) {
                long collectCount;
                ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = this.a;
                Aweme awemeById = viewOnAttachStateChangeListenerC868360XvD.P0.getAwemeById(str);
                CollectView collectView = viewOnAttachStateChangeListenerC868360XvD.W;
                if (collectView != null && awemeById != null) {
                    if (awemeById.getStatistics() == null) {
                        collectCount = 0;
                    } else {
                        collectCount = awemeById.getStatistics().getCollectCount();
                    }
                    collectView.LIZ(collectCount, z, true);
                }
            }
        }, (ComponentActivity) getContext());
        Iterator it = ((HashSet) this.P3).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((HashSet) this.P3).clear();
    }

    public void H3(Aweme aweme) {
        long j;
        String aid;
        if (aweme != null && aweme.getStatus() != null) {
            if (!AccountProxyService.userService().isLogin()) {
                Aweme aweme2 = this.b;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = "";
                }
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                String str = this.p1;
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", aid);
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
                AccountProxyService.showLogin(currentActivity, str, "click_like", c0vss.LIZ);
                return;
            }
            C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
            if (c890720YqBLJIIJJI != null) {
                c890720YqBLJIIJJI.LJFF(aweme.getAid());
            }
            C872770Y5o c872770Y5o = this.V1;
            if (c872770Y5o != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (f3() != null) {
                    j = f3().LIZLLL;
                } else {
                    j = 0;
                }
                c872770Y5o.LJIIIIZZ(jCurrentTimeMillis - j, aweme);
            }
            if (!PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                this.B.LIZIZ(this.k4.getX(), this.k4.getY());
            }
        }
    }

    public void n3(FollowFeedLayout followFeedLayout) {
        int iLIZ;
        this.g = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.b3);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.ocl);
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.n_t_res_0x7f0a5f91);
        this.k = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.user_avatar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.bfe);
        this.l = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._3z6_res_0x7f0ac27b);
        this.f2485m = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._31x_res_0x7f0ac2c2);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._12h_res_0x7f0ab63c);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.tv_user_name);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._24a_res_0x7f0abcd2);
        this.q = (RatingBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.ve0);
        this.r = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.e_4_res_0x7f0a263d);
        this.f2486t = (FollowFeedTagLayout2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.jca);
        this.u = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.tv_desc);
        this.v = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.f55);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._15j_res_0x7f0ab6b6);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.mr4);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._1y6_res_0x7f0ab5b5);
        this.V = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.oab);
        this.f2483X = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.d5n);
        this.f2484Y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._1yo_res_0x7f0ab5a3);
        this.z = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.x37);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._2_6_res_0x7f0abde6);
        this.B = (DiggLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.f6p);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._2_x_res_0x7f0abe05);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.pry);
        this.E = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.x9__res_0x7f0a9e2e);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.x9_);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._2_v_res_0x7f0abe03);
        this.H = (FollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.jbj);
        this.f2481J = (FollowFeedCommentLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.ocf);
        this.K = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.p23);
        this.L = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.jyl);
        this.M = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._3de_res_0x7f0abee2);
        this.N = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._2an_res_0x7f0ab824);
        this.f2482O = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.ock);
        this.P = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.otl);
        this.R = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.oac);
        this.S = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.oa8);
        this.T = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.ohf);
        this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.n_7);
        this.Q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id.myl);
        this.I = followFeedLayout.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705dc);
        ViewGroup viewGroup = this.f2482O;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS58S0100000_21(this, 88));
        }
        View view = this.R;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS58S0100000_21(this, 89));
        }
        View view2 = this.T;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS58S0100000_21(this, 91));
        }
        View view3 = this.S;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS58S0100000_21(this, 93));
        }
        TextView textView = this.C;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 94));
        }
        View view4 = this.U;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS58S0100000_21(this, 95));
        }
        ImageView imageView = this.Q;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS58S0100000_21(this, 96));
        }
        if (TextUtils.equals(this.p1, "general_search") && (iLIZ = C433901fi.LIZ()) != 0) {
            if (iLIZ == 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.eyw);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            } else {
                TextView textView2 = this.w;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f113e68);
                }
                TextView textView3 = this.y;
                if (textView3 != null) {
                    textView3.setText(R.string.__res_0x7f111617);
                }
                TextView textView4 = this.A;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    this.A.setTextSize(1, 12.0f);
                    this.A.setText(R.string.__res_0x7f11b76a);
                }
                if (iLIZ == 3) {
                    return;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ocf);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
    }

    @Override // X.InterfaceC887930Ylg
    public final void LLLZ(int i, Boolean bool) {
        FollowFeedCommentLayout followFeedCommentLayout = this.f2481J;
        if (followFeedCommentLayout == null) {
            return;
        }
        followFeedCommentLayout.LIZLLL(i, bool);
    }

    public void y3(View view, TextExtraStruct textExtraStruct) {
        InterfaceC868510XvS interfaceC868510XvS = this.f;
        if (interfaceC868510XvS != null) {
            interfaceC868510XvS.LJIILL(view, this.itemView, this.b, textExtraStruct, null);
        }
    }

    public static void q2(float f, View view) {
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin = (int) C085A.LIZ(f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public CollectView S2(View rootView, CollectHelper helper) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(helper, "helper");
        return new CollectView(rootView, helper, CollectView.LJFF, CollectView.LJI);
    }

    public void m3(InterfaceC872300Y3t interfaceC872300Y3t, InterfaceC872790Y5q interfaceC872790Y5q) {
        if (this.v != null) {
            TextView textView = this.w;
            if (C433901fi.LIZIZ(this.p1)) {
                textView = new TextView(getContext());
            }
            this.V1 = new C872770Y5o(interfaceC872300Y3t.getContext(), this.v, textView, interfaceC872790Y5q, r3());
        }
    }

    public final void p2(View view, float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
        marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), f);
        marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
        marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 0.0f);
    }

    public void k2(View view, Boolean bool) {
        if (InteractionSizeExperiment.INSTANCE.isOpen() || bool.booleanValue()) {
            if (view != null) {
                m2(0.0f, 0.0f, view);
                int paddingLeft = view.getPaddingLeft();
                float f = d.LIZ;
                view.setPadding(paddingLeft, (int) d.LIZ, view.getPaddingRight(), view.getPaddingBottom());
            }
            int iD3 = d3() / 4;
            View view2 = this.S;
            ImageView imageView = this.v;
            float f2 = d.LIZ;
            float f3 = d.LIZIZ;
            TextView textView = this.w;
            Boolean bool2 = Boolean.TRUE;
            j2(view2, iD3, imageView, f3, textView, 6.0f, bool2);
            j2(this.V, iD3, this.f2483X, f3, this.f2484Y, 6.0f, bool2);
            j2(this.R, iD3, this.x, f3, this.y, 6.0f, bool2);
            j2(this.T, iD3, this.z, f3, this.A, 6.0f, bool2);
            j2(this.f2482O, iD3, this.L, f3, this.N, 6.0f, bool2);
        }
    }

    public final void m2(float f, float f2, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), f);
        marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), f2);
    }

    public final void o2(float f, float f2, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.topMargin = (int) UIUtils.dip2Px(getContext(), f);
        marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), f2);
    }

    public void a4(int i, int i2, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int[] iArr = new int[2];
        int iD3 = d3();
        int iC3 = c3();
        if (C860380XiL.LIZ()) {
            iC3 = C860380XiL.LIZIZ();
            iD3 = C860380XiL.LIZJ();
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 16.0f);
        float f = i2 / i;
        if (i > i2) {
            int i3 = (int) (iD3 - (fDip2Px * 2.0f));
            iArr[0] = i3;
            iArr[1] = (int) (i3 * f);
        } else {
            int i4 = (int) (iD3 * 0.72f);
            iArr[0] = i4;
            iArr[1] = (int) (i4 * f);
        }
        float f2 = iC3 * 0.72f;
        if (iArr[1] > f2) {
            int i5 = (int) f2;
            iArr[1] = i5;
            iArr[0] = (int) (i5 / f);
        }
        layoutParams.width = iArr[0];
        layoutParams.height = iArr[1];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final void l3(View view, String str, boolean z) {
        if (!z && SearchVideoCardPerformanceOptimize.LIZ()) {
            if (view != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3dd_res_0x7f0abee1);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0r);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3dd_res_0x7f0abee1).setVisibility(8);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0r).setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f0s);
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d30ed);
            this.g1 = viewStub.inflate();
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3dd_res_0x7f0abee1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f0r);
        if (z) {
            if (textView != null) {
                textView.setText(str);
                textView.setFilters(new InputFilter[]{new InputFilter.LengthFilter(8)});
                textView.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                return;
            }
            return;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd A[PHI: r1
      0x00cd: PHI (r1v6 boolean) = (r1v5 boolean), (r1v8 boolean) binds: [B:53:0x00ca, B:43:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLILL(int r6, com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r7, java.util.Map<java.lang.Object, java.util.Set<java.lang.String>> r8) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            java.lang.Object r3 = r8.get(r0)
            java.util.Set r3 = (java.util.Set) r3
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r3 == 0) goto Lc8
            if (r0 == 0) goto Lc8
            r5.b = r0
            com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
            java.lang.Object r1 = r8.get(r0)
            java.util.Set r1 = (java.util.Set) r1
            r4 = 1
            if (r1 == 0) goto Lcf
            java.lang.String r0 = "width"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L31
            java.lang.String r0 = "height"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto Lcf
        L31:
            r2 = 1
        L32:
            java.lang.String r1 = "text_extra"
            boolean r0 = r3.contains(r1)
            if (r0 != 0) goto L3c
            if (r2 == 0) goto L3f
        L3c:
            r5.r2()
        L3f:
            java.lang.String r0 = "author"
            boolean r0 = r3.contains(r0)
            if (r0 != 0) goto L4f
            java.lang.String r0 = "nickname_position"
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L52
        L4f:
            r5.G2()
        L52:
            java.lang.String r0 = "video_abstract"
            boolean r0 = r3.contains(r0)
            if (r0 != 0) goto L68
            java.lang.String r0 = "desc"
            boolean r0 = r3.contains(r0)
            if (r0 != 0) goto L68
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
        L68:
            r5.x2()
        L6b:
            java.lang.String r0 = "user_digged"
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L76
            r5.z2()
        L76:
            java.lang.String r0 = "collect_stat"
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L81
            r5.u2()
        L81:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            java.lang.Object r1 = r8.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.getAweme()
            if (r1 == 0) goto Lb5
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            java.lang.Object r2 = r8.get(r0)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto Lb5
            java.lang.String r0 = "anchor_info"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto Lc9
            r1 = 1
        La6:
            java.lang.String r0 = "with_fusion_goods"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto Lcd
        Lae:
            if (r1 != 0) goto Lb2
            if (r4 == 0) goto Lb5
        Lb2:
            r5.H2()
        Lb5:
            java.lang.String r0 = "comment_list"
            boolean r1 = r3.contains(r0)
            java.lang.String r0 = "cmt_swt"
            boolean r0 = r3.contains(r0)
            if (r1 != 0) goto Lc5
            if (r0 == 0) goto Lc8
        Lc5:
            r5.v2()
        Lc8:
            return
        Lc9:
            r1 = 0
            if (r2 == 0) goto Lcd
            goto La6
        Lcd:
            r4 = 0
            goto Lae
        Lcf:
            r2 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC868360XvD.LLILL(int, com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed, java.util.Map):void");
    }

    public boolean p3(MotionEvent motionEvent, MotionEvent motionEvent2, MotionEvent motionEvent3, Context context) {
        return r.LIZ(motionEvent, motionEvent2, motionEvent3, context);
    }

    public void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        this.b = aweme;
        this.itemView.setTag(aweme);
        this.c = list;
        this.f = interfaceC868510XvS;
        this.d = list2;
        if (SearchVideoChunkClearExp.isEnable()) {
            this.G3.LJIIIZ();
        }
        if (this.b != null) {
            r2();
            L2();
        }
        f3();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    @Override // X.InterfaceC887930Ylg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p1(com.ss.android.ugc.aweme.feed.model.AwemeStatus r7, com.ss.android.ugc.aweme.base.model.UrlModel r8, int r9, int r10) {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r0.getStatus()
            if (r0 == 0) goto L15
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            com.ss.android.ugc.aweme.feed.model.AwemeStatus r1 = r0.getStatus()
            int r0 = r7.getPrivateStatus()
            r1.setPrivateStatus(r0)
        L15:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            r0.setLabelPrivate(r8)
            r2 = 1
            r4 = 11
            r3 = 14
            if (r8 == 0) goto Lc1
            com.ss.android.ugc.aweme.feed.model.AwemeLabelModel r1 = new com.ss.android.ugc.aweme.feed.model.AwemeLabelModel
            r1.<init>()
            if (r9 != r3) goto Lb5
            r1.setLabelType(r3)
        L2b:
            r1.setUrlModels(r8)
        L2e:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r6.b
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r5.videoLabels
            if (r0 != 0) goto L3b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.videoLabels = r0
        L3b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            if (r0 == 0) goto L51
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            int r0 = r0.size()
            r5 = 0
            if (r0 != 0) goto L65
            if (r1 == 0) goto L51
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            r0.add(r5, r1)
        L51:
            if (r8 == 0) goto L5d
            java.util.List r0 = r8.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 == 0) goto L64
        L5d:
            X.0Wjx r1 = r6.s
            r0 = 8
            r1.setVisibility(r0)
        L64:
            return
        L65:
            if (r1 == 0) goto L95
            r5 = 0
        L68:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            int r0 = r0.size()
            if (r5 >= r0) goto L51
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            java.lang.Object r0 = r0.get(r5)
            com.ss.android.ugc.aweme.feed.model.AwemeLabelModel r0 = (com.ss.android.ugc.aweme.feed.model.AwemeLabelModel) r0
            if (r0 == 0) goto L8b
            int r0 = r0.getLabelType()
            r1.getLabelType()
            if (r0 == r2) goto L8b
            if (r0 == r4) goto L8b
            if (r0 != r3) goto L92
        L8b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            r0.set(r5, r1)
        L92:
            int r5 = r5 + 1
            goto L68
        L95:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            java.util.List<com.ss.android.ugc.aweme.feed.model.AwemeLabelModel> r0 = r0.videoLabels
            java.util.Iterator r1 = r0.iterator()
        L9d:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.AwemeLabelModel r0 = (com.ss.android.ugc.aweme.feed.model.AwemeLabelModel) r0
            if (r10 != r2) goto L9d
            int r0 = r0.getLabelType()
            if (r0 != r2) goto L9d
            r1.remove()
            goto L9d
        Lb5:
            if (r9 != r4) goto Lbc
            r1.setLabelType(r4)
            goto L2b
        Lbc:
            r1.setLabelType(r2)
            goto L2b
        Lc1:
            r1 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC868360XvD.p1(com.ss.android.ugc.aweme.feed.model.AwemeStatus, com.ss.android.ugc.aweme.base.model.UrlModel, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0XvM] */
    public ViewOnAttachStateChangeListenerC868360XvD(FollowFeedLayout followFeedLayout, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, InterfaceC872790Y5q interfaceC872790Y5q) {
        super(followFeedLayout);
        this.n = Boolean.TRUE;
        this.P0 = AwemeService.LJIJI();
        this.V0 = AwemeCollectEventDispatcherServiceImp.LIZJ();
        this.P1 = new Rect();
        this.T1 = new int[2];
        this.p2 = true;
        this.u2 = true;
        int i = 0;
        this.x2 = false;
        this.y2 = false;
        this.T2 = null;
        this.V2 = false;
        this.o3 = false;
        this.C3 = true;
        this.G3 = new ScrollStateObserver() { // from class: X.0XvK
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
            public final void LJ() {
                this.j.W3();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final int LJIIJJI() {
                return this.j.V2();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJ() {
                this.j.B3();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJI() {
                this.j.getClass();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJ() {
                this.j.C3();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJ() {
                this.j.E3();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final Rect getLocation() {
                return this.j.getLocation();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final View LJIILIIL() {
                Object obj = (SearchPlayer) k.LIZIZ(this.j.itemView, SearchPlayer.class);
                if (obj instanceof View) {
                    return (View) obj;
                }
                return (View) k.LIZIZ(this.j.itemView, KeepSurfaceTextureView.class);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final String LJIIL() {
                Aweme aweme;
                String strA3 = this.j.a3();
                if (TextUtils.isEmpty(strA3) && (aweme = this.j.b) != null && aweme.getAuthor() != null) {
                    return UserNameUtils.LIZ(this.j.b.getAuthor());
                }
                return strA3;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJLI(int i2) {
                this.j.D3(i2);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJI(int i2) {
                this.j.F3(i2);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJIIJ(int i2) {
                super.LJJIIJ(i2);
                this.j.P3(i2);
            }
        };
        this.P3 = new HashSet();
        this.V3 = new Runnable() { // from class: X.0XvM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FollowFeedCommentLayout followFeedCommentLayout;
                Aweme aweme = this.a.b;
                if (aweme != null && aweme.getAuthor() != null && TextUtils.equals(this.a.b.getAuthor().getUid(), AccountProxyService.userService().getCurUserId())) {
                    return;
                }
                ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = this.a;
                if (viewOnAttachStateChangeListenerC868360XvD.p2 && (followFeedCommentLayout = viewOnAttachStateChangeListenerC868360XvD.f2481J) != null) {
                    followFeedCommentLayout.LJII();
                }
            }
        };
        this.b4 = false;
        ATListenerS627S0100000_21 aTListenerS627S0100000_21 = new ATListenerS627S0100000_21(this, 7);
        this.m4 = aTListenerS627S0100000_21;
        if (C1IUN.LIZJ.LJLLJ(ActivityStack.getTopActivity())) {
            this.p1 = "general_search";
        }
        this.b2 = interfaceC872300Y3t;
        this.H1 = a0Var;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseFollowViewHolder_<init>_mHandler");
        this.L1 = weakHandler;
        l2();
        i3(followFeedLayout);
        n3(followFeedLayout);
        j3(followFeedLayout);
        followFeedLayout.setOnAttachStateChangeListener(this);
        L3();
        if (this.H != null && !SearchVideoCardPerformanceOptimize.LIZ()) {
            this.G2 = new C19442610vF((InterfaceC1382030lxW) this.H, (InterfaceC19442910vI) new C19321610bj() { // from class: X.0XvV
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterFrom() {
                    return this.LIZ.W2();
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i2, User user) {
                    InterfaceC868510XvS interfaceC868510XvS = this.LIZ.f;
                    if (interfaceC868510XvS != null) {
                        interfaceC868510XvS.LIZJ();
                    }
                }
            }, false);
        }
        LongPressLayout longPressLayout = this.K;
        if (longPressLayout != null) {
            longPressLayout.setTapListener(aTListenerS627S0100000_21);
            this.K.setDisabilityOnClickListener(new ACListenerS58S0100000_21(this, 102));
            this.K.setTimeInterval(C0UMS.LIZ());
        }
        m3(interfaceC872300Y3t, interfaceC872790Y5q);
        if (this.V != null) {
            if (!OpenCollectExp.INSTANCE.isEnable()) {
                this.V.setVisibility(8);
            }
            CollectHelper collectHelper = new CollectHelper(getContext(), this.p1);
            this.H0 = collectHelper;
            this.W = S2(this.V, collectHelper);
            CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
            this.L0 = collectActionPresenter;
            collectActionPresenter.setEnterFrom(this.p1);
            this.L0.setShowCollectToast(false);
            this.L0.setShowUnCollectToast(false);
            this.L0.LJJ(new InterfaceC1341470ku6() { // from class: X.0XvQ
                @Override // X.InterfaceC1341470ku6
                public final void onCollectSuccess(BaseResponse baseResponse) {
                }

                @Override // X.InterfaceC1341470ku6
                public final void onCollectFailed(Exception exc) {
                    IAwemeCollectEventDispatcher.CollectEventReason collectEventReason;
                    ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = this.a;
                    IAwemeService iAwemeService = viewOnAttachStateChangeListenerC868360XvD.P0;
                    Aweme aweme = viewOnAttachStateChangeListenerC868360XvD.b;
                    int i2 = !aweme.isCollected() ? 1 : 0;
                    if (this.a.b.isCollected()) {
                        collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.UN_COLLECT;
                    } else {
                        collectEventReason = IAwemeCollectEventDispatcher.CollectEventReason.COLLECT;
                    }
                    iAwemeService.LJIILL(aweme, i2, collectEventReason);
                }
            });
        }
        o3();
        if (InteractionSizeExperiment.INSTANCE.isOpen()) {
            float f = d.LIZ;
            TextView[] textViewArr = {this.w, this.y, this.f2484Y, this.A, this.N};
            do {
                TextView textView = textViewArr[i];
                if (textView != null) {
                    textView.setTextSize(1, 13.0f);
                }
                i++;
            } while (i < 5);
        }
        k2(this.Z, Boolean.FALSE);
    }

    public final void j2(View view, int i, View view2, float f, View view3, float f2, Boolean bool) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            if (view instanceof LinearLayout) {
                if (!InteractionSizeExperiment.INSTANCE.isOpen() && !bool.booleanValue()) {
                    ((LinearLayout) view).setGravity(16);
                } else {
                    ((LinearLayout) view).setGravity(17);
                }
            }
        }
        if (view2 != null) {
            float f3 = d.LIZ;
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = (int) f;
                layoutParams2.height = (int) f;
            }
            int i2 = (int) 0.0f;
            view2.setPadding(i2, i2, i2, i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
        if (view3 != null) {
            m2(f2, 0.0f, view3);
        }
    }
}
