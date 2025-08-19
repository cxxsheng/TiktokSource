package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.feed.ScoreModule;
import com.ss.android.ugc.aweme.poi.widget.PoiScoreIconView;
import com.ss.android.ugc.aweme.poi.widget.PoiScoreNumberView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0zPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899260zPl extends FrameLayout {
    public Map<Integer, View> a;
    public PoiBundle b;
    public boolean c;
    public boolean d;
    public boolean e;
    public ScoreModule f;
    public boolean g;
    public boolean h;

    private final boolean getLocalAnimationStatus() {
        return Intrinsics.areEqual(Keva.getRepo("poi_repo").getString("keva_key_poi_ugc_score_animation_status", GeckoXAdapter.INVALID_BUCKET_ID), ProfileManager.VERSION);
    }

    public final void LIZJ() {
        String brandSchema;
        ScoreModule scoreModule = this.f;
        if (scoreModule != null && (brandSchema = scoreModule.getBrandSchema()) != null && brandSchema.length() != 0) {
            SmartRouter.buildRoute(getContext(), scoreModule.getBrandSchema()).open();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((SmartImageView) LIZ(R.id.nsq)).setAttached(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((SmartImageView) LIZ(R.id.nsq)).setAttached(false);
    }

    public final void LJII() {
        if (this.c) {
            return;
        }
        this.c = true;
        LIZ(R.id.pun).setAlpha(1.0f);
        ((SmartImageView) LIZ(R.id.nsq)).setUserVisibleHint(true);
        LJIIIZ();
    }

    public final void LJI() {
        String str;
        String scoreValue;
        if (this.d) {
            return;
        }
        this.d = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.b;
        HashMap<String, String> map = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str);
        ScoreModule scoreModule = this.f;
        if (scoreModule != null) {
            scoreValue = scoreModule.getScoreValue();
        } else {
            scoreValue = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_score", scoreValue);
        PoiBundle poiBundle2 = this.b;
        if (poiBundle2 != null) {
            map = poiBundle2.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_poi_score_module", mapBuilder);
    }

    public final void LJIIIIZZ() {
        ((PoiScoreNumberView) LIZ(R.id.pup)).LIZLLL();
        ((PoiScoreNumberView) LIZ(R.id.puq)).LIZLLL();
        PoiScoreIconView poiScoreIconView = (PoiScoreIconView) LIZ(R.id.pun);
        if (poiScoreIconView.i && poiScoreIconView.g.get()) {
            int childCount = poiScoreIconView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiScoreIconView, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    Animation animation = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.clearAnimation();
                }
            }
        }
    }

    public final void LJIIIZ() {
        boolean z;
        boolean z2;
        ScoreModule scoreModule;
        if (this.g) {
            return;
        }
        boolean z3 = false;
        if (!this.e && (scoreModule = this.f) != null && scoreModule.getLeftPlaceholderImg() != null) {
            z = false;
        } else {
            z = true;
        }
        if (!((PoiScoreIconView) LIZ(R.id.pun)).g.get() && ((PoiScoreIconView) LIZ(R.id.pun)).i) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && z2 && this.c) {
            this.g = true;
            ((SmartImageView) LIZ(R.id.nsq)).startAnimation();
            Integer size = ((PoiScoreNumberView) LIZ(R.id.pup)).getSize();
            if (size != null) {
                int iIntValue = size.intValue();
                final PoiScoreNumberView poiScoreNumberView = (PoiScoreNumberView) LIZ(R.id.pup);
                final int i = iIntValue - 1;
                if (poiScoreNumberView.a == null) {
                    poiScoreNumberView.LIZ();
                    TimonTransmit.android_view_View_post(poiScoreNumberView, new Runnable() { // from class: X.0O2u
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            poiScoreNumberView.LIZIZ(0);
                            poiScoreNumberView.LIZJ(i);
                        }
                    });
                } else {
                    poiScoreNumberView.LIZIZ(0);
                    poiScoreNumberView.LIZJ(i);
                }
            }
            Integer size2 = ((PoiScoreNumberView) LIZ(R.id.puq)).getSize();
            if (size2 != null) {
                int iIntValue2 = size2.intValue();
                final PoiScoreNumberView poiScoreNumberView2 = (PoiScoreNumberView) LIZ(R.id.puq);
                final int i2 = iIntValue2 - 1;
                if (poiScoreNumberView2.a == null) {
                    poiScoreNumberView2.LIZ();
                    TimonTransmit.android_view_View_post(poiScoreNumberView2, new Runnable() { // from class: X.0O2u
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            poiScoreNumberView2.LIZIZ(0);
                            poiScoreNumberView2.LIZJ(i2);
                        }
                    });
                } else {
                    poiScoreNumberView2.LIZIZ(0);
                    poiScoreNumberView2.LIZJ(i2);
                }
            }
            PoiScoreIconView poiScoreIconView = (PoiScoreIconView) LIZ(R.id.pun);
            if (poiScoreIconView.i && poiScoreIconView.g.get()) {
                int childCount = poiScoreIconView.getChildCount();
                int i3 = 0;
                while (i3 < childCount) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(poiScoreIconView, i3);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag() != PoiScoreIconView.Icon.NONE) {
                        AnimationSet animationSet = new AnimationSet(z3);
                        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                        scaleAnimation.setDuration(800L);
                        scaleAnimation.setInterpolator(new OvershootInterpolator());
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation.setDuration(200L);
                        alphaAnimation.setInterpolator(new InterpolatorC291820BPd(0.4f, 0.0f, 0.2f, 1.0f));
                        animationSet.addAnimation(scaleAnimation);
                        animationSet.addAnimation(alphaAnimation);
                        animationSet.setStartOffset(i3 * 100);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.startAnimation(animationSet);
                    }
                    i3++;
                    z3 = false;
                }
            }
            setLocalAnimationStatus(true);
        }
    }

    private final void setLocalAnimationStatus(boolean z) {
        String str;
        Keva repo = Keva.getRepo("poi_repo");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        repo.storeString("keva_key_poi_ugc_score_animation_status", str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1899260zPl(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(context, R.layout.__res_0x7f0d29c3, this);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060226));
        this.g = getLocalAnimationStatus();
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LJ(String str) {
        String str2;
        String scoreValue;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.b;
        HashMap<String, String> map = null;
        if (poiBundle != null) {
            str2 = poiBundle.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        ScoreModule scoreModule = this.f;
        if (scoreModule != null) {
            scoreValue = scoreModule.getScoreValue();
        } else {
            scoreValue = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_score", scoreValue);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        PoiBundle poiBundle2 = this.b;
        if (poiBundle2 != null) {
            map = poiBundle2.ugcMobParams;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_poi_score_module", mapBuilder);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.ui.poi206", "com_ss_android_ugc_aweme_poi_ugc_ui_PoiUgcScoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(String str) {
        String str2;
        String scoreValue;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        PoiBundle poiBundle = this.b;
        String str3 = null;
        if (poiBundle != null) {
            str2 = poiBundle.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        ScoreModule scoreModule = this.f;
        if (scoreModule != null) {
            scoreValue = scoreModule.getScoreValue();
        } else {
            scoreValue = null;
        }
        eventMapBuilderNewBuilder.appendParam("score", scoreValue);
        eventMapBuilderNewBuilder.appendParam("click_area", str);
        eventMapBuilderNewBuilder.appendParam("is_has_score", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("is_has_comment", ProfileManager.VERSION);
        PoiBundle poiBundle2 = this.b;
        if (poiBundle2 != null) {
            map = poiBundle2.ugcMobParams;
        } else {
            map = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        PoiBundle poiBundle3 = this.b;
        if (poiBundle3 != null && (map2 = poiBundle3.ugcMobParams) != null) {
            str3 = map2.get("poi_enter_method_v2");
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_method", str3);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("click_poi_evaluate_score", mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01aa A[PHI: r10
      0x01aa: PHI (r10v8 float) = (r10v5 float), (r10v9 float) binds: [B:68:0x024a, B:59:0x01a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.poi.model.feed.ScoreModule r26) {
        /*
            Method dump skipped, instructions count: 1764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1899260zPl.LIZIZ(com.ss.android.ugc.aweme.poi.model.feed.ScoreModule):void");
    }

    public final void LIZLLL(PoiBundle poiBundle, C1899290zPo c1899290zPo, boolean z) {
        this.b = poiBundle;
        this.h = z;
        int[] iArr = c1899290zPo.LIZ;
        if (iArr == null) {
            iArr = new int[]{0, 0, 0, 0};
        }
        int[] iArr2 = c1899290zPo.LIZIZ;
        if (iArr2 == null) {
            iArr2 = new int[]{16, 8, 16, 16};
        }
        View viewLIZ = LIZ(R.id.nsp);
        if (viewLIZ != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            if (z) {
                layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr2[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr2[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr2[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr2[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr2[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArr2[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), getPaddingBottom());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
        }
        if (z) {
            View viewLIZ2 = LIZ(R.id.nsp);
            if (viewLIZ2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS40S0100000_2(this, 3409));
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 3410));
        }
        Integer num = c1899290zPo.LIZJ;
        if (num != null) {
            setBackgroundColor(num.intValue());
        }
    }
}
