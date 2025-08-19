package X;

import Y.AObjectS32S0000000_24;
import Y.AObjectS503S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.auto_tracker.config.TrackShowMode;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.ab.AdCommentTagClickConfig;
import com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl;
import com.ss.android.ugc.aweme.ad.comment.view.AdCommentView_ViewBinding;
import com.ss.android.ugc.aweme.ad.settings.AdjustAdCommentViewOldStyle;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentFlowPassSettings;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.commercialize.model.LinkData;
import com.ss.android.ugc.aweme.commercialize.model.LinkDiggData;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueOpenService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchSoftAdNewEnableSettings;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseBtmChainConfigSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.StarAtlasLink;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RtlHelperKt;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0dox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1069200dox extends LinearLayout implements InterfaceC1038220d0z {
    public static final /* synthetic */ int K = 0;
    public WeakReference<InterfaceC1069260dp3> A;
    public int B;
    public final C21615119bm C;
    public final InterfaceC1069290dp6 D;
    public InterfaceC1038330d1A E;
    public C1038360d1D F;
    public final C1069380dpF G;
    public final AObjectS503S0100000_24 H;
    public final C1069250dp2 I;

    /* renamed from: J, reason: collision with root package name */
    public final C1069270dp4 f2891J;
    public CircleImageView a;
    public FrameLayout b;
    public DmtTextView c;
    public MentionTextView d;
    public View e;
    public View f;
    public MentionTextView g;
    public ImageView h;
    public View i;
    public TextView j;
    public TextView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f2892m;
    public TextView n;
    public RelativeLayout o;
    public View p;
    public ViewGroup q;
    public LinearLayout r;
    public ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public int f2893t;
    public final Context u;
    public String v;
    public C0YVN w;
    public CommentStruct x;
    public Aweme y;
    public final Keva z;

    public int LJFF() {
        return R.layout.__res_0x7f0d1d92;
    }

    @Override // X.InterfaceC1038220d0z
    public final void LLJI() {
    }

    private TextView getTimeView() {
        return this.j;
    }

    public CommentStruct getData() {
        return this.x;
    }

    public String getEventType() {
        return this.v;
    }

    public final boolean LJIILJJIL() {
        return C1044620dBJ.LJJIIZI(this.x);
    }

    public static boolean LJIIIIZZ() {
        if (C1066270dkE.LIZ != null) {
            return AdCommentDependImpl.LJIILL();
        }
        return false;
    }

    public void LIZJ() throws JSONException {
        LJIIJJI("attach");
        LJIIL();
    }

    private Drawable getCommentLikeAfterOldStyleDrawable() {
        if (AdjustAdCommentViewOldStyle.LIZ()) {
            return C0X2Q.LIZ(R.color.__res_0x7f060156, this.u);
        }
        return ContextCompat.getDrawable(this.l.getContext(), R.drawable.__res_0x7f0826f2);
    }

    public final boolean LJIILIIL() {
        C0YVN c0yvn;
        this.D.LIZIZ();
        if (!C1069410dpI.LIZ(getEventType()) || (c0yvn = this.w) == null || c0yvn.LJ != 1) {
            return true;
        }
        return false;
    }

    public final void LJIIZILJ() throws JSONException {
        LJIIJJI("reopen");
        LJIIL();
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("ad_comment_view_reopen", getTrackLogMap());
        }
    }

    public String getBurySpKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("COMMENT_BURY");
        sb.append(this.x.getAwemeId());
        return StringBuilderCache.release(sb);
    }

    public CommentColorMode getCommentColorMode() {
        if (LJIIIZ()) {
            return CommentColorMode.MODE_LIGHT_OR_DARK;
        }
        if (LJIIIIZZ()) {
            return CommentColorMode.MODE_DARK;
        }
        return CommentColorMode.MODE_LIGHT;
    }

    public Drawable getCommentLikeBeforeDrawable() {
        this.D.LIZIZ();
        return this.D.LIZ(this.l.getContext(), false);
    }

    public String getDiggSpKey() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("COMMENT_DIGG");
        sb.append(this.x.getAwemeId());
        return StringBuilderCache.release(sb);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws JSONException {
        super.onAttachedToWindow();
        LIZJ();
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("ad_comment_view_attach", getTrackLogMap());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("ad_comment_view_detach", getTrackLogMap());
        }
    }

    private JSONObject getExtJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            C1078460e3t.LIZ(jSONObject2, this.y);
            C1078460e3t.LIZIZ(jSONObject2, this.y);
            jSONObject2.put("tab_name", this.w.LJI);
            jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.v.adc4", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    private Map<String, String> getTrackLogMap() {
        HashMap map = new HashMap();
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.y);
        if (awemeRawAdLIZIZ != null) {
            map.put("is_ads", ProfileManager.VERSION);
            map.put("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            map.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
        } else {
            map.put("is_ads", "0");
        }
        Aweme aweme = this.y;
        if (aweme != null) {
            map.put("aid", aweme.getAid());
        }
        return map;
    }

    public boolean LJIIIZ() {
        if (C1066270dkE.LIZ != null) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getCurrentActivity() instanceof FragmentActivity) {
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                Activity currentActivity = appMonitor.getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                return commentServiceLLLL.LJJII((FragmentActivity) currentActivity);
            }
            return false;
        }
        return false;
    }

    public final boolean LJIIJ() {
        if (!LJIILIIL() && this.u != null) {
            CommentService.LIZ.getClass();
            return CommentServiceImpl.LLLL().LJLLILLLL(this.u, getEventType(), this.y.getAid());
        }
        return false;
    }

    public final void LJIIL() throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.y != null && this.x != null && C1066270dkE.LIZ != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1128.b3565.c03161", Boolean.FALSE);
            btmItemBuilder.withView(this);
            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            ((CommercializeGlueOpenService) AdCommentDependImpl.LJIILIIL()).LIZIZ(this.y, this.x.getUser(), this.v, "show_comment_link", strCreateBtmId, false);
            Aweme aweme = this.y;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getStock_type() > 0) {
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("feed_ad", awemeRawAdLIZIZ, "show_comment_link", null);
                c19818112ZcLJ.LIZLLL("star_link", "refer");
                c19818112ZcLJ.LIZJ(Integer.valueOf(awemeRawAdLIZIZ.getStock_type()), "stock_type");
                c19818112ZcLJ.LIZLLL(aweme.getRequestId(), "req_id");
                c19818112ZcLJ.LJIIIZ();
            }
        }
    }

    public final void LJIL() {
        String aid;
        boolean z;
        boolean z2 = true;
        if (LJIILIIL()) {
            Aweme aweme = this.y;
            if (aweme == null) {
                aid = "";
            } else {
                aid = aweme.getAid();
            }
            InterfaceC1038330d1A interfaceC1038330d1A = this.E;
            CommentItemViewState commentItemViewState = new CommentItemViewState(this.x);
            C0YVN c0yvn = this.w;
            if (c0yvn != null && c0yvn.LJII) {
                z = true;
            } else {
                z = false;
            }
            boolean zLJIILJJIL = LJIILJJIL();
            interfaceC1038330d1A.LJII(new C1038280d15(commentItemViewState, new VideoCommentPageParam(aid, this.v, 0, CommentListScene.CHANNEL), C1050820dLJ.LIZ(this.y), z, true, zLJIILJJIL));
            LIZIZ(false);
            return;
        }
        C0YVN c0yvn2 = this.w;
        if (c0yvn2 == null || !c0yvn2.LJII) {
            z2 = false;
        }
        LIZIZ(z2);
        LJIJJ();
    }

    public void LIZLLL() {
        boolean z;
        List listLLLIIIL;
        C0YVN c0yvn;
        String commentInfo = this.x.getCommentInfo();
        if (this.y != null && !TextUtils.isEmpty(commentInfo) && C1066270dkE.LIZ != null) {
            this.d.setMovementMethod(LinkMovementMethod.getInstance());
            boolean zIsAd = this.y.isAd();
            if (AwemeRawAdExtensions.getAdCommentStruct(this.y) != null) {
                z = true;
            } else {
                z = false;
            }
            if (zIsAd & z) {
                if (C193I.LJIIJJI(getEventType()) && !TextUtils.isEmpty(this.x.getTagText())) {
                    if (((Boolean) AdCommentTagClickConfig.LIZ.getValue()).booleanValue()) {
                        CommentStruct commentStruct = this.x;
                        AObjectS503S0100000_24 onLinkTagClick = this.H;
                        Intrinsics.checkNotNullParameter(commentStruct, "commentStruct");
                        Intrinsics.checkNotNullParameter(onLinkTagClick, "onLinkTagClick");
                        CommentService.LIZ.getClass();
                        listLLLIIIL = CommentServiceImpl.LLLL().LLJJ(commentStruct, onLinkTagClick);
                    } else {
                        CommentStruct commentStruct2 = this.x;
                        AObjectS32S0000000_24 aObjectS32S0000000_24 = new AObjectS32S0000000_24(0);
                        Intrinsics.checkNotNullParameter(commentStruct2, "commentStruct");
                        CommentService.LIZ.getClass();
                        listLLLIIIL = CommentServiceImpl.LLLL().LLJJ(commentStruct2, aObjectS32S0000000_24);
                    }
                } else {
                    CommentStruct comment = this.x;
                    Intrinsics.checkNotNullParameter(comment, "comment");
                    CommentService.LIZ.getClass();
                    listLLLIIIL = CommentServiceImpl.LLLL().LLIIL(comment);
                }
                C10788043r.LIZ(this.r);
            } else {
                Context context = getContext();
                Aweme aweme = this.y;
                CommentStruct commentStruct3 = this.x;
                MentionTextView mentionTextView = this.d;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(commentStruct3, "commentStruct");
                CommentService.LIZ.getClass();
                listLLLIIIL = CommentServiceImpl.LLLL().LLLIIIL(context, mentionTextView, commentStruct3, aweme);
            }
            setContentViewText(listLLLIIIL);
            if (C1069410dpI.LIZ(getEventType()) && (c0yvn = this.w) != null && c0yvn.LJ == 1) {
                return;
            }
            CommentService.LIZ.getClass();
            getTimeView().setText(CommentServiceImpl.LLLL().LLJJJ(this.x));
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [X.0d1D] */
    public final void LJII() {
        boolean z;
        String aid;
        CommentColorMode commentColorMode;
        if (this.E == null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LL().getClass();
            this.E = new C1038270d14();
        }
        String aid2 = "";
        if (this.F == null) {
            Aweme aweme = this.y;
            if (aweme == null) {
                aid = "";
            } else {
                aid = aweme.getAid();
            }
            ?? r7 = new InterfaceC1039280d2h(C1050820dLJ.LIZ(this.y), new VideoCommentPageParam(aid, this.v, 0, CommentListScene.CHANNEL), this.d.getContext()) { // from class: X.0d1D
                public final CommentRoot<?> LIZ;
                public final VideoCommentPageParam LIZIZ;
                public final Context LIZJ;

                @Override // X.InterfaceC1039280d2h
                public final boolean LIZIZ(Comment comment) {
                    return false;
                }

                @Override // X.InterfaceC1039280d2h
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC1039280d2h
                public final boolean LIZLLL() {
                    return false;
                }

                @Override // X.InterfaceC1039280d2h
                public final boolean LJ() {
                    return false;
                }

                @Override // X.InterfaceC1039280d2h
                public final InterfaceC1038370d1E LJFF() {
                    return null;
                }

                @Override // X.InterfaceC1039280d2h
                public final boolean LJI() {
                    return false;
                }

                @Override // X.InterfaceC1039280d2h
                public final Fragment getFragment() {
                    return null;
                }

                @Override // X.InterfaceC1039280d2h
                public final VideoCommentPageParam LIZ() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC1039280d2h
                public final CommentRoot<?> LJIIJJI() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC1039280d2h
                public final Context getContext() {
                    return this.LIZJ;
                }

                {
                    this.LIZ = commentRoot;
                    this.LIZIZ = videoCommentPageParam;
                    this.LIZJ = context;
                }
            };
            this.F = r7;
            InterfaceC1038330d1A interfaceC1038330d1A = this.E;
            if (C1066270dkE.LIZ != null && AdCommentDependImpl.LJIILL()) {
                commentColorMode = CommentColorMode.MODE_DARK;
            } else {
                commentColorMode = CommentColorMode.MODE_LIGHT;
            }
            interfaceC1038330d1A.LJ(new C1038300d17(r7, commentColorMode, this.I, this.f2891J));
            this.E.LJFF(this, this.q);
        }
        if (LJIILIIL()) {
            Aweme aweme2 = this.y;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            InterfaceC1038330d1A interfaceC1038330d1A2 = this.E;
            CommentItemViewState commentItemViewState = new CommentItemViewState(this.x);
            C0YVN c0yvn = this.w;
            if (c0yvn != null && c0yvn.LJII) {
                z = true;
            } else {
                z = false;
            }
            boolean zLJIILJJIL = LJIILJJIL();
            interfaceC1038330d1A2.LJII(new C1038280d15(commentItemViewState, new VideoCommentPageParam(aid2, this.v, 0, CommentListScene.CHANNEL), C1050820dLJ.LIZ(this.y), z, true, zLJIILJJIL));
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = UnitUtils.dp2px(0.0d);
            this.d.requestLayout();
        }
        ViewGroup viewGroup = this.q;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    public final void LJIJJ() {
        if (!LJIILIIL() && this.l != null && this.f2892m != null) {
            if (this.x.getUserDigged() == 1) {
                this.l.setSelected(true);
                this.D.LIZIZ();
                ImageView imageView = this.l;
                imageView.setImageDrawable(this.D.LIZ(imageView.getContext(), true));
                ImageView imageView2 = this.l;
                imageView2.setContentDescription(imageView2.getResources().getString(R.string.__res_0x7f111635));
                return;
            }
            this.l.setSelected(false);
            this.l.setImageDrawable(getCommentLikeBeforeDrawable());
            ImageView imageView3 = this.l;
            imageView3.setContentDescription(imageView3.getResources().getString(R.string.__res_0x7f111636));
            if (!LJIILJJIL()) {
                return;
            }
            if (this.x.getDiggCount() == 0) {
                this.f2892m.setVisibility(8);
                return;
            }
            this.f2892m.setVisibility(0);
            this.f2892m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.u, R.color.__res_0x7f060198));
            this.f2892m.setText(CommentDisplayHelper.getDisplayCount(Long.valueOf(this.x.getDiggCount())));
        }
    }

    public final void LJIJJLI() {
        if (!LJIILIIL() && this.l != null && this.f2892m != null) {
            if (this.x.getUserDigged() == 0) {
                this.l.setSelected(true);
                if (AdjustAdCommentViewOldStyle.LIZ() && this.l != null) {
                    ThreadUtils.runOnUiThread(new RunnableC1069230dp0(this));
                }
                this.l.setImageDrawable(getCommentLikeAfterOldStyleDrawable());
                if (LJIILJJIL()) {
                    this.f2892m.setVisibility(0);
                    this.f2892m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.u, R.color.__res_0x7f060156));
                    this.f2892m.setText(CommentDisplayHelper.getDisplayCount(Long.valueOf(this.x.getDiggCount() + 1)));
                } else {
                    this.f2892m.setVisibility(8);
                }
                ImageView imageView = this.l;
                imageView.setContentDescription(imageView.getResources().getString(R.string.__res_0x7f111635));
                return;
            }
            this.l.setSelected(false);
            this.D.LIZIZ();
            this.l.setImageDrawable(getCommentLikeBeforeDrawable());
            ImageView imageView2 = this.l;
            imageView2.setContentDescription(imageView2.getResources().getString(R.string.__res_0x7f111636));
            if (!LJIILJJIL()) {
                return;
            }
            int diggCount = this.x.getDiggCount() - 1;
            if (diggCount <= 0) {
                this.f2892m.setVisibility(8);
                return;
            }
            this.f2892m.setVisibility(0);
            this.f2892m.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.u, R.color.__res_0x7f060198));
            this.f2892m.setText(CommentDisplayHelper.getDisplayCount(Long.valueOf(diggCount)));
        }
    }

    public final void LJIJI() throws JSONException {
        Aweme aweme;
        BtmItem btmItem;
        AwemeStarAtlas starAtlasInfo;
        List<String> list;
        WeakReference<InterfaceC1069260dp3> weakReference = this.A;
        if (weakReference != null) {
            weakReference.get().onItemClick();
        }
        if (this.x != null && (aweme = this.y) != null && AwemeRawAdExtensions.getAdCommentStruct(aweme) == null) {
            if (C1066270dkE.LIZ != null) {
                Aweme aweme2 = this.y;
                if (aweme2 != null && aweme2.getStarAtlasInfo() != null && this.y.getStarAtlasInfo().getStarAtlasLink() != null) {
                    StarAtlasLink starAtlasLink = this.y.getStarAtlasInfo().getStarAtlasLink();
                    HashMap<String, String> map = new HashMap<>();
                    map.put("enter_from", this.v);
                    map.put("link_type", "starmap_link");
                    map.put("compliance_data", starAtlasLink.getComplianceData());
                    map.put("bundle_non_ad_download_url", starAtlasLink.getDownloadUrl());
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.y);
                    if (awemeRawAdLIZIZ != null && !TextUtils.isEmpty(awemeRawAdLIZIZ.getCreativeIdStr())) {
                        map.put("bundle_biz_id", awemeRawAdLIZIZ.getCreativeIdStr());
                    } else {
                        map.put("bundle_biz_id", starAtlasLink.getId());
                    }
                    ((CommercializeGlueOpenService) AdCommentDependImpl.LJIILIIL()).LJ(getContext(), this.y, map);
                    if (((Boolean) CommentFlowPassSettings.LIZ.getValue()).booleanValue()) {
                        HashMap map2 = new HashMap();
                        map2.put("link_type", "starmap_link");
                        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("35959042", map2, (Activity) null, (Map<String, ? extends Object>) null);
                    }
                } else {
                    LinkData linkDataLIZ = C408470FtC.LIZ(this.y);
                    IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                    if (linkDataLIZ != null && iEnterpriseServiceLJJJJLL.LJJJJLI(linkDataLIZ.saiyanLinkType)) {
                        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c03161.d9371", Boolean.FALSE);
                        btmItemBuilder.setAddBtmChain(true);
                        btmItemBuilder.setBtmChainLength(EnterpriseBtmChainConfigSetting.LIZ().LIZ());
                        btmItemBuilder.withView(this);
                        btmItem = btmItemBuilder.build();
                    } else {
                        BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder("c03161.d9371", Boolean.TRUE);
                        btmItemBuilder2.setAddBtmChain(true);
                        btmItemBuilder2.setBtmChainLength(EnterpriseBtmChainConfigSetting.LIZ().LIZ());
                        btmItemBuilder2.withView(this);
                        btmItem = btmItemBuilder2.build();
                    }
                    HashMap map3 = new HashMap();
                    String strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken("c03161.d9371", PageFinder.via((View) this), null);
                    if (strCreateJumpSourceBtmToken != null && strCreateJumpSourceBtmToken.length() > 0) {
                        map3.put("source_btm_token", strCreateJumpSourceBtmToken);
                    }
                    String str = this.v;
                    Context context = getContext();
                    Aweme aweme3 = this.y;
                    Intrinsics.checkNotNullParameter(btmItem, "btmItem");
                    ((CommercializeGlueOpenService) AdCommentDependImpl.LJIILIIL()).LIZLLL(str, context, aweme3, btmItem, map3);
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder3 = new BtmItemBuilder("c03161.d9371", Boolean.FALSE);
                btmItemBuilder3.withView(this);
                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder3.build());
                ((CommercializeGlueOpenService) AdCommentDependImpl.LJIILIIL()).LIZIZ(this.y, this.x.getUser(), this.v, "click_comment_link", strCreateBtmId, true);
                Aweme aweme4 = this.y;
                if (aweme4 != null && (starAtlasInfo = aweme4.getStarAtlasInfo()) != null && (list = starAtlasInfo.clickTrackUrlList) != null) {
                    CommerceService.LJIILLIIL().LIZJ("click", list);
                }
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJJZ(this.x, this.v, this.y.getAid());
        }
    }

    public void LJ() {
        boolean z;
        float f;
        String commentNickName;
        boolean z2;
        int iMax;
        Aweme aweme;
        boolean z3;
        boolean z4;
        boolean z5;
        int iLIZ;
        int iLIZJ;
        int iDp2px;
        C0YVN c0yvn;
        if (this.a.getHierarchy().getRoundingParams() != null) {
            this.a.getHierarchy().getRoundingParams().setBorderWidth(UnitUtils.dp2px(0.5d));
            this.a.getHierarchy().getRoundingParams().setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.const_lSecondary));
        }
        User user = this.x.getUser();
        if (user != null) {
            UrlModel avatarThumb = user.getAvatarThumb();
            if (avatarThumb != null && avatarThumb.getUrlList() != null && avatarThumb.getUrlList().size() != 0) {
                Aweme aweme2 = this.y;
                if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null && AwemeRawAdExtensions.LIZIZ(this.y).getCommentArea() != null && AwemeRawAdExtensions.LIZIZ(this.y).getCommentArea().isUseNativeIcon() && this.y.getAuthor().getAvatarThumb() != null) {
                    CircleImageView circleImageView = this.a;
                    UrlModel avatarThumb2 = this.y.getAuthor().getAvatarThumb();
                    int i = this.f2893t;
                    FrescoHelper.LJ(circleImageView, avatarThumb2, i, i, null, this.a.getControllerListener());
                } else {
                    CircleImageView circleImageView2 = this.a;
                    int i2 = this.f2893t;
                    FrescoHelper.LJ(circleImageView2, avatarThumb, i2, i2, null, circleImageView2.getControllerListener());
                }
            } else {
                FrescoHelper.bindDrawableResource(this.a, R.drawable.ic_img_signin_defaultavatar);
            }
        }
        LIZLLL();
        if (C1069410dpI.LIZ(getEventType()) && (c0yvn = this.w) != null && c0yvn.LJ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            getTimeView().setVisibility(0);
        } else {
            getTimeView().setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = this.j.getLayoutParams();
        if (AdjustAdCommentViewOldStyle.LIZ()) {
            f = 4.0f;
        } else {
            f = 8.0f;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (LJIILIIL()) {
                iDp2px = UnitUtils.dp2px(2.0d);
            } else {
                iDp2px = UnitUtils.dp2px(f);
            }
            marginLayoutParams.topMargin = iDp2px;
            this.j.requestLayout();
        }
        this.n.setVisibility(0);
        this.n.setText(getResources().getText(R.string.__res_0x7f11070e));
        TextView textView = this.n;
        CommentColorMode commentColorMode = getCommentColorMode();
        if (textView != null) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(textView);
            c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(2.0d));
            Context context = textView.getContext();
            int i3 = C214000lL.LIZ;
            if (i3 == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i4 = R.color.__res_0x7f060156;
            if (!z5) {
                iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156);
            } else {
                iLIZ = CommentColorUtil.LIZ(context, R.color.__res_0x7f060136, commentColorMode);
            }
            c1317904z0LIZ.LIZJ.setColor(iLIZ);
            c1317904z0LIZ.LIZJ();
            Context context2 = textView.getContext();
            if (i3 == 1) {
                if (commentColorMode == CommentColorMode.MODE_DARK) {
                    i4 = R.color.__res_0x7f060180;
                }
                iLIZJ = C847820X7p.LIZJ(i4, context2);
            } else {
                iLIZJ = -1;
            }
            textView.setTextColor(iLIZJ);
        }
        Aweme aweme3 = this.y;
        if (aweme3 != null && AwemeRawAdExtensions.LIZIZ(aweme3) != null && AwemeRawAdExtensions.LIZIZ(this.y).getCommentArea() != null && AwemeRawAdExtensions.LIZIZ(this.y).getCommentArea().isUseNativeIcon()) {
            this.c.setText(UserNameUtils.LIZ(this.y.getAuthor()));
        } else {
            DmtTextView dmtTextView = this.c;
            if (TextUtils.isEmpty(this.x.getCommentNickName())) {
                commentNickName = "";
            } else {
                commentNickName = this.x.getCommentNickName();
            }
            dmtTextView.setText(commentNickName);
        }
        CircleImageView circleImageView3 = this.a;
        circleImageView3.setContentDescription(circleImageView3.getResources().getString(R.string.__res_0x7f111624, this.c.getText()));
        if (LJIILIIL()) {
            this.D.LIZJ();
        }
        this.p.setVisibility(8);
        LargeFontModeService.LIZ().textSpecialDipSize(this.c, 13.0f);
        LargeFontModeService.LIZ().textSpecialDipSize(this.d, 15.0f);
        if (LJIIIZ()) {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f060198));
            this.k.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f060198));
            MentionTextView mentionTextView = this.d;
            mentionTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView.getResources(), R.color.TextPrimary));
            this.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f060187));
            this.p.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d.getContext(), R.color.BGInputReverse));
        } else if (LJIIIIZZ()) {
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f060097));
            this.k.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f060097));
            MentionTextView mentionTextView2 = this.d;
            mentionTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView2.getResources(), R.color.__res_0x7f060095));
            this.j.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.d.getResources(), R.color.__res_0x7f060098));
            this.p.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d.getContext(), R.color.__res_0x7f060080));
        }
        C0X2Q.LIZIZ(this.c, getCommentColorMode());
        C0X2Q.LIZIZ(this.k, getCommentColorMode());
        this.c.setFontType(FontName.REGULAR);
        if (AdjustAdCommentViewOldStyle.LIZ()) {
            ConstraintLayout constraintLayout = this.s;
            if (constraintLayout != null && (constraintLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) this.s.getLayoutParams()).topMargin = UnitUtils.dp2px(-5.0d);
                this.s.requestLayout();
            }
            CircleImageView circleImageView4 = this.a;
            if (circleImageView4 != null) {
                circleImageView4.setPadding(circleImageView4.getPaddingLeft(), UnitUtils.dp2px(4.0d), this.a.getPaddingRight(), this.a.getPaddingBottom());
                this.a.requestLayout();
            }
            ViewGroup viewGroup = this.q;
            if (viewGroup != null && (viewGroup.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) this.q.getLayoutParams()).height = UnitUtils.dp2px(28.0d);
                this.s.requestLayout();
            }
        }
        int i5 = this.z.getInt(getDiggSpKey(), -1);
        int i6 = this.z.getInt(getBurySpKey(), -1);
        if (LJIILJJIL()) {
            C0YVN c0yvn2 = this.w;
            if (c0yvn2 != null && (aweme = c0yvn2.LIZ) != null) {
                if (aweme.getLinkDiggData() == null) {
                    iMax = Math.max(0, i5);
                    Aweme aweme4 = this.w.LIZ;
                    Object[] objArr = new Object[4];
                    objArr[0] = Long.valueOf(System.currentTimeMillis());
                    objArr[1] = aweme4.getAid();
                    if (aweme4.getLinkAdData() == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objArr[2] = Boolean.valueOf(z3);
                    if (C408470FtC.LIZ(aweme4) == null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objArr[3] = Boolean.valueOf(z4);
                    String str = String.format("some error happen %s, aid is %s, LinkAdData nullable is %b, LinkAdData cache nullable is %b while LinkDiggData is null ", objArr);
                    C1053000dOp.LJ(str);
                    EnsureManager.ensureNotReachHere(new IllegalStateException(str), "LinkDiggData is null");
                } else {
                    LinkDiggData linkDiggData = this.w.LIZ.getLinkDiggData();
                    if (linkDiggData.getDiggCount() != null) {
                        long jLongValue = linkDiggData.getDiggCount().longValue();
                        iMax = (int) jLongValue;
                        if (jLongValue != iMax) {
                            throw new ArithmeticException();
                        }
                    } else {
                        iMax = 0;
                    }
                    if (linkDiggData.getUserDigged() != null) {
                        if (linkDiggData.getUserDigged().booleanValue()) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                    }
                    if (linkDiggData.getUserBuried() != null) {
                        i6 = linkDiggData.getUserBuried().booleanValue() ? 1 : 0;
                    }
                }
            } else {
                iMax = 0;
            }
            this.x.setDiggCount(iMax);
        }
        if (i5 != -1) {
            this.x.setUserDigged(i5);
        }
        if (i6 != -1) {
            if (i5 == 1 && i6 == 1) {
                setBuried(false);
            } else {
                CommentStruct commentStruct = this.x;
                if (i6 == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                commentStruct.setUserBuried(z2);
            }
        }
        LJIL();
        this.d.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.0dpK
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                try {
                    CharSequence text = ((MentionTextView) view).getText();
                    if (text != null) {
                        String string = text.toString();
                        if (string.contains("[label]")) {
                            accessibilityNodeInfo.setText(string.replace("[label]", this.LIZ.getResources().getString(R.string.__res_0x7f111631)));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.v.AdCommentView$4", "oiniaccnodi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Aweme aweme5 = this.y;
        if (aweme5 != null && aweme5.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.y);
            HashMap map = new HashMap();
            map.put("tag", "comment_first_ad");
            map.put("label", "auto_comment_first_show");
            map.put("creative_id", awemeRawAdLIZIZ.getCreativeId());
            map.put("log_extra", awemeRawAdLIZIZ.getLogExtra());
            map.put("group_id", awemeRawAdLIZIZ.getGroupId());
            C1060680dbD c1060680dbD = new C1060680dbD();
            c1060680dbD.LIZ = false;
            c1060680dbD.LIZIZ = true;
            TrackShowMode mode = TrackShowMode.ALWAYS;
            Intrinsics.checkNotNullParameter(mode, "mode");
            c1060680dbD.LIZJ = mode;
            c1060680dbD.LJ = map;
            c1060680dbD.LJI = new AObjectS503S0100000_24(this, 1);
            C12KN.LIZIZ(this, c1060680dbD.LIZ());
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("ad_comment_view_bindview", getTrackLogMap());
        }
        if (this.w.LJFF) {
            ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
            layoutParams2.width = (int) UIUtils.dip2Px(getContext(), 44.0f);
            layoutParams2.height = (int) UIUtils.dip2Px(getContext(), 44.0f);
            this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse2));
            this.q.setVisibility(8);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(getContext(), 8.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, marginLayoutParams2);
        }
    }

    public void setEventType(String str) {
        this.v = str;
    }

    public void setOnInternalEventListener(InterfaceC1069260dp3 interfaceC1069260dp3) {
        this.A = new WeakReference<>(interfaceC1069260dp3);
    }

    public static Boolean LIZ(C1069200dox c1069200dox) {
        c1069200dox.getClass();
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("comment_first_show_v3_auto", c1069200dox.getTrackLogMap());
        }
        return Boolean.FALSE;
    }

    private void setBuried(boolean z) {
        this.x.setUserBuried(z);
        this.z.storeInt(getBurySpKey(), this.x.getUserBuried() ? 1 : 0);
    }

    private void setDigged(boolean z) {
        this.x.setUserDigged(z ? 1 : 0);
        LJIJJ();
        this.z.storeInt(getDiggSpKey(), this.x.getUserDigged());
        EventBusWrapper.post(new Object() { // from class: X.0dpH
        });
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.v.adc4", "com_ss_android_ugc_aweme_ad_comment_view_AdCommentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private void setContentViewText(List<TextExtraStruct> list) {
        boolean z;
        C0YVN c0yvn;
        MentionTextView mentionTextView = this.d;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        CommentStruct commentStruct = this.x;
        if (C1069410dpI.LIZ(getEventType()) && (c0yvn = this.w) != null && c0yvn.LJ == 1) {
            z = true;
        } else {
            z = false;
        }
        mentionTextView.setText(commentServiceLLLL.LJJJJLI(commentStruct, !(!z)));
        if (list != null) {
            this.d.LJJIFFI(list, new InterfaceC861590XkI() { // from class: X.0dp7
                @Override // X.InterfaceC861590XkI
                public final boolean LIZ(TextExtraStruct textExtraStruct) {
                    return false;
                }
            });
        }
        this.d.setText(CommonFeedServiceImpl.LJJJ().LJJIFFI(this.d.getText(), this.y, getContext(), LJIIIIZZ()));
    }

    public final void LJIIJJI(String str) {
        Aweme aweme = this.y;
        if (aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.y);
            String str2 = this.w.LJI;
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("track_type", "auto");
            map2.put("track_scene", "ad_comment");
            map2.put("comment_enter_from", str);
            map2.put("tab_name", str2);
            map.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map2));
            C1033110csk c1033110csk = new C1033110csk();
            c1033110csk.LIZ = awemeRawAdLIZIZ;
            c1033110csk.LJ = map;
            C197M.LJIIL(awemeRawAdLIZIZ, "comment_first_show", c1033110csk.LIZ());
            C1678580tfp.LIZIZ(this.y, "show");
        }
    }

    public void LJIILLIIL(View view) throws JSONException {
        String str;
        int i;
        if (this.x == null || this.y == null) {
            return;
        }
        int id = view.getId();
        this.B = id;
        boolean z = true;
        if (id == R.id.oa8) {
            if (this.x.getUserDigged() != 0) {
                z = false;
            }
            LLLILZJ(z, this.x);
            return;
        }
        int i2 = 35;
        if (id != R.id.ean) {
            if (id == R.id.avatar) {
                i2 = 72;
            } else {
                if (id == R.id.e42 || id == R.id.comment_container || ((C193I.LJIIJJI(getEventType()) && (id == R.id.eda || id == R.id.comment_container)) || (i = this.B) == R.id.content)) {
                    int i3 = this.B;
                    if (i3 != R.id.e42 && i3 != R.id.content) {
                        str = null;
                    } else {
                        str = MiPushMessage.KEY_TITLE;
                    }
                    LJI(str);
                    return;
                }
                if (i != R.id.eda) {
                    return;
                }
                Aweme aweme = this.y;
                if (aweme != null && AwemeRawAdExtensions.getAdCommentStruct(aweme) == null) {
                    LJIJI();
                    return;
                } else {
                    LJIJ(35);
                    return;
                }
            }
        }
        LJIJ(i2);
    }

    public void setData(C0YVN c0yvn) {
        this.w = c0yvn;
        this.x = c0yvn.LIZIZ;
        if (C193I.LJIIJJI(getEventType()) && c0yvn.LIZ != null && SearchSoftAdNewEnableSettings.LIZ()) {
            this.y = c0yvn.LIZ;
        } else {
            String aid = c0yvn.LIZIZ.getAid();
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Aweme awemeLJI = iAwemeServiceLJIJI.LJI(aid);
            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
            Aweme awemeLLIIJI = iAwemeServiceLJIJI.LLIIJI(aid);
            if (awemeById == null || (awemeLLIIJI != null && ((awemeById.getStarAtlasInfo() == null || awemeById.getStarAtlasInfo().getStarAtlasLink() == null) && awemeLLIIJI.getStarAtlasInfo() != null && awemeLLIIJI.getStarAtlasInfo().getStarAtlasLink() != null))) {
                awemeById = awemeLLIIJI;
            }
            if (awemeLJI == null) {
                awemeLJI = awemeById;
            }
            this.y = awemeLJI;
        }
        if (this.y == null) {
            this.y = c0yvn.LIZ;
        }
        LJII();
        LJ();
    }

    public void LIZIZ(boolean z) {
        int i;
        RelativeLayout relativeLayout = this.o;
        int iDp2px = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        relativeLayout.setVisibility(i);
        if (this.d.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
            if (!z) {
                iDp2px = UnitUtils.dp2px(16.0d);
            }
            marginLayoutParams.rightMargin = iDp2px;
            ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).topMargin = UnitUtils.dp2px(4.5d);
            ((ViewGroup.MarginLayoutParams) this.d.getLayoutParams()).bottomMargin = UnitUtils.dp2px(4.5d);
            this.d.requestLayout();
        }
        if (this.l != null) {
            if (AdjustAdCommentViewOldStyle.LIZ()) {
                this.l.getLayoutParams().height = UnitUtils.dp2px(24.0d);
                this.l.getLayoutParams().width = UnitUtils.dp2px(24.0d);
                this.l.requestLayout();
                return;
            }
            this.l.getLayoutParams().height = UnitUtils.dp2px(18.0d);
            this.l.getLayoutParams().width = UnitUtils.dp2px(18.0d);
            this.l.requestLayout();
        }
    }

    public final void LJI(String str) throws JSONException {
        int i;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.y);
        if (awemeRawAdLIZIZ != null && (awemeRawAdLIZIZ.getStock_type() <= 0 || (C193I.LJIIJJI(getEventType()) && SearchSoftAdNewEnableSettings.LIZ()))) {
            String openUrl = awemeRawAdLIZIZ.getOpenUrl();
            if (C193I.LJIIJJI(getEventType())) {
                C197M.LJFF(null, "", null, awemeRawAdLIZIZ);
                C1678580tfp.LIZIZ(this.y, "click");
            } else {
                JSONObject extJson = getExtJson();
                C197M.LJFF(str, String.valueOf(this.y.authorUserId), extJson, awemeRawAdLIZIZ);
                if (C1066270dkE.LIZ != null && AdCommentDependImpl.LJIILJJIL(openUrl)) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    C1033110csk c1033110csk = new C1033110csk();
                    c1033110csk.LIZ = awemeRawAdLIZIZ;
                    c1033110csk.LIZJ = false;
                    iAdLogServiceLJI.onV1AdEvent("comment_first_ad", "click_message", c1033110csk.LIZ(), awemeRawAdLIZIZ);
                } else {
                    C1033110csk c1033110csk2 = new C1033110csk();
                    c1033110csk2.LIZ = awemeRawAdLIZIZ;
                    c1033110csk2.LIZLLL = extJson;
                    C197M.LJIIL(awemeRawAdLIZIZ, "click_title", c1033110csk2.LIZ());
                    if (awemeRawAdLIZIZ.getOriginalSystemOrigin() == 24 && awemeRawAdLIZIZ.getExternalAction() == 182) {
                        C1033110csk c1033110csk3 = new C1033110csk();
                        c1033110csk3.LIZ = awemeRawAdLIZIZ;
                        C197M.LJIIL(awemeRawAdLIZIZ, "click_cart", c1033110csk3.LIZ());
                    }
                }
            }
        }
        if (C1069410dpI.LIZ(getEventType())) {
            i = 22;
        } else {
            i = 4;
        }
        LJIILL(i);
        LJIJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r11) {
        /*
            r10 = this;
            java.lang.ref.WeakReference<X.0dp3> r0 = r10.A
            if (r0 == 0) goto Ld
            java.lang.Object r0 = r0.get()
            X.0dp3 r0 = (X.InterfaceC1069260dp3) r0
            r0.onItemClick()
        Ld:
            com.ss.android.ugc.aweme.commercialize.model.CommentStruct r0 = r10.x
            if (r0 != 0) goto L12
            return
        L12:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.y
            if (r0 == 0) goto Lcd
            boolean r0 = r0.isAd()
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.y
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r4 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r4 != 0) goto L25
            return
        L25:
            boolean r0 = r4.isHardAd()
            if (r0 != 0) goto L3c
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r3 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            java.lang.String r2 = "photo"
            java.lang.String r1 = "comment_ad"
            java.lang.String r0 = "otherclick"
            X.12Zc r0 = r3.onAdEventWithRefer(r1, r0, r4, r2)
            r0.LJIIIZ()
        L3c:
            int r0 = r4.getStock_type()
            r3 = 22
            r7 = r11
            if (r0 <= 0) goto L4e
            if (r7 != r3) goto L4d
            boolean r0 = com.ss.android.ugc.aweme.commercialize.setting.SearchSoftAdNewEnableSettings.LIZ()
            if (r0 != 0) goto L4e
        L4d:
            return
        L4e:
            X.19bm r0 = r10.C
            boolean r0 = r0.isAd()
            if (r0 != 0) goto L61
            X.19bm r2 = r10.C
            android.content.Context r1 = r10.getContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.y
            r2.LIZJ(r1, r0)
        L61:
            com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl r0 = X.C1066270dkE.LIZ
            if (r0 == 0) goto Lcd
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.y
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            boolean r0 = r0.isLive()
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r10.y
            java.lang.String r1 = r10.v
            X.0dkG r0 = com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl.LJIILIIL()
            r0.getClass()
            X.AbstractC1566370qkq.LJJIII(r2, r1)
        L7f:
            android.content.Context r4 = r10.getContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r10.y
            X.19bm r6 = r10.C
            r0 = 4
            java.lang.String r8 = ""
            if (r7 == r0) goto Lc4
            if (r7 == r3) goto Lae
            r0 = 35
            if (r7 == r0) goto Lc7
            r0 = 72
            if (r7 == r0) goto Lca
        L96:
            r3 = r8
        L97:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto La8
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r10)
            r0 = 0
            java.lang.String r8 = r2.createJumpSourceBtmToken(r3, r1, r0)
        La8:
            X.0dpF r9 = r10.G
            com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl.LJIILLIIL(r4, r5, r6, r7, r8, r9)
            return
        Lae:
            int r1 = r10.B
            r0 = 2131363808(0x7f0a07e0, float:1.8347435E38)
            if (r1 == r0) goto Lca
            r0 = 2131398470(0x7f0a8f46, float:1.8417738E38)
            if (r1 == r0) goto Lc7
            r0 = 2131370114(0x7f0a2082, float:1.8360225E38)
            if (r1 == r0) goto Lc7
            r0 = 2131371334(0x7f0a2546, float:1.83627E38)
            if (r1 != r0) goto L96
        Lc4:
            java.lang.String r3 = "c49487.d395719"
            goto L97
        Lc7:
            java.lang.String r3 = "c49487.d90366"
            goto L97
        Lca:
            java.lang.String r3 = "c49487.d954455"
            goto L97
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1069200dox.LJIILL(int):void");
    }

    public final void LJIJ(int i) throws JSONException {
        String str;
        if (i == 35) {
            str = "name";
        } else {
            str = UGCMonitor.TYPE_PHOTO;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.y);
        if (awemeRawAdLIZIZ != null) {
            String openUrl = awemeRawAdLIZIZ.getOpenUrl();
            if (C193I.LJIIJJI(getEventType())) {
                C197M.LJFF(null, "", null, awemeRawAdLIZIZ);
            } else {
                String strValueOf = String.valueOf(this.y.authorUserId);
                JSONObject extJson = getExtJson();
                C197M.LJFF(str, strValueOf, extJson, awemeRawAdLIZIZ);
                if (C1066270dkE.LIZ != null && AdCommentDependImpl.LJIILJJIL(openUrl)) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    C1033110csk c1033110csk = new C1033110csk();
                    c1033110csk.LIZ = awemeRawAdLIZIZ;
                    c1033110csk.LIZJ = false;
                    iAdLogServiceLJI.onV1AdEvent("comment_first_ad", "click_message", c1033110csk.LIZ(), awemeRawAdLIZIZ);
                } else {
                    C1033110csk c1033110csk2 = new C1033110csk();
                    c1033110csk2.LIZ = awemeRawAdLIZIZ;
                    c1033110csk2.LIZLLL = extJson;
                    C197M.LJIIL(awemeRawAdLIZIZ, "click_source", c1033110csk2.LIZ());
                }
            }
        }
        C1678580tfp.LIZIZ(this.y, "click");
        if (C193I.LJIIJJI(getEventType())) {
            i = 22;
        }
        LJIILL(i);
        Aweme aweme = this.y;
        if (aweme != null && AwemeRawAdExtensions.getAdCommentStruct(aweme) == null && C1066270dkE.LIZ != null) {
            Aweme aweme2 = this.y;
            Intrinsics.checkNotNullParameter(aweme2, "aweme");
            LinkData linkDataLIZ = C408470FtC.LIZ(aweme2);
            if ((linkDataLIZ != null && linkDataLIZ.linkType == 0) || aweme2.musicPromoteCommentAnchor != null || aweme2.getStarAtlasInfo() != null || aweme2.getAwemeNationalTask() != null) {
                EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
                String str2 = this.v;
                enterPersonalDetailEvent.LIZJ = str2;
                enterPersonalDetailEvent.LLIIJI = str2;
                enterPersonalDetailEvent.LJJJJIZL("click_head");
                enterPersonalDetailEvent.LLII = "slide";
                enterPersonalDetailEvent.LJJJJZ(this.y);
                enterPersonalDetailEvent.LJJLIIIJILLIZJL = this.y.getRequestId();
                enterPersonalDetailEvent.post();
                ((CommercializeGlueOpenService) AdCommentDependImpl.LJIILIIL()).LJFF(getContext(), this.y.getAuthor());
            }
        }
    }

    @Override // X.InterfaceC1038220d0z
    public final void Y1(Comment comment, boolean z) {
        if (LJIILJJIL()) {
            WeakReference<InterfaceC1069260dp3> weakReference = this.A;
            if (weakReference != null && weakReference.get() != null) {
                this.A.get().LIZ(comment);
            }
            LJIJJLI();
            return;
        }
        setBuried(z);
        if (!this.x.isUserDigged()) {
            return;
        }
        setDigged(false);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0dpF] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0dp2] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0dp4] */
    public C1069200dox(Context context, int i) {
        super(context, null, 0);
        this.v = "";
        this.z = Keva.getRepo("ad_comment");
        this.B = 0;
        this.C = new C21615119bm();
        this.G = new InterfaceC1564960qiZ() { // from class: X.0dpF
            @Override // X.InterfaceC1564960qiZ
            public final void LIZ(int i2) {
            }

            @Override // X.InterfaceC1564960qiZ
            public final /* synthetic */ void LIZIZ() {
            }
        };
        this.H = new AObjectS503S0100000_24(this, 0);
        this.I = new InterfaceC1038170d0u() { // from class: X.0dp2
            @Override // X.InterfaceC1038170d0u
            public final void LJIL(C1040310d4M c1040310d4M) {
            }

            @Override // X.InterfaceC1038170d0u
            public final void LIZLLL(Comment comment, int i2, C1040310d4M c1040310d4M) {
                boolean z;
                C1069200dox c1069200dox = this.a;
                if (c1069200dox.x.getUserDigged() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1069200dox.LLLILZJ(z, comment);
            }
        };
        this.f2891J = new InterfaceC1039750d3S() { // from class: X.0dp4
            @Override // X.InterfaceC1039750d3S
            public final void LJJII(int i2, Comment comment) {
                if (comment == null) {
                    return;
                }
                this.a.Y1(comment, !comment.getUserBuried());
            }
        };
        this.u = context;
        LayoutInflater.from(context).inflate(LJFF(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        new AdCommentView_ViewBinding(this, this);
        setOrientation(1);
        RtlHelperKt.adjustRtlInList(this.d);
        RtlHelperKt.adjustRtlInList(this.g);
        CommentService.LIZ.getClass();
        this.D = CommentServiceImpl.LLLL().LLJL();
        LJII();
    }

    @Override // X.InterfaceC1038220d0z
    public final void LLLILZJ(boolean z, Comment comment) {
        if (LJIIJ()) {
            return;
        }
        if (z) {
            try {
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null && !topActivity.isFinishing() && !topActivity.isDestroyed() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow()).setHapticFeedbackEnabled(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(topActivity.getWindow()).performHapticFeedback(3);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.com4.v.adc4", "trivib1", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th);
            }
        }
        if (LJIILJJIL()) {
            WeakReference<InterfaceC1069260dp3> weakReference = this.A;
            if (weakReference != null && weakReference.get() != null) {
                this.A.get().LIZIZ(comment);
            }
            LJIJJLI();
            return;
        }
        setDigged(z);
        if (!this.x.getUserBuried()) {
            return;
        }
        setBuried(false);
    }
}
