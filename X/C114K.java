package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.interaction.comment.mutual.widget.CommentMutualDiggLayout$initView$2;
import com.ss.android.ugc.aweme.interaction.comment.mutual.widget.FoldableLayout;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.114K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114K extends FrameLayout {
    public static int s = 7;

    /* renamed from: t, reason: collision with root package name */
    public static int f3972t;
    public final String a;
    public final Aweme b;
    public final int c;
    public TextView d;
    public FoldableLayout e;
    public int f;
    public final C09BH g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public LifecycleOwner f3973m;
    public Aweme n;
    public VideoCommentPageParam o;
    public final Lazy p;
    public C194815113q q;
    public final C114L r;

    private final int getAvatarWidth() {
        return ((Number) this.k.getValue()).intValue();
    }

    private final C908103a0 getLifeCycleObs() {
        return (C908103a0) this.p.getValue();
    }

    private final int getMarginH() {
        return ((Number) this.l.getValue()).intValue();
    }

    private final int getMaxSpaceHBonus() {
        return ((Number) this.i.getValue()).intValue();
    }

    private final int getMinSpaceH() {
        return ((Number) this.h.getValue()).intValue();
    }

    private final int getMinSpaceV() {
        return ((Number) this.j.getValue()).intValue();
    }

    private final Activity getActivity() {
        Object obj = this.f3973m;
        if (obj instanceof Fragment) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            return ((Fragment) obj).getActivity();
        }
        if (obj instanceof Activity) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Activity");
            return (Activity) obj;
        }
        Context context = getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public final void LIZIZ() {
        int i = 0;
        Integer[] numArr = {Integer.valueOf(R.id._0mc_res_0x7f0aad58), Integer.valueOf(R.id.rv3), Integer.valueOf(R.id.bottomDivider)};
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, numArr[i].intValue());
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
            i++;
        } while (i < 3);
    }

    public final void LIZJ() {
        String aid;
        int awemeType;
        if (this.q == null) {
            C194815113q c194815113q = new C194815113q();
            c194815113q.LIZ = new C194814113p(c194815113q, this.o);
            C114L view = this.r;
            Intrinsics.checkNotNullParameter(view, "view");
            c194815113q.LIZIZ = view;
            this.q = c194815113q;
        }
        C194815113q c194815113q2 = this.q;
        if (c194815113q2 != null) {
            Aweme aweme = this.n;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            Aweme aweme2 = this.n;
            if (aweme2 != null) {
                awemeType = aweme2.getAwemeType();
            } else {
                awemeType = 0;
            }
            c194815113q2.LIZJ(awemeType, aid, "");
        }
    }

    public final void LIZLLL() {
        Integer[] numArr = {Integer.valueOf(R.id._0mc_res_0x7f0aad58), Integer.valueOf(R.id.rv3), Integer.valueOf(R.id.bottomDivider)};
        int i = 0;
        do {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, numArr[i].intValue());
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            i++;
        } while (i < 3);
    }

    public final void LIZ() {
        ViewGroup.LayoutParams layoutParams;
        if (getMeasuredWidth() <= 0) {
            return;
        }
        int measuredWidth = getMeasuredWidth() - getMarginH();
        int minSpaceH = getMinSpaceH() + getAvatarWidth();
        int i = measuredWidth / minSpaceH;
        int iMin = Math.min(getMaxSpaceHBonus(), (measuredWidth % minSpaceH) / i);
        int i2 = minSpaceH + iMin;
        FoldableLayout foldableLayout = this.e;
        if (foldableLayout != null) {
            foldableLayout.LIZ(Integer.valueOf(getMinSpaceH() + iMin), Integer.valueOf(getMinSpaceV()));
        }
        FoldableLayout foldableLayout2 = this.e;
        if (foldableLayout2 != null) {
            foldableLayout2.setSpanCount(i);
        }
        FoldableLayout foldableLayout3 = this.e;
        if (foldableLayout3 != null) {
            foldableLayout3.c.notifyDataSetChanged();
        }
        int i3 = i2 * i;
        FoldableLayout foldableLayout4 = this.e;
        if (foldableLayout4 != null && (layoutParams = foldableLayout4.getLayoutParams()) != null) {
            layoutParams.width = i3;
        }
        FoldableLayout foldableLayout5 = this.e;
        if (foldableLayout5 != null) {
            foldableLayout5.requestLayout();
        }
        s = i;
        f3972t = iMin;
    }

    public final void setCommentPageParam(VideoCommentPageParam videoCommentPageParam) {
        this.o = videoCommentPageParam;
    }

    @Subscribe
    public final void favoriteSettingChange(C0W2H event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZJ();
    }

    @Subscribe
    public final void onCommentPanelDismiss(C1043940dAD event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.n;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, event.LIZIZ) && event.LIZ == 0) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.com4.mutual.w.CommentMutualDiggLayout", "com_ss_android_ugc_aweme_interaction_comment_mutual_widget_CommentMutualDiggLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj = event.LIZIZ;
        String aid = null;
        if ((obj instanceof String) && obj != null && event.LIZ == 13) {
            Aweme aweme = this.n;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (Intrinsics.areEqual(obj, aid)) {
                LIZJ();
            }
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner == null || Intrinsics.areEqual(this.f3973m, lifecycleOwner)) {
            return;
        }
        this.f3973m = lifecycleOwner;
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(getLifeCycleObs());
        }
        EventBusWrapper.register(this);
        this.g.d = getActivity();
    }

    public final void setAwe(Aweme aweme) {
        Drawable drawable;
        this.n = aweme;
        if (!C21629519e6.LJJIL(aweme) && !C21629519e6.LJJJZ(this.n)) {
            C19452010wl c19452010wl = C19452010wl.LIZIZ;
            if (c19452010wl.LJFF().LJI(this.n)) {
                TextView textView = this.d;
                if (textView != null) {
                    textView.setText(c19452010wl.LJFF().LJIIIZ().LIZLLL());
                    return;
                }
                return;
            }
            if (C21629519e6.LJJJJLL(this.n)) {
                TextView textView2 = this.d;
                if (textView2 == null) {
                    return;
                }
                String stringValue = SettingsManager.getInstance().getStringValue("story_24_comment_digg_view_author_title", "朋友的点赞和评论");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                textView2.setText(stringValue);
                return;
            }
            TextView textView3 = this.d;
            if (textView3 == null) {
                return;
            }
            String stringValue2 = SettingsManager.getInstance().getStringValue("story_24_comment_digg_view_visitor_title", "只能看到朋友的点赞和评论");
            Intrinsics.checkNotNullExpressionValue(stringValue2, "getStringValue(...)");
            textView3.setText(stringValue2);
            return;
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            String stringValue3 = SettingsManager.getInstance().getStringValue("story_mutual_comment_panel_title", "朋友");
            Intrinsics.checkNotNullExpressionValue(stringValue3, "getStringValue(...)");
            textView4.setText(stringValue3);
        }
        if (!SettingsManager.getInstance().getBooleanValue("enable_story_mutual_comment_panel_icon", true) || (drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f082d01)) == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        float f = 14;
        drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        drawable.setTint(this.f);
        TextView textView5 = this.d;
        if (textView5 != null) {
            textView5.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView6 = this.d;
        if (textView6 == null) {
            return;
        }
        textView6.setCompoundDrawables(null, null, drawable, null);
    }

    public final void LJ(Long l, List list) {
        boolean z;
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        AwemeStatistics statistics3;
        String uid;
        if (l != null) {
            long jLongValue = l.longValue();
            Aweme aweme = this.n;
            boolean z2 = true;
            if (aweme != null && aweme.getUserDigg() == 1) {
                z = true;
            } else {
                z = false;
            }
            String curUserId = AccountProxyService.userService().getCurUserId();
            String aid = null;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    User user = ((C19445810vl) next).LIZIZ;
                    if (user != null) {
                        uid = user.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(curUserId, uid)) {
                        if (next == null) {
                            break;
                        }
                    }
                }
                z2 = false;
            } else {
                z2 = false;
            }
            if (z ^ z2) {
                return;
            }
            long diggCount = 0;
            if (jLongValue >= 0) {
                Aweme aweme2 = this.n;
                if (aweme2 != null && (statistics3 = aweme2.getStatistics()) != null) {
                    diggCount = statistics3.getDiggCount();
                }
                if (diggCount != jLongValue) {
                    Aweme awemeById = AwemeService.LJIJI().getAwemeById(C16EO.LIZIZ(this.n));
                    if (awemeById != null && (statistics2 = awemeById.getStatistics()) != null) {
                        statistics2.setDiggCount(jLongValue);
                    }
                    Aweme aweme3 = this.n;
                    if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                        statistics.setDiggCount(jLongValue);
                    }
                    C114P c114p = new C114P();
                    Aweme aweme4 = this.n;
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    }
                    c114p.LIZIZ = aid;
                    c114p.LIZ = Long.valueOf(jLongValue);
                    EventBusWrapper.post(c114p);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C114K(Context ctx, Aweme aweme, String enterFrom) throws Throwable {
        FragmentActivity fragmentActivity;
        int iLIZ;
        ViewGroup.LayoutParams layoutParams;
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.a = enterFrom;
        this.b = aweme;
        this.c = 2;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f0601c0);
        C09BH c09bh = new C09BH(enterFrom, aweme);
        this.g = c09bh;
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(383));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(382));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(384));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(380));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(381));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), R.layout.__res_0x7f0d1d7c, this, true);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._3n6_res_0x7f0ac095);
        FoldableLayout foldableLayout = (FoldableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rv3);
        this.e = foldableLayout;
        if (foldableLayout != null) {
            foldableLayout.setSpanCount(s);
        }
        int screenWidth = UIUtils.getScreenWidth(getContext()) - getMarginH();
        int minSpaceH = getMinSpaceH() + getAvatarWidth();
        f3972t = Math.min(getMaxSpaceHBonus(), (screenWidth % minSpaceH) / (screenWidth / minSpaceH));
        FoldableLayout foldableLayout2 = this.e;
        if (foldableLayout2 != null && (layoutParams = foldableLayout2.getLayoutParams()) != null) {
            layoutParams.width = s * (getMinSpaceH() + getAvatarWidth() + f3972t);
        }
        FoldableLayout foldableLayout3 = this.e;
        if (foldableLayout3 != null) {
            foldableLayout3.requestLayout();
        }
        FoldableLayout foldableLayout4 = this.e;
        if (foldableLayout4 != null) {
            foldableLayout4.LIZ(Integer.valueOf(getMinSpaceH() + f3972t), Integer.valueOf(getMinSpaceV()));
        }
        FoldableLayout foldableLayout5 = this.e;
        if (foldableLayout5 != null) {
            Integer num = 2;
            Integer num2 = 15;
            if (num != null) {
                foldableLayout5.c.e = num.intValue();
            }
            if (num2 != null) {
                foldableLayout5.c.f = num2.intValue();
            }
        }
        FoldableLayout foldableLayout6 = this.e;
        if (foldableLayout6 != null) {
            foldableLayout6.setHasMore(true);
        }
        FoldableLayout foldableLayout7 = this.e;
        if (foldableLayout7 != null) {
            foldableLayout7.setAdapter(c09bh);
        }
        FoldableLayout foldableLayout8 = this.e;
        if (foldableLayout8 != null) {
            foldableLayout8.c.g = new ALambdaS869S0100000_38(this, 407);
        }
        FoldableLayout foldableLayout9 = this.e;
        if (foldableLayout9 != null) {
            foldableLayout9.c.h = new CommentMutualDiggLayout$initView$2(this);
        }
        if ((ctx instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ctx) != null) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LJJIJIL(fragmentActivity)) {
                this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f0614f7);
                iLIZ = C847820X7p.LIZJ(R.color.__res_0x7f0600f2, ctx);
            } else {
                this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f0601c0);
                iLIZ = C847820X7p.LIZ(R.color.__res_0x7f0600f2, ctx);
            }
            TextView textView = this.d;
            if (textView != null) {
                textView.setTextColor(this.f);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bottomDivider);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(iLIZ);
            }
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.114O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        });
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 323));
        this.r = new C114L(this);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.114N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            });
        }
    }
}
