package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot.MiniAppHotAtmosphereView;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfSupplementInfoContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.explaincard.MiniAppExplainCard;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ExplainCardSupplementInfo;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ShelfCardAtmosphereSyncData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0oKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473360oKp<T> extends LinearLayout implements InterfaceC1473390oKs<T>, InterfaceC1473470oL0 {
    public static final /* synthetic */ int j = 0;
    public final OpenPlatformContext a;
    public final InterfaceC1473390oKs<T> b;
    public final MiniAppHotAtmosphereView c;
    public final boolean d;
    public boolean e;
    public long f;
    public final RunnableC1473420oKv g;
    public long h;
    public ExplainCardSupplementInfo i;

    @Override // X.InterfaceC1473390oKs
    public View getExplainCardView() {
        return this.b.getExplainCardView();
    }

    @Override // X.InterfaceC1473390oKs
    public Function0<Unit> getOnBtnClickBlock() {
        return this.b.getOnBtnClickBlock();
    }

    @Override // X.InterfaceC1473390oKs
    public Function0<Unit> getOnClickBlock() {
        return this.b.getOnClickBlock();
    }

    @Override // X.InterfaceC1473390oKs
    public Function0<Unit> getOnCloseBlock() {
        return this.b.getOnCloseBlock();
    }

    @Override // X.InterfaceC1473390oKs
    public void setData(T t2) {
        this.b.setData(t2);
    }

    @Override // X.InterfaceC1473390oKs
    public void setOnBtnClickBlock(Function0<Unit> function0) {
        this.b.setOnBtnClickBlock(function0);
    }

    @Override // X.InterfaceC1473390oKs
    public void setOnClickBlock(Function0<Unit> function0) {
        this.b.setOnClickBlock(function0);
    }

    @Override // X.InterfaceC1473390oKs
    public void setOnCloseBlock(Function0<Unit> function0) {
        this.b.setOnCloseBlock(function0);
    }

    public ExplainCardSupplementInfo getCurrentSupplementInfo() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJ(false);
    }

    public ShelfCardAtmosphereSyncData getCurrentHotAtmosphereData() {
        MiniAppHotAtmosphereView miniAppHotAtmosphereView = this.c;
        if (miniAppHotAtmosphereView.n) {
            return miniAppHotAtmosphereView.getCurrentItem();
        }
        return null;
    }

    public final void LIZLLL() {
        String str;
        long j2;
        if (getCurrentSupplementInfo() != null) {
            AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) this.a.LIZIZ(AudienceMiniAppAppLogContextService.class);
            ExplainCardSupplementInfo currentSupplementInfo = getCurrentSupplementInfo();
            if (currentSupplementInfo == null || (str = currentSupplementInfo.a) == null) {
                str = "";
            }
            ExplainCardSupplementInfo currentSupplementInfo2 = getCurrentSupplementInfo();
            if (currentSupplementInfo2 != null) {
                j2 = currentSupplementInfo2.d;
            } else {
                j2 = 0;
            }
            audienceMiniAppAppLogContextService.reportSupplementInfoVisibilityChanged(false, str, j2);
        }
    }

    public final void LJFF() {
        long cardId;
        if (!this.d) {
            return;
        }
        C268930AZc.LIZJ("AudienceExplainCard", "show hot atmosphere");
        this.e = true;
        AbstractC1461890o2K.d.getClass();
        ShelfCardInfo shelfCardInfoLIZ = C1469960oFL.LIZ(C1461940o2P.LIZIZ());
        if (shelfCardInfoLIZ != null) {
            cardId = shelfCardInfoLIZ.getCardId();
        } else {
            cardId = 0;
        }
        if (this.c.o.isEmpty()) {
            ShelfCardAtmosphereSyncData shelfCardAtmosphereSyncData = (ShelfCardAtmosphereSyncData) ((LinkedHashMap) ((AudienceShelfSupplementInfoContextService) this.a.LIZIZ(AudienceShelfSupplementInfoContextService.class)).a).get(Long.valueOf(cardId));
            if (shelfCardAtmosphereSyncData != null) {
                setHotAtmosphereData(shelfCardAtmosphereSyncData);
            } else {
                return;
            }
        }
        this.h = cardId;
        MiniAppHotAtmosphereView miniAppHotAtmosphereView = this.c;
        if (!miniAppHotAtmosphereView.n) {
            miniAppHotAtmosphereView.animate().cancel();
            miniAppHotAtmosphereView.n = true;
            miniAppHotAtmosphereView.setAlpha(1.0f);
            miniAppHotAtmosphereView.setVisibility(0);
            if (!miniAppHotAtmosphereView.o.isEmpty()) {
                miniAppHotAtmosphereView.LIZJ();
            }
            InterfaceC1473470oL0 interfaceC1473470oL0 = miniAppHotAtmosphereView.r;
            if (interfaceC1473470oL0 != null) {
                interfaceC1473470oL0.LIZIZ(miniAppHotAtmosphereView.p);
            }
            miniAppHotAtmosphereView.f = 0.0f;
            TimonTransmit.android_view_View_removeCallbacks(miniAppHotAtmosphereView, miniAppHotAtmosphereView.h);
            TimonTransmit.android_view_View_post(miniAppHotAtmosphereView, miniAppHotAtmosphereView.h);
        }
        if (this.f != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch hide hot atmosphere runnable, duration: ");
            sb.append(this.f);
            C268930AZc.LIZJ("AudienceExplainCard", StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_removeCallbacks(this, this.g);
            TimonTransmit.android_view_View_postDelayed(this, this.g, this.f * 1000);
        }
    }

    @Override // X.InterfaceC1473470oL0
    public final void LIZ(ShelfCardAtmosphereSyncData shelfCardAtmosphereSyncData) {
        long jLIZIZ;
        AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) this.a.LIZIZ(AudienceMiniAppAppLogContextService.class);
        if (shelfCardAtmosphereSyncData != null) {
            jLIZIZ = shelfCardAtmosphereSyncData.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        audienceMiniAppAppLogContextService.reportHotAtmosphereVisibilityChanged(false, "hot_sale", jLIZIZ);
    }

    @Override // X.InterfaceC1473470oL0
    public final void LIZIZ(ShelfCardAtmosphereSyncData shelfCardAtmosphereSyncData) {
        long jLIZIZ;
        AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) this.a.LIZIZ(AudienceMiniAppAppLogContextService.class);
        if (shelfCardAtmosphereSyncData != null) {
            jLIZIZ = shelfCardAtmosphereSyncData.LIZIZ();
        } else {
            jLIZIZ = 0;
        }
        audienceMiniAppAppLogContextService.reportHotAtmosphereVisibilityChanged(true, "hot_sale", jLIZIZ);
    }

    public final void LJ(boolean z) {
        if (!this.d) {
            return;
        }
        C268930AZc.LIZJ("AudienceExplainCard", "reset hot atmosphere status");
        LIZJ(z);
        MiniAppHotAtmosphereView miniAppHotAtmosphereView = this.c;
        miniAppHotAtmosphereView.o.clear();
        miniAppHotAtmosphereView.p = null;
        miniAppHotAtmosphereView.q = null;
        miniAppHotAtmosphereView.animate().cancel();
        Animator animator = miniAppHotAtmosphereView.e;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = miniAppHotAtmosphereView.g;
        if (animator2 != null) {
            animator2.cancel();
        }
        TimonTransmit.android_view_View_removeCallbacks(miniAppHotAtmosphereView, miniAppHotAtmosphereView.h);
        this.h = -1L;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.exp17.AudienceMiniAppExplainCard", "com_bytedance_android_live_openplatform_impl_miniappaudience_explaincard_AudienceMiniAppExplainCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1473390oKs
    public void setSupplementInfo(ExplainCardSupplementInfo explainCardSupplementInfo) {
        ExplainCardSupplementInfo currentSupplementInfo = getCurrentSupplementInfo();
        if (currentSupplementInfo == null) {
            if (explainCardSupplementInfo != null) {
                AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) this.a.LIZIZ(AudienceMiniAppAppLogContextService.class);
                String str = explainCardSupplementInfo.a;
                if (str == null) {
                    str = "";
                }
                audienceMiniAppAppLogContextService.reportSupplementInfoVisibilityChanged(true, str, explainCardSupplementInfo.d);
            }
        } else if (explainCardSupplementInfo == null || !Intrinsics.areEqual(currentSupplementInfo.a, explainCardSupplementInfo.a)) {
            LIZLLL();
        }
        this.i = explainCardSupplementInfo;
        this.b.setSupplementInfo(explainCardSupplementInfo);
    }

    public final void LIZJ(boolean z) {
        C268930AZc.LIZJ("AudienceExplainCard", "hide hot atmosphere");
        this.e = false;
        final MiniAppHotAtmosphereView miniAppHotAtmosphereView = this.c;
        if (miniAppHotAtmosphereView.n) {
            miniAppHotAtmosphereView.n = false;
            Animator animator = miniAppHotAtmosphereView.e;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = miniAppHotAtmosphereView.g;
            if (animator2 != null) {
                animator2.cancel();
            }
            TimonTransmit.android_view_View_removeCallbacks(miniAppHotAtmosphereView, miniAppHotAtmosphereView.h);
            InterfaceC1473470oL0 interfaceC1473470oL0 = miniAppHotAtmosphereView.r;
            if (interfaceC1473470oL0 != null) {
                interfaceC1473470oL0.LIZ(miniAppHotAtmosphereView.p);
            }
            if (z) {
                miniAppHotAtmosphereView.setAlpha(1.0f);
                miniAppHotAtmosphereView.animate().alpha(0.0f).setDuration(120L).setListener(new AnimatorListenerAdapter() { // from class: X.0lHg
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        miniAppHotAtmosphereView.setAlpha(1.0f);
                        miniAppHotAtmosphereView.setVisibility(4);
                    }
                }).start();
            } else {
                miniAppHotAtmosphereView.setAlpha(1.0f);
                miniAppHotAtmosphereView.setVisibility(4);
            }
        }
        this.f = -1L;
        TimonTransmit.android_view_View_removeCallbacks(this, this.g);
    }

    public void setHotAtmosphereData(ShelfCardAtmosphereSyncData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.d) {
            return;
        }
        if (this.h == item.getCardId() && !this.c.n) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("already shown hot atmosphere, intercept repeat show, cardId: ");
            sb.append(this.h);
            C268930AZc.LIZJ("AudienceExplainCard", StringBuilderCache.release(sb));
            return;
        }
        C268930AZc.LIZJ("AudienceExplainCard", "do set hot atmosphere data");
        long jLongValue = -1;
        if (this.f == -1) {
            Long lValueOf = Long.valueOf(item.getDuration());
            if (lValueOf.longValue() > 0) {
                jLongValue = lValueOf.longValue();
            }
            this.f = jLongValue;
        }
        this.c.setHotAtmosphereData(item);
        if (this.e && !this.c.n) {
            LJFF();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0oKv] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.041y, android.view.View, android.widget.TextView] */
    public C1473360oKp(OpenPlatformContext openPlatformContext, MiniAppExplainCard explainCard, MiniAppHotAtmosphereView hotAtmosphere) {
        boolean z;
        super(openPlatformContext.b);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(explainCard, "explainCard");
        Intrinsics.checkNotNullParameter(hotAtmosphere, "hotAtmosphere");
        this.a = openPlatformContext;
        this.b = explainCard;
        this.c = hotAtmosphere;
        this.f = -1L;
        this.g = new Runnable(this) { // from class: X.0oKv
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1473360oKp<Object> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ(true);
            }
        };
        this.h = -1L;
        setOrientation(1);
        C1470440oG7 value = C1470590oGM.LIZ.getValue();
        if (value != null && value.LJIJJLI()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C268930AZc.LIZJ("AudienceExplainCard", "support hot atmosphere show, do init");
            this.d = true;
            hotAtmosphere.setVisibility(4);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            marginLayoutParams.bottomMargin = (int) C06SV.LIZ(getContext(), 11.0f);
            addView(hotAtmosphere, marginLayoutParams);
            if (hotAtmosphere.getChildCount() == 0) {
                hotAtmosphere.setPadding(0, 0, (int) hotAtmosphere.LIZ(8.0f), 0);
                int iLIZ = (int) hotAtmosphere.LIZ(24.0f);
                LinearLayout linearLayout = new LinearLayout(hotAtmosphere.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(80);
                SimpleDraweeView simpleDraweeView = new SimpleDraweeView(linearLayout.getContext());
                hotAtmosphere.a = simpleDraweeView;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new LinearLayout.LayoutParams((int) hotAtmosphere.LIZ(53.0f), iLIZ));
                simpleDraweeView.getHierarchy().setFadeDuration(0);
                linearLayout.addView(simpleDraweeView);
                FrameLayout frameLayout = new FrameLayout(linearLayout.getContext());
                hotAtmosphere.c = frameLayout;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new LinearLayout.LayoutParams(-1, iLIZ));
                frameLayout.setPadding((int) hotAtmosphere.LIZ(2.0f), 0, 0, 0);
                final Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ?? r2 = new TextView(context) { // from class: X.041y
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // android.widget.TextView, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min8.exp17.atm.hot43.ItalicTextView", "com_bytedance_android_live_openplatform_impl_miniappaudience_explaincard_atmosphere_hot_ItalicTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // android.widget.TextView, android.view.View
                    public final void onMeasure(int i, int i2) {
                        super.onMeasure(i, i2);
                        setMeasuredDimension(getMeasuredWidth() + ((int) C1752906my.LIZ(getContext(), 3.0f)), getMeasuredHeight());
                    }
                };
                hotAtmosphere.d = r2;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r2, layoutParams);
                r2.setIncludeFontPadding(false);
                r2.setTypeface(null, 1);
                r2.setTextColor(-1);
                frameLayout.addView(r2);
                linearLayout.addView(frameLayout);
                hotAtmosphere.addView(linearLayout);
            }
            hotAtmosphere.setMaxWidth(UtilityKotlinExtentionsKt.LJIIJ(112));
            hotAtmosphere.setCallback(this);
        }
        explainCard.getExplainCardView();
        addView(explainCard, new ViewGroup.LayoutParams(-2, -2));
    }
}
