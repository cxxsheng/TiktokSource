package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.config.FloatStaySide;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant.safe_zone.SafeZoneArea;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantCircleStyle;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.new_user.NewUserBlock;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.presenter.active.FloatViewActiveStatusManager;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantLayoutClipChildrenOptExp;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import com.ss.android.ugc.pendant_base.view.block.ScheduleExtendBlock;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1129930fOu extends C1126880fJz implements View.OnClickListener, InterfaceC1130730fQC, InterfaceC1132550fT8, InterfaceC1130070fP8, InterfaceC1130060fP7 {
    public static final /* synthetic */ int R = 0;
    public Map<Integer, View> C;
    public ConstraintLayout D;
    public View E;
    public AbstractC1132730fTQ F;
    public C1132700fTN G;
    public final ScheduleExtendBlock H;
    public final C1138090fc4 I;

    /* renamed from: J, reason: collision with root package name */
    public final C1130030fP4 f2943J;
    public final ArrayList<InterfaceC1130010fP2> K;
    public boolean L;
    public final C1126410fJE M;
    public View.OnClickListener N;

    /* renamed from: O, reason: collision with root package name */
    public Function0<String> f2944O;
    public Function0<Boolean> P;
    public boolean Q;

    @Override // X.C1126880fJz, X.C1130750fQE
    public final void LLZLLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1130750fQE, X.InterfaceC1126510fJO
    public ViewGroup getView() {
        return this;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setCanDrag(boolean z) {
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setStaySide(FloatStaySide floatStaySide) {
        Intrinsics.checkNotNullParameter(floatStaySide, "<set-?>");
    }

    public final ArrayList<InterfaceC1130010fP2> getBlockList() {
        return this.K;
    }

    public final View.OnClickListener getClickListener() {
        return this.N;
    }

    public final AbstractC1132730fTQ getCurShowingLayoutHolder() {
        return this.F;
    }

    public final Function0<String> getEventPageProvider() {
        return this.f2944O;
    }

    public final C1130030fP4 getExtendContainerBlock() {
        return this.f2943J;
    }

    public final Function0<Boolean> getNoDragFunc() {
        return this.P;
    }

    public final C1138090fc4 getPopoverBlock() {
        return this.I;
    }

    public final C1132700fTN getRedPacketBlock() {
        return this.G;
    }

    public final ScheduleExtendBlock getScheduleExtendBlock() {
        return this.H;
    }

    public final boolean getShouldShowLoadingView() {
        return this.G.q;
    }

    @Override // X.C1130750fQE, X.InterfaceC1126510fJO
    public /* bridge */ /* synthetic */ View getView() {
        getView();
        return this;
    }

    public final InterfaceC1130040fP5 getCurrentBlock() {
        if (this.L) {
            return this.G;
        }
        int i = C1132200fSZ.c;
        C1132450fSy.LIZ();
        return this.G;
    }

    public final View getMNotActivatedView() {
        View view = this.E;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mNotActivatedView");
        return null;
    }

    public final ConstraintLayout getMPendantExtendOpenLayout() {
        ConstraintLayout constraintLayout = this.D;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPendantExtendOpenLayout");
        return null;
    }

    @Override // X.C1130750fQE
    public FloatStaySide getStaySide() {
        Lazy lazy = VideoPendantPosition.LIZ;
        if (VideoPendantPosition.LJFF) {
            return FloatStaySide.SideAuto;
        }
        return FloatStaySide.SideLeft;
    }

    @Override // X.C1130750fQE
    public final boolean LLZZJLIL() {
        IGoldBoosterService iGoldBoosterServiceLIZ;
        if (super.LLZZJLIL() || ((iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ()) != null && iGoldBoosterServiceLIZ.isShowAlienationPendant())) {
            return true;
        }
        return false;
    }

    public final int getLayoutId() {
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.pendantScale() > 1.0f) {
            return R.layout.__res_0x7f0d27a6;
        }
        return R.layout.__res_0x7f0d27a5;
    }

    @Override // X.C1130750fQE
    public float getBottomMargin() {
        SafeZoneArea safeZoneAreaLLLLLLLLLL;
        Float f;
        SafeZoneArea safeZoneAreaLLLLLLLLLL2;
        Float f2;
        ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class);
        if (getStayOnRight()) {
            if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL2 = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f2 = safeZoneAreaLLLLLLLLLL2.LIZLLL) == null) {
                return 0.0f;
            }
            return f2.floatValue();
        }
        if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f = safeZoneAreaLLLLLLLLLL.LIZJ) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    @Override // X.C1130750fQE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean getCanDrag() {
        /*
            r4 = this;
            com.ss.android.ugc.pendant_base.presenter.PendantController r0 = com.ss.android.ugc.pendant_base.presenter.PendantController.a
            kotlin.jvm.functions.Function0<java.lang.Boolean> r3 = r4.P
            boolean r0 = X.C1131490fRQ.LIZLLL
            r2 = 0
            r1 = 1
            if (r0 != 0) goto L12
            boolean r0 = com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()
            if (r0 == 0) goto L1a
            X.C1131490fRQ.LIZLLL = r1
        L12:
            int r0 = X.C1132470fT0.LIZ
            if (r0 < 0) goto L1b
            boolean r0 = X.C1126910fK2.LIZ
            if (r0 != 0) goto L1b
        L1a:
            return r2
        L1b:
            if (r3 != 0) goto L1f
            r2 = 1
            return r2
        L1f:
            java.lang.Object r0 = r3.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = r0 ^ 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1129930fOu.getCanDrag():boolean");
    }

    @Override // X.C1130750fQE
    public float getTopMargin() {
        SafeZoneArea safeZoneAreaLLLLLLLLLL;
        Float f;
        SafeZoneArea safeZoneAreaLLLLLLLLLL2;
        Float f2;
        ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class);
        if (getStayOnRight()) {
            if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL2 = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f2 = safeZoneAreaLLLLLLLLLL2.LIZIZ) == null) {
                return 0.0f;
            }
            return f2.floatValue();
        }
        if (iSafeZoneComponent == null || (safeZoneAreaLLLLLLLLLL = iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(this))) == null || (f = safeZoneAreaLLLLLLLLLL.LIZ) == null) {
            return 0.0f;
        }
        return f.floatValue();
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public final void release() {
        EventBusWrapper.unregister(this);
        this.f2944O = null;
        this.P = null;
        Iterator<InterfaceC1130010fP2> it = this.K.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1130010fP2 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    @Override // X.InterfaceC1132550fT8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean getRealStayOnRight() {
        /*
            r8 = this;
            android.view.ViewParent r0 = r8.getParent()
            if (r0 == 0) goto L2e
            android.view.ViewParent r0 = r8.getParent()
            java.lang.String r1 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.view.View r0 = (android.view.View) r0
            int r0 = r0.getWidth()
            if (r0 <= 0) goto L2e
            android.view.ViewParent r0 = r8.getParent()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            android.view.View r0 = (android.view.View) r0
            int r4 = r0.getWidth()
        L24:
            float r7 = com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition.LIZJ
            int r0 = r8.getWidth()
            r3 = 1
            if (r0 > 0) goto L74
            goto L37
        L2e:
            android.content.Context r0 = r8.getContext()
            int r4 = com.bytedance.common.utility.UIUtils.getScreenWidth(r0)
            goto L24
        L37:
            com.ss.android.ugc.aweme.ui.UIExtKt.LJ(r8)     // Catch: java.lang.Throwable -> L3f
            int r5 = r8.getMeasuredWidth()     // Catch: java.lang.Throwable -> L3f
            goto L78
        L3f:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.pen.v.vid73"
            java.lang.String r2 = "grea1sta9ori"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "getRealStayOnRight, t="
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "VideoCountPendant"
            com.ss.android.agilelogger.ALog.e(r0, r1)
            int r0 = X.C1129950fOw.LIZ()
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r3, r1, r0)
            int r5 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L78
        L74:
            int r5 = r8.getWidth()
        L78:
            com.ss.android.ugc.pendant.config.FloatStaySide r0 = r8.getStaySide()
            int[] r1 = X.C1129800fOh.LIZIZ
            int r0 = r0.ordinal()
            r2 = r1[r0]
            if (r2 == r3) goto La2
            r1 = 2
            if (r2 == r1) goto L9a
            r0 = 3
            if (r2 != r0) goto La4
            int r5 = r5 / r1
            float r0 = (float) r5
            float r7 = r7 + r0
            float r0 = r8.getStaySideAutoXOffset()
            float r7 = r7 - r0
            int r4 = r4 / r1
            float r0 = (float) r4
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto La2
        L9a:
            r8.setStayOnRight(r3)
            boolean r0 = r8.getStayOnRight()
            return r0
        La2:
            r3 = 0
            goto L9a
        La4:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1129930fOu.getRealStayOnRight():boolean");
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.N = onClickListener;
    }

    public final void setCurShowingLayoutHolder(AbstractC1132730fTQ abstractC1132730fTQ) {
        this.F = abstractC1132730fTQ;
    }

    public final void setEventPageProvider(Function0<String> function0) {
        this.f2944O = function0;
    }

    public final void setNoDragFunc(Function0<Boolean> function0) {
        this.P = function0;
    }

    public void setStayOnRightFlag(boolean z) {
        setStayOnRight(z);
    }

    public final void setTopView(boolean z) {
        this.L = z;
    }

    public final void setMNotActivatedView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.E = view;
    }

    public final void setMPendantExtendOpenLayout(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.D = constraintLayout;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setOnContentClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.N = listener;
    }

    public final void setRedPacketBlock(C1132700fTN c1132700fTN) {
        Intrinsics.checkNotNullParameter(c1132700fTN, "<set-?>");
        this.G = c1132700fTN;
    }

    @Override // X.C1130750fQE, X.InterfaceC1126510fJO
    public final <T extends InterfaceC1133400fUV> T LJIILIIL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return (T) this.M.LIZ(tag);
    }

    @Override // X.C1130750fQE, X.InterfaceC1126510fJO
    public final <T extends InterfaceC1133400fUV> T LJJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.M.query(clazz);
    }

    public void setProgressStyle(int i) {
        ((SimpleRoundProgress) a(R.id.progress)).setStyle(i);
    }

    public final void setShouldShowLoadingView(boolean z) {
        C1132700fTN c1132700fTN = this.G;
        c1132700fTN.q = z;
        if (!z) {
            UIUtils.setViewVisibility(c1132700fTN.LLLFF(), 8);
        }
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        UIUtils.setViewVisibility(a(R.id.w5s), 0);
        ((TextView) a(R.id.w5s)).setText(text);
    }

    @Override // X.InterfaceC1130070fP8
    public final void LJLILLLLZI(String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            C1141290fhE.LIZ("pendant_template", (SimpleDraweeView) a(R.id.n_s), str, null);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            b(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1129930fOu.class.getName());
            b(this, view);
        }
    }

    @Override // X.InterfaceC1132550fT8
    public void setProgressColor(String str) {
        if (str == null || str.length() == 0) {
            str = "#ffdb73";
        }
        ((SimpleRoundProgress) a(R.id.progress)).setProgressColor(C1127030fKE.LIZ(str));
    }

    public final View a(int i) {
        if (this.C == null) {
            this.C = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.C.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.C.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1126880fJz, X.C1130750fQE, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.vid73", "com_ss_android_ugc_pendant_base_view_VideoCountPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1132550fT8
    public final void LLLILZLLLI(final boolean z) {
        if (this.p) {
            ALog.i("VideoCountPendant", "isUserDrag, return");
            return;
        }
        if (this.Q) {
            ALog.i("VideoCountPendant", "tryAdjustPendantPosition delay");
            return;
        }
        boolean zLIZIZ = C1131490fRQ.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryAdjustPendantPosition is called. fold=");
        sb.append(zLIZIZ);
        ALog.i("VideoCountPendant", StringBuilderCache.release(sb));
        if (!zLIZIZ) {
            if (getX() == 0.0f && getY() == 0.0f) {
                this.Q = true;
                TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0fP0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu = this.a;
                        viewOnClickListenerC1129930fOu.Q = false;
                        viewOnClickListenerC1129930fOu.LLLILZLLLI(z);
                    }
                }, 100L);
            } else {
                this.Q = false;
                UIExtKt.LJ(this);
                LLLLLIL(!z, this, null);
            }
        }
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        ((SimpleRoundProgress) a(R.id.progress)).setProgress(f);
        getCurrentBlock().updateProgress(f);
        if (!AccountProxyService.userService().isLogin() || FloatViewActiveStatusManager.a.LJJIJL()) {
            if (!AccountProxyService.userService().isLogin() && !GoldBoosterDowngradeImpl.LIZ().isUnLoginActive()) {
                return;
            }
            UIUtils.setViewVisibility(getMNotActivatedView(), 8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0fP4] */
    public ViewOnClickListenerC1129930fOu(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.C = new LinkedHashMap();
        VideoPendantCircleStyle videoPendantCircleStyle = VideoPendantCircleStyle.NORMAL;
        this.G = new C1132700fTN(this);
        ScheduleExtendBlock scheduleExtendBlock = new ScheduleExtendBlock(this);
        this.H = scheduleExtendBlock;
        this.I = new C1138090fc4(this);
        this.f2943J = new InterfaceC1130080fP9(this) { // from class: X.0fP4
            {
                Intrinsics.checkNotNullParameter(this, "videoCountPendant");
            }
        };
        this.K = CollectionsKt__CollectionsKt.arrayListOf(this.G, scheduleExtendBlock);
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "VideoCountPendant_<init>_handler");
        this.M = new C1126410fJE(context);
        FloatStaySide floatStaySide = FloatStaySide.SideLeft;
        Resources.Theme theme = AppContextManager.INSTANCE.getApplicationContext().getTheme();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), getLayoutId(), this, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.v.vid73", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(new ContextThemeWrapper(AppContextManager.INSTANCE.getApplicationContext(), theme)), getLayoutId(), this, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inflate pendant view error, t=");
            sb.append(th);
            ALog.e("VideoCountPendant", StringBuilderCache.release(sb));
        }
        EventBusWrapper.register(this);
        Iterator<InterfaceC1130010fP2> it = this.K.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC1130010fP2 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJJIJL(this.M);
        }
        setMPendantExtendOpenLayout((ConstraintLayout) a(R.id.k2b));
        setMNotActivatedView(a(R.id.n_s));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
        setStaySideAutoXOffset(UIUtils.dip2Px(getContext(), 5.0f) / 1.0f);
        C1136770fZw c1136770fZw = new C1136770fZw(this, this.M);
        this.M.LIZIZ(InterfaceC1132540fT7.class, c1136770fZw);
        c1136770fZw.LIZLLL(this);
        C1138090fc4 c1138090fc4 = this.I;
        C1126410fJE bContext = this.M;
        c1138090fc4.getClass();
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        c1138090fc4.b = bContext;
        bContext.LIZIZ(InterfaceC1134030fVW.class, c1138090fc4);
        C1130030fP4 c1130030fP4 = this.f2943J;
        C1126410fJE bContext2 = this.M;
        c1130030fP4.getClass();
        Intrinsics.checkNotNullParameter(bContext2, "bContext");
        bContext2.LIZIZ(InterfaceC1130080fP9.class, c1130030fP4);
        this.M.LIZIZ(InterfaceC1132550fT8.class, this);
        this.M.LIZIZ(InterfaceC1130070fP8.class, this);
        this.M.LIZIZ(InterfaceC1130060fP7.class, this);
        this.M.LIZIZ(InterfaceC1132500fT3.class, new NewUserBlock(this, this.M));
        if (PendantLayoutClipChildrenOptExp.LIZ()) {
            this.M.LIZIZ(InterfaceC1132560fT9.class, new InterfaceC1132560fT9(this) { // from class: X.0fOz
                public final View a;

                @Override // X.InterfaceC1132560fT9
                public final void LJJIIJ() {
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i3y);
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                    }
                    this.a.requestLayout();
                }

                @Override // X.InterfaceC1132560fT9
                public final void LJJIIZ() {
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.i3y);
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(true);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "pendantView");
                    this.a = this;
                }
            });
        }
        this.M.LIZIZ(InterfaceC1134120fVf.class, new InterfaceC1134120fVf(this) { // from class: X.0fP1
            public final View a;

            @Override // X.InterfaceC1134120fVf
            public final void LJJI() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2f);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }

            @Override // X.InterfaceC1134120fVf
            public final void LJJIFFI() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2f);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "pendantView");
                this.a = this;
            }
        });
        this.M.LIZIZ(InterfaceC1134950fX0.class, new C1136460fZR(this));
        C1126410fJE c1126410fJE = this.M;
        C1136810fa0 c1136810fa0 = new C1136810fa0(this, c1126410fJE);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        c1136810fa0.LIZLLL((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        c1126410fJE.LIZIZ(InterfaceC1132160fSV.class, c1136810fa0);
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public final void LIZLLL(float f, float f2) {
        LLZZZZ(f, f2);
    }

    @Override // X.C1126880fJz, X.InterfaceC1128660fMr
    public final void LLIFFJFJJ(C1129790fOg config, final Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        getCurrentBlock().LLIFFJFJJ(config, new AbstractC303550BoM(animatorListener) { // from class: X.0fP3
            public DelegateAnimatorListener _d_p;

            @Override // X.AbstractC303550BoM
            public final void LIZ() {
            }
        });
    }

    public static void b(ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOu, View v) {
        viewOnClickListenerC1129930fOu.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
        UGAllLinksManager.ID id = UGAllLinksManager.ID.DYLITE_PENDANT;
        uGAllLinksManager.getClass();
        UGAllLinksManager.LJ(id);
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iComplianceBusinessServiceLIZ, "getService(...)");
        boolean z = true;
        if (!iComplianceBusinessServiceLIZ.isGuestMode()) {
            z = false;
        }
        if (z) {
            C779860Ubl.LIZ("VideoCountPendant", "VideoPendant click: in guest mode, showExitGuestModeDialog");
            UGAllLinksManager.LJI(id, "VideoPendant click: in guest mode, showExitGuestModeDialog");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                iComplianceBusinessServiceLIZ.showExitGuestModeDialog(currentActivity);
            }
        } else if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            C779860Ubl.LIZ("VideoCountPendant", "VideoPendant click: isUserAgreePrivacyPolicy=false, click not response");
            UGAllLinksManager.LJI(id, "VideoPendant click: isUserAgreePrivacyPolicy=false, click not response");
        } else {
            View.OnClickListener onClickListener = viewOnClickListenerC1129930fOu.N;
            if (onClickListener != null) {
                onClickListener.onClick(v);
            } else {
                UGAllLinksManager.LJI(id, "VideoPendant clickListener is null");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1129930fOu.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.vid73", "com_ss_android_ugc_pendant_base_view_VideoCountPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1130750fQE
    public final boolean LLLLLIL(boolean z, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.p) {
            Lazy lazy = VideoPendantPosition.LIZ;
            VideoPendantPosition.LIZJ = view.getX();
            VideoPendantPosition.LIZIZ = view.getY();
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null) {
                interfaceC1132230fSc.LLFII();
            }
        }
        return super.LLLLLIL(z, view, motionEvent);
    }

    public final AnimatorSet c(float f, float f2, boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationX", f, f2);
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setInterpolator(C1127020fKD.LIZ());
            objectAnimatorOfFloat2.setInterpolator(C1127020fKD.LIZ());
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setInterpolator(C1127020fKD.LIZIZ());
            objectAnimatorOfFloat2.setInterpolator(C1127020fKD.LIZIZ());
        }
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat2.setDuration(350L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).after(0L);
        return animatorSet;
    }

    @Override // X.C1130750fQE, X.InterfaceC1126510fJO
    public final <T extends AbstractC1130440fPj> T LJJLIIJ(String tag, BlockType blockType, Function2<? super ViewGroup, ? super InterfaceC1136760fZv, ? extends T> function2, boolean z) {
        ViewGroup viewGroup;
        T tInvoke;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(blockType, "blockType");
        int i = C1129800fOh.LIZ[blockType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return (T) this.M.LIZ(tag);
                    }
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k2e);
                } else {
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k1__res_0x7f0a4adc);
                }
            } else {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n_n);
            }
        } else {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.k23);
        }
        if (viewGroup != null && (tInvoke = function2.invoke(this, this.M)) != null) {
            View viewLIZLLL = tInvoke.LIZLLL(viewGroup);
            if (viewLIZLLL != null) {
                if (z) {
                    viewGroup.addView(viewLIZLLL, 0);
                } else {
                    viewGroup.addView(viewLIZLLL);
                }
            }
            if (tInvoke != null) {
                this.M.LIZJ(tag, tInvoke);
            }
        }
        return (T) this.M.LIZ(tag);
    }

    @Override // X.InterfaceC1130730fQC
    public final void LJJIJL(boolean z, boolean z2, final Animator.AnimatorListener animatorListener, float f) {
        AnimatorSet animatorSetC;
        float fDip2Px;
        new AnimatorSet();
        Intrinsics.checkNotNull(PendantFactoryImpl.LJII().LIZIZ(), "null cannot be cast to non-null type com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter");
        if (z) {
            if (z2) {
                animatorSetC = c(f, -(UIUtils.dip2Px(getContext(), C1129950fOw.LIZ()) / 1.0f), false);
            } else {
                setVisibility(8);
                return;
            }
        } else if (z2) {
            if (getRealStayOnRight()) {
                float screenWidth = UIUtils.getScreenWidth(getContext());
                UIExtKt.LJ(this);
                int measuredWidth = getMeasuredWidth();
                if (measuredWidth == 0) {
                    fDip2Px = UIUtils.dip2Px(getContext(), C1129950fOw.LIZ()) / 1.0f;
                } else {
                    fDip2Px = measuredWidth;
                }
                LLZZZZ(screenWidth, VideoPendantPosition.LIZIZ);
                setVisibility(0);
                setAlpha(1.0f);
                animatorSetC = c(screenWidth, screenWidth - fDip2Px, true);
            } else {
                float f2 = -(UIUtils.dip2Px(getContext(), C1129950fOw.LIZ()) / 1.0f);
                LLZZZZ(f2, VideoPendantPosition.LIZIZ);
                setVisibility(0);
                setAlpha(1.0f);
                animatorSetC = c(f2, UIUtils.dip2Px(getContext(), 3.0f), true);
            }
            TimonTransmit.android_animation_Animator_addListener(animatorSetC, new AnimatorListenerAdapter() { // from class: X.0fOx
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LLLILZLLLI(false);
                }
            });
        } else {
            LLZZZZ(VideoPendantPosition.LIZJ, VideoPendantPosition.LIZIZ);
            setVisibility(0);
            setAlpha(1.0f);
            return;
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSetC, new Animator.AnimatorListener() { // from class: X.0fOv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationRepeat(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1132540fT7 interfaceC1132540fT7 = (InterfaceC1132540fT7) this.a.M.query(InterfaceC1132540fT7.class);
                if (interfaceC1132540fT7 != null) {
                    interfaceC1132540fT7.LLJJIJI(1.0f);
                }
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationCancel(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1132540fT7 interfaceC1132540fT7 = (InterfaceC1132540fT7) this.a.M.query(InterfaceC1132540fT7.class);
                if (interfaceC1132540fT7 != null) {
                    interfaceC1132540fT7.LLJJIJI(1.0f);
                }
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationEnd(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1132540fT7 interfaceC1132540fT7 = (InterfaceC1132540fT7) this.a.M.query(InterfaceC1132540fT7.class);
                if (interfaceC1132540fT7 != null) {
                    interfaceC1132540fT7.LLJJIJI(0.0f);
                }
                Animator.AnimatorListener animatorListener2 = animatorListener;
                if (animatorListener2 != null) {
                    animatorListener2.onAnimationStart(animation);
                }
            }
        });
        animatorSetC.start();
    }
}
