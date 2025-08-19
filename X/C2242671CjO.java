package X;

import Y.AObjectS335S0100000_48;
import Y.ARunnableS384S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingChangeReason;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.view.MultiLabelView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.model.router.DanmakuRelatedParams;
import com.ss.android.ugc.aweme.model.router.LongVideoRelatedParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoEnterPlayerParams;
import com.ss.android.ugc.aweme.model.router.RelatedVideoPlaySharedInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DanmakuInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.ViewNoticeStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticePageStableOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.NotificationTextFollowUserBtn;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.aweme.views.RelationLabelTextView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1CjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242671CjO extends ViewOnClickListenerC2242151CiY {
    public MentionTextView A;
    public ConstraintLayout B;
    public VoteNotice C;
    public Set<String> C1;
    public final C2242951Cjq C2;
    public View C3;
    public AtMe D;
    public CommentNotice E;
    public DiggNotice F;
    public FrameLayout G;
    public String G2;
    public DuxTextView G3;
    public ViewNoticeStruct H;
    public View H0;
    public ConstraintLayout H1;
    public INoticeMobParams H2;
    public final int H3;
    public C2240861CgT I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC2242571CjE f4658J;
    public C2240871CgU K;
    public View L;
    public InterfaceC1861020yQ5 L0;
    public RemoteImageView L1;
    public RelationLabelTextView M;
    public DmtTextView N;

    /* renamed from: O, reason: collision with root package name */
    public MultiLabelView f4659O;
    public C2242211Cie P;
    public DmtTextView P0;
    public RemoteImageView P1;
    public final NoticeEmojiImageController P2;
    public BaseNotice Q;
    public C19442610vF R;
    public NotificationTextFollowUserBtn S;
    public String T;
    public FrameLayout T1;
    public final Set<View> T2;
    public String U;
    public boolean V;
    public DmtTextView V0;
    public String V1;
    public View V2;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f4660X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4661Y;
    public boolean Z;
    public RemoteRoundImageView b1;
    public LinearLayoutCompat b2;
    public ImageView g1;
    public FrameLayout g2;
    public final FragmentActivity k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public AvatarImageWithVerify f4662m;
    public ImageView n;
    public AvatarImageView o;
    public DuxTextView o3;
    public ViewGroup p;
    public FrameLayout p1;
    public RemoteRoundImageView p2;
    public AvatarImageView q;
    public AvatarImageView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public RemoteImageView f4663t;
    public RemoteImageView u;
    public User u1;
    public ImageView u2;
    public ViewGroup v;
    public Fragment v1;
    public DuxTextView v2;
    public TextView w;
    public TextView x;
    public ICommentInputManager x1;
    public ColorRingView x2;
    public RelationUserNameBlock y;
    public C1054290dQu y1;
    public InterfaceC1853100yDJ y2;
    public MentionTextView z;

    @Override // X.ViewOnClickListenerC2242151CiY
    public final boolean x2() {
        return true;
    }

    public final void J2() {
        this.S.setVisibility(8);
    }

    public final void L2() {
        if (this.E != null && this.Q != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJIL(this.E.getAweme());
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.k, "//comment/merge/detail");
            smartRouteBuildRoute.withParam("notice_id", this.Q.getNid());
            smartRouteBuildRoute.withParam("comment_notice_type", this.E.getCommentType());
            smartRouteBuildRoute.open();
        }
    }

    public final String M2() {
        switch (this.E.getCommentType()) {
            case 11:
            case 14:
                return "comment_a";
            case 12:
            case 15:
                return "comment_b";
            case 13:
            case 16:
                return "comment_c";
            default:
                return "";
        }
    }

    @Override // X.ViewOnClickListenerC2242151CiY
    public final INoticeMobParams p2() {
        INoticeMobParams iNoticeMobParamsInvoke;
        INoticeMobParams containGraph = NoticeMobParams.create().setContainGraph(this.P2.LIZ());
        C2241631Chi c2241631Chi = this.j;
        if (c2241631Chi != null) {
            Function0<? extends INoticeMobParams> function0 = c2241631Chi.LIZ.LIZJ;
            if (function0 != null) {
                iNoticeMobParamsInvoke = function0.invoke();
            } else {
                iNoticeMobParamsInvoke = null;
            }
            containGraph.put(iNoticeMobParamsInvoke);
        }
        return containGraph;
    }

    public final void H2() {
        Aweme aweme;
        CommentNotice commentNotice = this.E;
        if (commentNotice == null) {
            return;
        }
        if (commentNotice.getCommentType() == 25 && this.E.getComment() != null && this.E.getComment().getNoticeCoverAweme() != null) {
            aweme = this.E.getComment().getNoticeCoverAweme();
        } else {
            aweme = this.E.getAweme();
        }
        if (aweme != null) {
            boolean z = true;
            if (aweme.getStatus() != null && aweme.getStatus().isDelete()) {
                this.V = true;
                FrescoHelper.bindDrawableResource(this.f4663t, C2242891Cjk.LIZ());
            } else if (C21629519e6.LJIJI(aweme)) {
                this.V = false;
                this.f4661Y = MomentService.INSTANCE.LJJJJJL(aweme, this.f4663t, this.E, C2242891Cjk.LIZ());
            } else {
                this.V = false;
                if (aweme.getAwemeType() == 2) {
                    if (!CollectionUtils.isEmpty(aweme.getImageInfos()) && aweme.getImageInfos().get(0) != null) {
                        FrescoHelper.LJIIJJI(aweme.getImageInfos().get(0).getLabelThumb(), this.f4663t);
                    }
                } else if (aweme.getVideo() != null && aweme.getVideo().getOriginCover() != null) {
                    FrescoHelper.LJIIJJI(aweme.getVideo().getOriginCover(), this.f4663t);
                }
            }
            if (!this.V && !this.f4661Y && !ViewOnClickListenerC2242151CiY.D2(aweme, this.Q)) {
                z = false;
            }
            T2(z);
        } else if (this.E.getCommentType() != 31 && this.E.getCommentType() != 32) {
            FrescoHelper.bindDrawableResource(this.f4663t, C2242891Cjk.LIZ());
        } else if (this.E.getComment() != null && this.E.getComment().getCommentExtra() != null && this.E.getComment().getCommentExtra().getHotSpotCommentInfo() != null && this.E.getComment().getCommentExtra().getHotSpotCommentInfo().getCoverUrl() != null) {
            FrescoHelper.LJIIJJI(this.E.getComment().getCommentExtra().getHotSpotCommentInfo().getCoverUrl(), this.f4663t);
        }
        if (ViewOnClickListenerC2242151CiY.D2(aweme, this.Q)) {
            FrescoHelper.bindDrawableResource(this.f4663t, C2242891Cjk.LIZ());
        }
    }

    public final void U2(int i) {
        this.n.setVisibility(0);
        this.n.setImageResource(i);
    }

    @Override // X.ViewOnClickListenerC2242151CiY, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            I2(view, this);
        } else {
            OperateMonitor.onClick(view, C2242671CjO.class.getName());
            I2(view, this);
        }
    }

    @Override // X.ViewOnClickListenerC2242151CiY
    public final void A2(boolean z) {
        super.A2(z);
        if (z) {
            if (!this.Z) {
                this.L.setVisibility(8);
                C194738110r.LIZIZ(this.B, true);
                this.Z = true;
                return;
            }
            return;
        }
        this.L.setVisibility(0);
        C194738110r.LIZ(this.B);
    }

    public final void N2(User user) {
        this.S.setVisibility(0);
        this.R = new C19442610vF((InterfaceC1382030lxW) this.S, (InterfaceC19442910vI) new C19321610bj() { // from class: X.1Cje
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 23;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return 8;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "message";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterMethod() {
                return "message_label";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user2) throws Resources.NotFoundException {
                this.LIZ.S.LJIIIZ(i, user2.getFollowerStatus());
                C2242281Cil.LIZJ(i, user2, null);
            }
        }, false);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "InteractiveNotificationHolder_initTextFollowBtn_followHandler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        final ARunnableS384S0100000_48 aRunnableS384S0100000_48 = new ARunnableS384S0100000_48(this, 25);
        C19442610vF c19442610vF = this.R;
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.1Cja
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                C2242671CjO c2242671CjO = this.LIZ;
                Handler handler = transmitHandler2;
                Runnable runnable = aRunnableS384S0100000_48;
                c2242671CjO.getClass();
                if (followStatus.getFollowStatus() != 1 && followStatus.getFollowStatus() != 2) {
                    if (followStatus.getFollowStatus() == 0) {
                        QmiHandler.removeCallbacks2(handler, runnable);
                        c2242671CjO.S.setVisibility(0);
                        return;
                    }
                    return;
                }
                handler.postDelayed(runnable, 2000L);
            }
        };
        c19442610vF.LJ(user);
    }

    public final void R2(List<User> list) {
        this.p.setVisibility(0);
        this.f4662m.setVisibility(8);
        this.o.setVisibility(8);
        NotificationColorRingUtil.LJ(this.l, this.y2);
        FrescoHelper.LJIIJJI(list.get(0).getAvatarThumb(), this.r);
        FrescoHelper.LJIIJJI(list.get(1).getAvatarThumb(), this.q);
    }

    public final void T2(boolean z) {
        int i;
        if (z) {
            i = R.color.transparent;
        } else {
            i = R.color.__res_0x7f0600f2;
        }
        this.f4663t.getHierarchy().getRoundingParams().setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f4663t.getContext(), i), UIUtils.dip2Px(this.f4663t.getContext(), 0.5f));
    }

    public final void W2(User user) {
        if (user == null) {
            return;
        }
        if (this.y == null) {
            TextView textView = this.w;
            AObjectS335S0100000_48 aObjectS335S0100000_48 = new AObjectS335S0100000_48(this, 15);
            C19439810un c19439810un = new C19439810un();
            aObjectS335S0100000_48.invoke(c19439810un);
            this.y = new RelationUserNameBlock(textView, null, new C19439710um(c19439810un));
        }
        RelationUserNameBlock relationUserNameBlock = this.y;
        getAdapterPosition();
        relationUserNameBlock.LIZ(user);
    }

    public final void G2(String str) {
        String strLIZJ = C1754620veT.LIZJ(str);
        if (!strLIZJ.isEmpty()) {
            if (this.L0 == null) {
                this.L0 = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup)) {
                C1849310y7C c1849310y7CNewBuilder = StreakUIConfigParams.newBuilder();
                c1849310y7CNewBuilder.LIZ.setIconWidth(14);
                c1849310y7CNewBuilder.LIZ.setIconHeight(18);
                c1849310y7CNewBuilder.LIZ.setIcon2TextMargin(2);
                c1849310y7CNewBuilder.LIZ.setRootViewLeftMargin(4);
                c1849310y7CNewBuilder.LIZ.setTextSizeDp(14);
                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZJ, "notification", false, c1849310y7CNewBuilder.LIZ, (WeakReference<InterfaceC1082350eAA>) null);
                InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.L0;
                if (interfaceC1861020yQ5 != null) {
                    interfaceC1861020yQ5.setViewVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    this.L0.LIZ(c15ny);
                }
            }
        }
    }

    public static void I2(View view, C2242671CjO c2242671CjO) {
        String str;
        ColorRingView colorRingView;
        c2242671CjO.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && !c2242671CjO.z2()) {
            super.onClick(view);
            if (c2242671CjO.s2()) {
                Context context = view.getContext();
                if (context != null) {
                    DmtToast.makeNeutralToast(context, c2242671CjO.e).show();
                }
            } else if (C1853500yDx.LIZIZ.LJIIIIZZ() && view.getId() == R.id.iv_avatar && (colorRingView = c2242671CjO.x2) != null && colorRingView.LIZIZ()) {
                NotificationColorRingUtil.LIZ(c2242671CjO.Q, c2242671CjO.l, c2242671CjO.f4662m, c2242671CjO.n, c2242671CjO.v1);
            } else {
                BaseNotice baseNotice = c2242671CjO.Q;
                if (baseNotice != null && baseNotice.getCompatTipStruct() != null && c2242671CjO.Q.getCompatTipStruct().getShowCompatTip() && (view.getId() == R.id.sef || view.getId() == R.id.sev || view.getId() == R.id.ste)) {
                    DuxToast.showText(c2242671CjO.k, c2242671CjO.Q.getCompatTipStruct().getToastText());
                } else {
                    List<InterfaceC2242861Cjh> list = C2242751CjW.LIZ;
                    InterfaceC2242861Cjh interfaceC2242861CjhLIZ = C2242751CjW.LIZ(c2242671CjO.Q);
                    if (interfaceC2242861CjhLIZ != null) {
                        interfaceC2242861CjhLIZ.LIZJ(view, c2242671CjO);
                    } else {
                        if (c2242671CjO.Q == null) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        C1300550jq6.LIZ("click_notice_null", str, null);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c2242671CjO.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.vie.InteractiveNotificationHolder", "com_ss_android_ugc_aweme_socialnotice_view_viewholder_InteractiveNotificationHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C2242671CjO(View view, FragmentActivity fragmentActivity) {
        super(view);
        this.T = "message";
        new HashSet();
        this.G2 = "";
        NoticeEmojiImageController noticeEmojiImageController = new NoticeEmojiImageController();
        this.P2 = noticeEmojiImageController;
        HashSet hashSet = new HashSet();
        this.T2 = hashSet;
        int iLIZ = NoticePageStableOptExperiment.LIZ();
        this.H3 = iLIZ;
        this.k = fragmentActivity;
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdt);
        this.o = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sd3);
        this.f4662m = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_9_res_0x7f0a78cf);
        this.u = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scp);
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sco);
        this.f4663t = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sev);
        this.G = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sd6);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.seb);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dfx);
        this.z = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sec);
        this.A = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdw);
        this.B = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sef);
        this.L = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ses);
        this.M = (RelationLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._25h_res_0x7f0abd02);
        this.N = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2jt_res_0x7f0ab995);
        this.f4659O = (MultiLabelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kqz);
        this.S = (NotificationTextFollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sen);
        this.P0 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eb__res_0x7f0a20c4);
        this.V0 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_p);
        this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdy);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ste);
        this.q = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bjn);
        this.r = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jms);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bd9);
        this.b1 = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_o_res_0x7f0a8bbf);
        this.g1 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vab);
        this.p1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scn);
        this.H1 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sbj);
        this.L1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sew);
        this.P1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sey);
        this.T1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sez);
        this.x2 = (ColorRingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ff0);
        this.b2 = (LinearLayoutCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pn9);
        this.g2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i38);
        this.p2 = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b__res_0x7f0a0075);
        this.v2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._24u_res_0x7f0abce6);
        this.u2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nfp);
        if (iLIZ > 0) {
            this.V2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ori);
            this.o3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.om8);
            this.C3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
            this.G3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.orh);
        }
        hashSet.add(this.v);
        hashSet.add(this.g2);
        hashSet.add(this.P0);
        hashSet.add(this.V0);
        if (iLIZ > 0) {
            hashSet.add(this.V2);
        }
        if (SocialNoticeLargeFontOptExp.LIZ()) {
            ViewExKt.LJ(UnitUtils.dp2px(12.0d), this.B);
            ViewExKt.LIZJ(UnitUtils.dp2px(13.0d), this.l);
            View view2 = this.V2;
            if (view2 != null) {
                ViewExKt.LJ(0, view2);
            }
            ((Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.B, R.id.kgd)).setGuidelineBegin(UnitUtils.dp2px(12.0d));
        }
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            C19448610wD.LJ(this.L, 8, 8);
            if (SocialNoticeLargeFontOptExp.LIZ()) {
                C19448610wD.LIZJ(this.w, 15);
            } else {
                C19448610wD.LIZJ(this.w, 16);
            }
            C19448610wD.LIZJ(this.x, 14);
            C19448610wD.LIZJ(this.N, 10);
            C19448610wD.LIZJ(this.M, 11);
            C19448610wD.LIZJ(this.A, 14);
            C19448610wD.LIZJ(this.z, 14);
            noticeEmojiImageController.LJIIIIZZ = false;
            C19448610wD.LIZJ(this.P0, 12);
            C19448610wD.LIZJ(this.V0, 12);
            if (iLIZ > 0) {
                C19448610wD.LIZJ(this.o3, 12);
            }
            if (!SocialNoticeLargeFontOptExp.LIZ()) {
                C19448610wD.LJ(this.G, -1, 64);
            }
            this.S.LIZ();
        }
        ImageView imageView = this.n;
        if (IMProxy.get().getExperimentService().LLIIII() && imageView != null) {
            Drawable background = imageView.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setStroke((int) UIUtils.dip2Px(imageView.getContext(), 3.0f), IMProxy.get().getExperimentService().LLFZ());
            }
        }
        noticeEmojiImageController.LIZJ(this.v, this.u);
        if (iLIZ > 0) {
            this.C2 = new C2242951Cjq(fragmentActivity, this.b1, this.g1, view, this.l, this.N, this.M, this.V2, this.o3, this.C3, this.G3);
        } else {
            this.C2 = new C2242951Cjq(fragmentActivity, this.b1, this.g1, view, this.l, this.N, this.M);
        }
        C2242951Cjq.LIZIZ(this.f4663t);
        C2242951Cjq.LIZ(this.H1, this.L1, this.P1, this.T1);
        C1362860lSb.LIZJ(this.w);
        C1362860lSb.LIZJ(this.f4663t);
        AvatarImageWithVerify avatarImageWithVerify = this.f4662m;
        ViewGroup viewGroup = this.l;
        if (avatarImageWithVerify != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(avatarImageWithVerify, new ViewOnTouchListenerC1808206vt(viewGroup));
        }
        AvatarImageWithVerify avatarImageWithVerify2 = this.f4662m;
        Intrinsics.checkNotNullParameter(avatarImageWithVerify2, "avatarImageWithVerify");
        avatarImageWithVerify2.LJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4663t, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4662m, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.B, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b1, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g1, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.M, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.p, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b2, this);
        if (!TiktokSkinHelper.isNightMode()) {
            this.M.setBackgroundResource(R.drawable.__res_0x7f0841f0);
            this.N.setBackgroundResource(R.drawable.__res_0x7f0841f0);
        }
        F2(this.L);
    }

    public static void P2(final FragmentActivity fragmentActivity, final BaseNotice baseNotice, final String str) throws JSONException {
        C1496205mf.LIZ(str, "interactive");
        if (str == null) {
            return;
        }
        C2249061Cth.LIZLLL();
        C2249061Cth.LJFF.LJII(fragmentActivity, str, new Function1() { // from class: X.1Ciw
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str2 = str;
                Activity activity = fragmentActivity;
                SmartRoute smartRouteLIZ = C2243141Ck9.LIZ(str2, activity, baseNotice);
                C1271580j5N.LIZ(smartRouteLIZ, activity);
                return smartRouteLIZ;
            }
        });
    }

    @Override // X.ViewOnClickListenerC2242151CiY
    public final void h2(BaseNotice baseNotice, boolean z, INoticeMobParams iNoticeMobParams) {
        String enterFrom;
        String strRelease;
        AvatarImageWithVerify avatarImageWithVerify;
        if (baseNotice.getCommentNotice() == null && baseNotice.getAtMe() == null && baseNotice.getVoteNotice() == null && baseNotice.getDiggNotice() == null && baseNotice.getViewNotice() == null && baseNotice.getForwardNotice() == null && baseNotice.getVisitorNoticeStruct() == null && baseNotice.getRecommendNoticeStruct() == null) {
            return;
        }
        this.f4662m.setVisibility(8);
        this.p.setVisibility(8);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        NotificationColorRingUtil.LJ(this.l, this.y2);
        ViewGroup viewGroup = this.P2.LIZ;
        if (viewGroup != null) {
            ViewExtensionsKt.makeGone(viewGroup);
        }
        this.G.setVisibility(0);
        this.N.setVisibility(8);
        this.f4659O.setVisibility(8);
        this.H1.setVisibility(8);
        C19442610vF c19442610vF = this.R;
        if (c19442610vF != null) {
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LIZIZ(c19442610vF);
            C19442610vF c19442610vF2 = this.R;
            c19442610vF2.getClass();
            iUserService.LJJJLL(c19442610vF2.n);
            this.R.e = null;
            this.R = null;
        }
        this.S.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.S, null);
        this.f4663t.setClickable(true);
        C1362860lSb.LIZJ(this.f4663t);
        this.P0.setVisibility(8);
        this.V0.setVisibility(8);
        this.C2.LJIILIIL(this.p1);
        this.x.setVisibility(8);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.L0;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        this.g2.setVisibility(8);
        this.p2.setVisibility(8);
        this.v2.setVisibility(8);
        this.V = false;
        this.W = false;
        this.f4660X = false;
        this.P = null;
        this.H2 = iNoticeMobParams;
        String previousPage = "message";
        if (iNoticeMobParams == null) {
            enterFrom = "message";
        } else {
            enterFrom = iNoticeMobParams.getEnterFrom();
        }
        this.T = enterFrom;
        if (iNoticeMobParams != null) {
            previousPage = iNoticeMobParams.getPreviousPage();
        }
        this.U = previousPage;
        this.Q = baseNotice;
        C2242951Cjq c2242951Cjq = this.C2;
        c2242951Cjq.LJII = baseNotice;
        c2242951Cjq.LJIIIIZZ = null;
        super.h2(baseNotice, z, iNoticeMobParams);
        this.Z = false;
        if (z) {
            this.L.setVisibility(8);
            C194738110r.LIZIZ(this.B, true);
            this.Z = true;
        } else {
            this.L.setVisibility(0);
            C194738110r.LIZ(this.B);
        }
        this.E = baseNotice.getCommentNotice();
        this.D = baseNotice.getAtMe();
        this.C = baseNotice.getVoteNotice();
        this.F = baseNotice.getDiggNotice();
        this.H = baseNotice.getViewNotice();
        this.K = baseNotice.getForwardNotice();
        this.I = baseNotice.getVisitorNoticeStruct();
        if (this.y2 == null && this.v1 != null) {
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            if (c1853500yDx.LJIIIIZZ()) {
                InterfaceC1853100yDJ interfaceC1853100yDJLJIIL = c1853500yDx.LJIIL(this.v1, ColorRingScene.NOTIFICATION);
                this.y2 = interfaceC1853100yDJLJIIL;
                interfaceC1853100yDJLJIIL.LIZJ(this.x2, Boolean.FALSE);
                this.y2.LIZ(new InterfaceC1853200yDT() { // from class: X.1Cjb
                    @Override // X.InterfaceC1853200yDT
                    public final void LIZIZ(C1853130yDM c1853130yDM, int i) {
                    }

                    @Override // X.InterfaceC1853200yDT
                    public final void LIZ(boolean z2, C1853130yDM c1853130yDM, ColorRingChangeReason colorRingChangeReason) {
                        if (z2) {
                            C2242671CjO c2242671CjO = this.LIZ;
                            NotificationColorRingUtil.LIZLLL(c2242671CjO.l, c1853130yDM, Long.valueOf(c2242671CjO.Q.getCreateTime()));
                        } else {
                            NotificationColorRingUtil.LIZJ(this.LIZ.l);
                        }
                    }
                });
            }
        }
        List<InterfaceC2242861Cjh> list = C2242751CjW.LIZ;
        InterfaceC2242861Cjh interfaceC2242861CjhLIZ = C2242751CjW.LIZ(this.Q);
        if (interfaceC2242861CjhLIZ != null) {
            interfaceC2242861CjhLIZ.LIZ(baseNotice, this, z);
            if (this.w != null && (avatarImageWithVerify = this.f4662m) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) this.w.getText());
                sb.append(this.k.getString(R.string.__res_0x7f110b5a));
                avatarImageWithVerify.setContentDescription(StringBuilderCache.release(sb));
            }
            if (this.B != null && this.w != null) {
                C2242211Cie c2242211Cie = this.P;
                String strRelease2 = "";
                if (c2242211Cie == null || c2242211Cie.LIZJ() == null) {
                    strRelease = "";
                } else {
                    strRelease = this.P.LIZJ();
                }
                DmtTextView dmtTextView = this.N;
                if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((Object) this.N.getText());
                    sb2.append("，");
                    strRelease = StringBuilderCache.release(sb2);
                }
                MentionTextView mentionTextView = this.z;
                if (mentionTextView != null && mentionTextView.getVisibility() == 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((Object) this.z.getText());
                    sb3.append("，");
                    strRelease2 = StringBuilderCache.release(sb3);
                } else {
                    MentionTextView mentionTextView2 = this.A;
                    if (mentionTextView2 != null && mentionTextView2.getVisibility() == 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append((Object) this.A.getText());
                        sb4.append("，");
                        strRelease2 = StringBuilderCache.release(sb4);
                    }
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append((Object) this.w.getText());
                sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb5.append(strRelease);
                sb5.append(strRelease2);
                String strRelease3 = StringBuilderCache.release(sb5);
                ConstraintLayout constraintLayout = this.B;
                constraintLayout.setContentDescription(constraintLayout.getContext().getString(R.string.__res_0x7f11639b, strRelease3));
            }
        }
        C2242941Cjp c2242941Cjp = C2242931Cjo.LIZ;
        C2242931Cjo.LIZ(this.G);
        C2242931Cjo.LIZ(this.f4663t);
    }

    public final void S2(boolean z, User user, String str, FrameLayout frameLayout) {
        if (this.H3 > 0) {
            this.C2.LJIIZILJ(z, user, str, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o3, this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G3, this);
            return;
        }
        this.C2.LJIILLIIL(z, user, str, frameLayout);
    }

    public final void O2(Aweme aweme, String str, DanmakuInfo danmakuInfo, String str2) {
        RelatedVideoEnterParams relatedVideoEnterParams = new RelatedVideoEnterParams(aweme.getAid(), "long_video", this.T);
        relatedVideoEnterParams.LJIIJJI(aweme.getSecAuthorUid());
        relatedVideoEnterParams.LJIIL(this.T);
        if (!TextUtils.isEmpty(str)) {
            relatedVideoEnterParams.LJIILL(str);
        }
        relatedVideoEnterParams.LJIJ();
        relatedVideoEnterParams.LJIILJJIL(aweme.getAid());
        if (danmakuInfo != null) {
            relatedVideoEnterParams.LJIIJ(new DanmakuRelatedParams(aweme.getAid(), danmakuInfo.getDanmakuId(), danmakuInfo.getDanmakuOffset(), danmakuInfo.getDanmakuStatus(), true, null, 0L, 0));
            RelatedVideoPlaySharedInfo relatedVideoPlaySharedInfo = new RelatedVideoPlaySharedInfo();
            relatedVideoPlaySharedInfo.setAid(aweme.getAid());
            relatedVideoPlaySharedInfo.setPosition(Long.valueOf(danmakuInfo.getDanmakuOffset()));
            RelatedVideoEnterPlayerParams relatedVideoEnterPlayerParams = new RelatedVideoEnterPlayerParams();
            relatedVideoEnterPlayerParams.setPlayInfo(relatedVideoPlaySharedInfo);
            relatedVideoEnterParams.LJIILIIL(relatedVideoEnterPlayerParams);
        }
        LongVideoRelatedParams longVideoRelatedParams = new LongVideoRelatedParams();
        longVideoRelatedParams.LIZJ(str2);
        relatedVideoEnterParams.LJIILLIIL(longVideoRelatedParams);
        C1700180uEf.LIZ(this.itemView.getContext(), relatedVideoEnterParams);
    }

    public final void K2(int i, int i2, String str, String str2, String str3) throws JSONException {
        FragmentActivity fragmentActivity = this.k;
        BaseNotice baseNotice = this.Q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://aweme/detail/");
        sb.append(str);
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        c1b0h.LIZ(i, "profile_enterprise_type");
        c1b0h.LIZIZ("cid", str2);
        c1b0h.LIZIZ("refer", this.T);
        c1b0h.LIZIZ("video_from", "from_launch_forward");
        c1b0h.LIZ(i2, "comment_unvisible");
        c1b0h.LIZIZ("notice_label_tracking", str3);
        c1b0h.LIZIZ("origin_type_notice", "notice");
        c1b0h.LIZIZ("previous_page", "message");
        P2(fragmentActivity, baseNotice, c1b0h.LIZJ());
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0402  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String V2(java.lang.String r21, java.lang.String r22, com.ss.android.ugc.aweme.views.MentionTextView r23, com.ss.android.ugc.aweme.emoji.model.Emoji r24, java.util.List r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 1099
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242671CjO.V2(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.views.MentionTextView, com.ss.android.ugc.aweme.emoji.model.Emoji, java.util.List, boolean):java.lang.String");
    }
}
