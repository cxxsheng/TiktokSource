package X;

import Y.ACListenerS25S0300000_24;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteRoundImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingChangeReason;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingView;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.view.MultiLabelView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveGeneralActionType;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleStruct;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticePageStableOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NotificationDetailAdaptLargeFontExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.utils.NotificationColorRingUtil;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.NotificationTextFollowUserBtn;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveTransmitType;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242661CjN extends ViewOnClickListenerC2242151CiY {
    public TextView A;
    public ConstraintLayout B;
    public C2242301Cin C;
    public RemoteImageView C1;
    public InterfaceC1853100yDJ C2;
    public List<String> C3;
    public C2243081Ck3 D;
    public FrameLayout E;
    public View F;
    public DmtTextView G;
    public final Set<View> G2;
    public final C2242881Cjj G3;
    public MultiLabelView H;
    public DuxTextView H0;
    public RemoteImageView H1;
    public final C2242951Cjq H2;
    public BaseNotice I;

    /* renamed from: J, reason: collision with root package name */
    public C19442610vF f4652J;
    public NotificationTextFollowUserBtn K;
    public FrameLayout L;
    public View L0;
    public FrameLayout L1;
    public DmtTextView M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f4653O;
    public boolean P;
    public DuxTextView P0;
    public LinearLayout P1;
    public INoticeMobParams P2;
    public InterfaceC1861020yQ5 Q;
    public C2242381Civ R;
    public User S;
    public Fragment T;
    public RemoteRoundImageView T1;
    public final NoticeEmojiImageController T2;
    public ICommentInputManager U;
    public C1054290dQu V;
    public View V0;
    public DuxTextView V1;
    public C2242771CjY V2;
    public RemoteRoundImageView W;

    /* renamed from: X, reason: collision with root package name */
    public ImageView f4654X;

    /* renamed from: Y, reason: collision with root package name */
    public View f4655Y;
    public DuxTextView Z;
    public DuxTextView b1;
    public ImageView b2;
    public View g1;
    public View g2;
    public final FragmentActivity k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public AvatarImageWithVerify f4656m;
    public AvatarImageView n;
    public ViewGroup o;
    public final int o3;
    public AvatarImageView p;
    public DuxTextView p1;
    public DuxTextView p2;
    public AvatarImageView q;
    public View r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public RemoteImageView f4657t;
    public ViewGroup u;
    public DuxTextView u1;
    public ViewGroup u2;
    public RemoteImageView v;
    public DuxTextView v1;
    public final C194733110m v2;
    public TextView w;
    public TextView x;
    public FrameLayout x1;
    public DuxImageView x2;
    public RelationUserNameBlock y;
    public ConstraintLayout y1;
    public ColorRingView y2;
    public MentionTextView z;

    @Override // X.ViewOnClickListenerC2242151CiY
    public final boolean x2() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06e6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0989  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 2445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242661CjN.I2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, boolean):void");
    }

    public final String K2() {
        return C2241731Chs.LJ(this.I);
    }

    @Override // X.ViewOnClickListenerC2242151CiY
    public final INoticeMobParams p2() {
        INoticeMobParams iNoticeMobParamsInvoke;
        INoticeMobParams containGraph = NoticeMobParams.create().setContainGraph(this.T2.LIZ());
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

    @Override // X.ViewOnClickListenerC2242151CiY
    public final void A2(boolean z) {
        super.A2(true);
        if (!this.P) {
            this.F.setVisibility(8);
            C194738110r.LIZIZ(this.B, true);
            this.P = true;
        }
    }

    @Override // X.ViewOnClickListenerC2242151CiY, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            J2(this, view);
        } else {
            OperateMonitor.onClick(view, C2242661CjN.class.getName());
            J2(this, view);
        }
    }

    public final void N2(boolean z) {
        int i;
        if (z) {
            i = R.color.transparent;
        } else {
            i = R.color.__res_0x7f0600f2;
        }
        this.v.getHierarchy().getRoundingParams().setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.v.getContext(), i), UIUtils.dip2Px(this.v.getContext(), 0.5f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x0352, code lost:
    
        r9 = 1;
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0354, code lost:
    
        r12 = kotlin.math.MathKt__MathJVMKt.roundToInt(android.util.TypedValue.applyDimension(r9, 0, com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13, types: [com.ss.android.ugc.aweme.emoji.model.Emoji] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r22v0, types: [kotlin.jvm.functions.Function0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r25) {
        /*
            Method dump skipped, instructions count: 1790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242661CjN.G2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice):void");
    }

    public final void L2(C815420Vs1 c815420Vs1, DuxTextView duxTextView) {
        int i;
        int i2;
        int i3;
        String str;
        String string;
        Drawable drawable;
        if (duxTextView == null) {
            return;
        }
        Comment commentLIZJ = C2242311Cio.LIZJ(this.I);
        if (c815420Vs1 != null && commentLIZJ != null) {
            C1065250dia.LIZLLL(UnitUtils.dp2px(25.0d), duxTextView);
            if (c815420Vs1.LIZ() == InteractiveGeneralActionType.TYPE_COMMENT.getType()) {
                duxTextView.setVisibility(0);
                if (!TextUtils.isEmpty(c815420Vs1.LIZIZ())) {
                    string = c815420Vs1.LIZIZ();
                } else {
                    string = duxTextView.getContext().getString(R.string.__res_0x7f110b17);
                }
                duxTextView.setText(string);
                if (this.I.isBookCommentNotice()) {
                    duxTextView.setText(duxTextView.getContext().getString(R.string.__res_0x7f110b18));
                } else {
                    duxTextView.setText(duxTextView.getContext().getString(R.string.__res_0x7f110b17));
                }
                duxTextView.setContentDescription(duxTextView.getContext().getString(R.string.__res_0x7f11639b, duxTextView.getText()));
                if (this.o3 > 0 && NotificationDetailAdaptLargeFontExp.LIZ() && (drawable = AppCompatResources.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f080920)) != null) {
                    int iLJFF = C19448610wD.LJFF(C1621630sBy.LIZJ(16.0f));
                    drawable.setBounds(0, 0, iLJFF, iLJFF);
                    duxTextView.setCompoundDrawables(drawable, null, null, null);
                } else {
                    duxTextView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f080920, 0, 0, 0);
                }
                this.H2.LJIIIZ(this.I.loadMethod, "reply_comment", K2());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS61S0100000_24(this, 141));
                return;
            }
            if (c815420Vs1.LIZ() == InteractiveGeneralActionType.TYPE_DIGG.getType()) {
                duxTextView.setVisibility(0);
                if (commentLIZJ.isUserDigged()) {
                    i = R.string.__res_0x7f110b13;
                } else {
                    i = R.string.__res_0x7f110b12;
                }
                duxTextView.setText(i);
                duxTextView.setContentDescription(duxTextView.getContext().getString(R.string.__res_0x7f11639b, duxTextView.getText()));
                if (this.o3 > 0) {
                    i2 = R.drawable.__res_0x7f08091f;
                    i3 = R.drawable.__res_0x7f080922;
                } else {
                    i2 = R.drawable.__res_0x7f08091e;
                    i3 = R.drawable.__res_0x7f080921;
                }
                Context context = duxTextView.getContext();
                if (!commentLIZJ.isUserDigged()) {
                    i2 = i3;
                }
                Drawable drawable2 = AppCompatResources.getDrawable(context, i2);
                if (NotificationDetailAdaptLargeFontExp.LIZ() && drawable2 != null) {
                    int iLJFF2 = C19448610wD.LJFF(C1621630sBy.LIZJ(16.0f));
                    drawable2.setBounds(0, 0, iLJFF2, iLJFF2);
                    duxTextView.setCompoundDrawables(drawable2, null, null, null);
                } else {
                    duxTextView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
                }
                C2242951Cjq c2242951Cjq = this.H2;
                String str2 = this.I.loadMethod;
                if (commentLIZJ.isUserDigged()) {
                    str = "liked";
                } else {
                    str = "like";
                }
                c2242951Cjq.LJIIIZ(str2, str, K2());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS25S0300000_24(commentLIZJ, duxTextView, this, 35));
                return;
            }
            duxTextView.setVisibility(8);
            return;
        }
        duxTextView.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void J2(X.C2242661CjN r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242661CjN.J2(X.1CjN, android.view.View):void");
    }

    public C2242661CjN(View view, FragmentActivity fragmentActivity) {
        Context context;
        super(view);
        this.N = "message";
        HashSet hashSet = new HashSet();
        this.G2 = hashSet;
        NoticeEmojiImageController noticeEmojiImageController = new NoticeEmojiImageController();
        this.T2 = noticeEmojiImageController;
        int iLIZ = NoticePageStableOptExperiment.LIZ();
        this.o3 = iLIZ;
        this.C3 = null;
        this.G3 = new C2242881Cjj(this);
        this.k = fragmentActivity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2b6_res_0x7f0ab85f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, false);
        }
        this.f4657t = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scp);
        this.u = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sco);
        this.n = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sd3);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ste);
        this.p = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bjn);
        this.q = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jms);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bd9);
        this.l = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdt);
        this.f4656m = (AvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.s = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_9_res_0x7f0a78cf);
        this.v = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sev);
        this.E = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sd6);
        this.y1 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sex);
        this.C1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sew);
        this.H1 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sey);
        this.L1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sez);
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.seb);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dfx);
        this.G = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2jt_res_0x7f0ab995);
        this.H = (MultiLabelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scz);
        this.K = (NotificationTextFollowUserBtn) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sen);
        this.z = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdz);
        this.A = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sd1);
        this.B = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sef);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ses);
        this.L = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdv);
        this.M = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1jl_res_0x7f0ab341);
        this.f4655Y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdq);
        this.Z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdo);
        this.H0 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdp);
        this.g1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sdr);
        this.p1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tr);
        this.u1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ts);
        this.v1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tt);
        this.P1 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action_bar_container);
        this.T1 = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mir);
        this.V1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1lw_res_0x7f0ab39d);
        this.b2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mis);
        this.g2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.st);
        this.p2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.su);
        this.x1 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scn);
        this.y2 = (ColorRingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ff0);
        this.W = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_o_res_0x7f0a8bbf);
        this.f4654X = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vab);
        this.u2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i5v);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gmd);
        this.x2 = duxImageView;
        if (duxImageView != null && (context = duxImageView.getContext()) != null) {
            Drawable background = duxImageView.getBackground();
            if (background != null) {
                DrawableCompat.setTint(background, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
            }
            if (NotificationDetailAdaptLargeFontExp.LIZ()) {
                C19448610wD.LJ(duxImageView, 12, 12);
            }
        }
        if (iLIZ > 0) {
            this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ori);
            this.P0 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.om8);
            this.V0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
            this.b1 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.orh);
        }
        hashSet.add(this.u);
        hashSet.add(this.f4655Y);
        hashSet.add(this.g1);
        hashSet.add(this.P1);
        if (iLIZ > 0) {
            hashSet.add(this.L0);
        }
        if (SocialNoticeLargeFontOptExp.LIZ()) {
            ViewExKt.LJ(UnitUtils.dp2px(12.0d), this.B);
            ViewExKt.LIZJ(UnitUtils.dp2px(13.0d), this.l);
            ViewExKt.LJ(0, this.f4655Y);
            View view2 = this.L0;
            if (view2 != null) {
                ViewExKt.LJ(0, view2);
            }
            ViewExKt.LJ(0, this.g1);
            ((Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.B, R.id.kgd)).setGuidelineBegin(UnitUtils.dp2px(12.0d));
        }
        if (NotificationDetailAdaptLargeFontExp.LIZ()) {
            C19448610wD.LJ(this.F, 8, 8);
            if (SocialNoticeLargeFontOptExp.LIZ()) {
                C19448610wD.LIZJ(this.w, 15);
            } else {
                C19448610wD.LIZJ(this.w, 16);
            }
            C19448610wD.LIZJ(this.x, 14);
            C19448610wD.LIZJ(this.G, 10);
            C19448610wD.LIZJ(this.z, 14);
            C19448610wD.LIZJ(this.A, 14);
            noticeEmojiImageController.LJIIIIZZ = false;
            C19448610wD.LIZJ(this.Z, 12);
            C19448610wD.LIZJ(this.H0, 12);
            if (iLIZ > 0) {
                C19448610wD.LIZJ(this.P0, 12);
            }
            C19448610wD.LJ(this.p1, -1, 24);
            C19448610wD.LJ(this.u1, -1, 24);
            C19448610wD.LJ(this.v1, -1, 24);
            C19448610wD.LIZJ(this.p1, 12);
            C19448610wD.LIZJ(this.u1, 12);
            C19448610wD.LIZJ(this.v1, 12);
            C19448610wD.LJ(this.T1, 16, 16);
            C19448610wD.LJ(this.b2, 10, 10);
            C19448610wD.LJ(this.g2, 1, 12);
            C19448610wD.LIZJ(this.V1, 12);
            C19448610wD.LIZJ(this.p2, 12);
            if (!SocialNoticeLargeFontOptExp.LIZ()) {
                C19448610wD.LJ(this.E, -1, 64);
            }
            C19448610wD.LJ(this.M, 64, 28);
            C19448610wD.LIZJ(this.M, 13);
            this.K.LIZ();
        }
        noticeEmojiImageController.LIZJ(this.u, this.f4657t);
        if (iLIZ > 0) {
            this.H2 = new C2242951Cjq(fragmentActivity, this.W, this.f4654X, view, this.l, this.G, null, this.L0, this.P0, this.V0, this.b1);
        } else {
            this.H2 = new C2242951Cjq(fragmentActivity, this.W, this.f4654X, view, this.l, this.G, null);
        }
        C2242951Cjq.LIZIZ(this.v);
        C2242951Cjq.LIZ(this.y1, this.C1, this.H1, this.L1);
        Map<InteractiveTransmitType, C2242381Civ> map = C2242401Cix.LIZ;
        this.R = C2242401Cix.LIZ(InteractiveTransmitType.GENERAL);
        C1362860lSb.LIZJ(this.w);
        C1362860lSb.LIZJ(this.v);
        AvatarImageWithVerify avatarImageWithVerify = this.f4656m;
        ViewGroup viewGroup = this.l;
        if (avatarImageWithVerify != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(avatarImageWithVerify, new ViewOnTouchListenerC1808206vt(viewGroup));
        }
        AvatarImageWithVerify avatarImageWithVerify2 = this.f4656m;
        Intrinsics.checkNotNullParameter(avatarImageWithVerify2, "avatarImageWithVerify");
        avatarImageWithVerify2.LJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.v, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4656m, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.B, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.M, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.W, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4654X, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P1, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.A, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, this);
        F2(this.F);
        if (!TiktokSkinHelper.isNightMode()) {
            this.G.setBackgroundResource(R.drawable.__res_0x7f0841f0);
        }
        ImageView imageView = this.s;
        if (IMProxy.get().getExperimentService().LLIIII() && imageView != null) {
            Drawable background2 = imageView.getBackground();
            if (background2 instanceof GradientDrawable) {
                ((GradientDrawable) background2).setStroke((int) UIUtils.dip2Px(imageView.getContext(), 3.0f), IMProxy.get().getExperimentService().LLFZ());
            }
        }
        this.v2 = new C194733110m(new C1324520kSl(this));
    }

    public final void M2(C2242301Cin c2242301Cin, boolean z, User user) {
        if (this.o3 > 0) {
            this.H2.LJIIZILJ(z, user, K2(), c2242301Cin, true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P0, this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b1, this);
        } else {
            if (c2242301Cin.LJJI() != 1) {
                return;
            }
            this.H2.LJIILLIIL(z, user, K2(), this.x1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r9, X.C2242301Cin r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242661CjN.H2(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.1Cin, boolean):void");
    }

    @Override // X.ViewOnClickListenerC2242151CiY
    public final void h2(BaseNotice baseNotice, boolean z, INoticeMobParams iNoticeMobParams) {
        String enterFrom;
        String baseStr;
        Triple triple;
        String strLIZ;
        String strRelease;
        String strRelease2;
        AvatarImageWithVerify avatarImageWithVerify;
        if (baseNotice.getCommentNotice() == null && baseNotice.getAtMe() == null && baseNotice.getVoteNotice() == null && baseNotice.getDiggNotice() == null && baseNotice.getViewNotice() == null && baseNotice.getForwardNotice() == null && baseNotice.getVisitorNoticeStruct() == null && baseNotice.getRecommendNoticeStruct() == null && baseNotice.getInteractiveGeneralNoticeStruct() == null) {
            return;
        }
        this.f4656m.setVisibility(8);
        this.o.setVisibility(8);
        this.s.setVisibility(8);
        this.n.setVisibility(8);
        NotificationColorRingUtil.LJ(this.l, this.C2);
        ViewGroup viewGroup = this.T2.LIZ;
        if (viewGroup != null) {
            ViewExtensionsKt.makeGone(viewGroup);
        }
        this.E.setVisibility(8);
        this.G.setVisibility(8);
        C19442610vF c19442610vF = this.f4652J;
        String baseStr2 = null;
        if (c19442610vF != null) {
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LIZIZ(c19442610vF);
            C19442610vF c19442610vF2 = this.f4652J;
            c19442610vF2.getClass();
            iUserService.LJJJLL(c19442610vF2.n);
            this.f4652J.e = null;
            this.f4652J = null;
        }
        this.K.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.K, null);
        this.v.setClickable(true);
        C1362860lSb.LIZJ(this.v);
        this.f4655Y.setVisibility(8);
        this.g1.setVisibility(8);
        this.Z.setVisibility(8);
        this.H0.setVisibility(8);
        this.H2.LJIILIIL(this.x1);
        this.x.setVisibility(8);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.Q;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        this.y1.setVisibility(8);
        this.v.setVisibility(8);
        this.L.setVisibility(8);
        this.H.setVisibility(8);
        this.P1.setVisibility(8);
        NotificationColorRingUtil.LJ(this.l, this.C2);
        DuxImageView duxImageView = this.x2;
        if (duxImageView != null) {
            ViewExtensionsKt.makeGone(duxImageView);
        }
        C194733110m c194733110m = this.v2;
        c194733110m.getClass();
        if (C233600oV.LIZ()) {
            c194733110m.LJ();
        }
        if (this.C2 == null && this.T != null) {
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            if (c1853500yDx.LJIIIIZZ()) {
                InterfaceC1853100yDJ interfaceC1853100yDJLJIIL = c1853500yDx.LJIIL(this.T, ColorRingScene.NOTIFICATION);
                this.C2 = interfaceC1853100yDJLJIIL;
                interfaceC1853100yDJLJIIL.LIZJ(this.y2, Boolean.FALSE);
                this.C2.LIZ(new InterfaceC1853200yDT() { // from class: X.1Cjc
                    @Override // X.InterfaceC1853200yDT
                    public final void LIZIZ(C1853130yDM c1853130yDM, int i) {
                    }

                    @Override // X.InterfaceC1853200yDT
                    public final void LIZ(boolean z2, C1853130yDM c1853130yDM, ColorRingChangeReason colorRingChangeReason) {
                        if (z2) {
                            C2242661CjN c2242661CjN = this.LIZ;
                            NotificationColorRingUtil.LIZLLL(c2242661CjN.l, c1853130yDM, Long.valueOf(c2242661CjN.I.getCreateTime()));
                        } else {
                            NotificationColorRingUtil.LIZJ(this.LIZ.l);
                        }
                    }
                });
            }
        }
        this.P2 = iNoticeMobParams;
        String previousPage = "message";
        if (iNoticeMobParams == null) {
            enterFrom = "message";
        } else {
            enterFrom = iNoticeMobParams.getEnterFrom();
        }
        this.N = enterFrom;
        if (iNoticeMobParams != null) {
            previousPage = iNoticeMobParams.getPreviousPage();
        }
        this.f4653O = previousPage;
        this.I = baseNotice;
        super.h2(baseNotice, z, iNoticeMobParams);
        InterfaceC2243071Ck2 interfaceC2243071Ck2LIZ = C2243041Cjz.LIZ(5, baseNotice);
        C2242951Cjq c2242951Cjq = this.H2;
        c2242951Cjq.LJIIJJI = interfaceC2243071Ck2LIZ;
        c2242951Cjq.LJII = this.I;
        c2242951Cjq.LJIIIIZZ = null;
        this.P = false;
        if (z) {
            this.F.setVisibility(8);
            C194738110r.LIZIZ(this.B, true);
            this.P = true;
        } else {
            this.F.setVisibility(0);
            C194738110r.LIZ(this.B);
        }
        C2242301Cin interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct();
        this.C = interactiveGeneralNoticeStruct;
        int type = this.I.getType();
        Intrinsics.checkNotNullParameter(interactiveGeneralNoticeStruct, "<this>");
        StringBuilder sb = new StringBuilder();
        if (type != 460) {
            if (type != 527) {
                InteractiveTitleStruct interactiveTitleStructLJJIJIIJI = interactiveGeneralNoticeStruct.LJJIJIIJI();
                if (interactiveTitleStructLJJIJIIJI != null && !TextUtils.isEmpty(interactiveTitleStructLJJIJIIJI.getBaseStr())) {
                    if (interactiveTitleStructLJJIJIIJI.getInteractiveTitleParamsList() == null) {
                        sb.append(String.valueOf(interactiveTitleStructLJJIJIIJI.getBaseStr()));
                        triple = new Triple("", "", sb.toString());
                    } else {
                        Triple tripleLIZ = C21323918Qg.LIZ(interactiveTitleStructLJJIJIIJI.getBaseStr(), interactiveTitleStructLJJIJIIJI.getInteractiveTitleParamsList(), true, 0, 8);
                        sb.append((String) tripleLIZ.getThird());
                        triple = new Triple(tripleLIZ.getFirst(), tripleLIZ.getSecond(), sb.toString());
                    }
                } else {
                    triple = new Triple("", "", sb.toString());
                }
            } else {
                User user = interactiveGeneralNoticeStruct.getUser();
                if (user != null) {
                    baseStr2 = user.getNickname();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(' ');
                sb2.append(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b25));
                String strRelease3 = StringBuilderCache.release(sb2);
                sb.append(baseStr2);
                sb.append(strRelease3);
                if (baseStr2 == null) {
                    baseStr2 = "";
                }
                if (strRelease3 == null) {
                    strRelease3 = "";
                }
                triple = new Triple(baseStr2, strRelease3, sb.toString());
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            InteractiveTitleStruct interactiveTitleStructLJJIJIIJI2 = interactiveGeneralNoticeStruct.LJJIJIIJI();
            if (interactiveTitleStructLJJIJIIJI2 != null) {
                baseStr = interactiveTitleStructLJJIJIIJI2.getBaseStr();
            } else {
                baseStr = null;
            }
            sb3.append(baseStr);
            sb3.append(interactiveGeneralNoticeStruct.LJIIJ());
            sb.append(StringBuilderCache.release(sb3));
            InteractiveTitleStruct interactiveTitleStructLJJIJIIJI3 = interactiveGeneralNoticeStruct.LJJIJIIJI();
            if (interactiveTitleStructLJJIJIIJI3 != null) {
                baseStr2 = interactiveTitleStructLJJIJIIJI3.getBaseStr();
            }
            triple = new Triple(String.valueOf(baseStr2), String.valueOf(interactiveGeneralNoticeStruct.LJIIJ()), sb.toString());
        }
        Aweme aweme = interactiveGeneralNoticeStruct.getAweme();
        User user2 = interactiveGeneralNoticeStruct.getUser();
        String str = (String) triple.getThird();
        C2241311ChC c2241311ChCLJJ = interactiveGeneralNoticeStruct.LJJ();
        if (c2241311ChCLJJ == null || (strLIZ = c2241311ChCLJJ.LIZ()) == null) {
            strLIZ = "";
        }
        this.D = new C2243081Ck3(aweme, user2, str, strLIZ);
        if (this.C != null) {
            I2(baseNotice, z);
        }
        if (this.w != null && (avatarImageWithVerify = this.f4656m) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((Object) this.w.getText());
            sb4.append(this.k.getString(R.string.__res_0x7f110b5a));
            avatarImageWithVerify.setContentDescription(StringBuilderCache.release(sb4));
        }
        if (this.B != null && this.w != null) {
            DmtTextView dmtTextView = this.G;
            if (dmtTextView == null || dmtTextView.getVisibility() != 0) {
                strRelease = "";
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append((Object) this.G.getText());
                sb5.append("，");
                strRelease = StringBuilderCache.release(sb5);
            }
            MentionTextView mentionTextView = this.z;
            if (mentionTextView == null || mentionTextView.getVisibility() != 0) {
                strRelease2 = "";
            } else {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append((Object) this.z.getText());
                sb6.append("，");
                strRelease2 = StringBuilderCache.release(sb6);
            }
            ConstraintLayout constraintLayout = this.B;
            Context context = constraintLayout.getContext();
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append((Object) this.w.getText());
            sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb7.append(strRelease);
            sb7.append(strRelease2);
            sb7.append("");
            sb7.append("");
            constraintLayout.setContentDescription(context.getString(R.string.__res_0x7f11639b, StringBuilderCache.release(sb7)));
        }
        C2242941Cjp c2242941Cjp = C2242931Cjo.LIZ;
        C2242931Cjo.LIZ(this.E);
        C2242931Cjo.LIZ(this.v);
    }
}
