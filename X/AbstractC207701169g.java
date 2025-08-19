package X;

import Y.AObjectS0S0400001_42;
import Y.AObjectS166S0100000_29;
import Y.AObjectS179S0100000_42;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS192S0100000_4;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.model.AnchorCardGeckoStatus;
import com.ss.android.ugc.aweme.feed.model.AnchorCardStatus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiAnchorDataWrapper;
import com.ss.android.ugc.aweme.feed.model.TempoEnginStatus;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.PoiBaseAnchor;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTagView;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentElement;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.169g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC207701169g implements AnonymousClass1689<C16A4> {
    public final PoiBaseAnchor<?, ?, ?> a;
    public final C207707169m b;
    public final IEvent c;
    public final AnimatorSet d;
    public boolean e;
    public boolean f;
    public C16A4 g;
    public C16AQ h;
    public final List<Observer<C09BC>> i;

    public abstract void LIZJ();

    public abstract void LJFF(int i);

    public abstract void LJII(List<MinorTag> list);

    public abstract ViewGroup LJIIIZ();

    @Override // X.AnonymousClass1689
    public final void reset() {
    }

    public final void LJIIJ() {
        LJIIIZ().setVisibility(8);
        LJIIIZ().setAlpha(1.0f);
        this.e = false;
        this.d.cancel();
    }

    public final void LIZ() {
        String str;
        C1318760kJT c1318760kJT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear , id: ");
        C16A4 c16a4 = this.g;
        if (c16a4 != null) {
            str = c16a4.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        ALog.d("ExpandView", StringBuilderCache.release(sb));
        VideoItemParams videoItemParams = this.a.c;
        if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            Iterator it = ((ArrayList) this.i).iterator();
            while (it.hasNext()) {
                c1318760kJT.dl1((androidx.lifecycle.Observer) it.next());
            }
            LJIIIZ().setVisibility(8);
            LJIIIZ().setAlpha(1.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJIIIZ());
            this.e = false;
            this.g = null;
            this.d.cancel();
        }
    }

    public final void LJ(AnchorIntentionAction event) {
        List<AnchorIntentionAction> list;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video progress ");
        sb.append(event);
        ALog.d("ExpandView", StringBuilderCache.release(sb));
        C16A4 c16a4 = this.g;
        if (c16a4 != null && (list = c16a4.LIZLLL) != null && list.contains(event)) {
            LIZLLL(300L);
        }
    }

    public final void LIZLLL(long j) {
        String str;
        PoiAnchorDataWrapper poiAnchorDataWrapper;
        TempoEnginStatus tempoEngineStatus;
        AnchorCardStatus cardStatus;
        boolean zJl1;
        if (this.b.a == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id:");
        C16A4 c16a4 = this.g;
        AnchorCardGeckoStatus geckoLoadStatus = null;
        if (c16a4 != null) {
            str = c16a4.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" expendPoiAnchor hasExpanded:");
        sb.append(this.e);
        sb.append(", delayTime = ");
        sb.append(j);
        ALog.d("ExpandView", StringBuilderCache.release(sb));
        C16A4 c16a42 = this.g;
        if (c16a42 == null) {
            this.h = new C16AQ(this, j);
            return;
        }
        if (!this.e && c16a42.LIZIZ) {
            if (j == 0) {
                Aweme aweme = this.b.d;
                if (aweme != null) {
                    poiAnchorDataWrapper = aweme.getPoiAnchorDataWrapper();
                } else {
                    poiAnchorDataWrapper = null;
                }
                int i = 0;
                if (aweme == null || C1489290okW.LIZ(aweme)) {
                    if (poiAnchorDataWrapper != null) {
                        tempoEngineStatus = poiAnchorDataWrapper.getTempoEngineStatus();
                    } else {
                        tempoEngineStatus = null;
                    }
                    if (tempoEngineStatus != TempoEnginStatus.Fail) {
                        if (poiAnchorDataWrapper != null) {
                            cardStatus = poiAnchorDataWrapper.getCardStatus();
                        } else {
                            cardStatus = null;
                        }
                        if (cardStatus != AnchorCardStatus.Fail) {
                            if (poiAnchorDataWrapper != null) {
                                geckoLoadStatus = poiAnchorDataWrapper.getGeckoLoadStatus();
                            }
                            if (geckoLoadStatus != AnchorCardGeckoStatus.Fail && (poiAnchorDataWrapper == null || !poiAnchorDataWrapper.getHasDownGrade())) {
                                return;
                            }
                        }
                    }
                }
                C207707169m c207707169m = this.b;
                if ((c207707169m instanceof PoiViewModel) && ((PoiViewModel) c207707169m).kl1()) {
                    i = 1;
                } else {
                    C207707169m c207707169m2 = this.b;
                    if (c207707169m2 instanceof PoiViewModel) {
                        zJl1 = ((PoiViewModel) c207707169m2).jl1();
                    } else {
                        zJl1 = false;
                    }
                    if (zJl1) {
                        LIZJ();
                    } else {
                        LJIIIZ().setVisibility(0);
                        LJIIIZ().setAlpha(0.0f);
                        this.d.cancel();
                        ViewGroup secondLine = LJIIIZ();
                        Intrinsics.checkNotNullParameter(secondLine, "secondLine");
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) secondLine, 349));
                        valueAnimatorOfFloat.setDuration(200L);
                        valueAnimatorOfFloat.setStartDelay(150L);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(secondLine, 208));
                        valueAnimatorOfFloat2.setDuration(350L);
                        this.d.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        this.d.start();
                    }
                    C207707169m c207707169m3 = this.b;
                    if ((c207707169m3 instanceof PoiViewModel) && ((PoiViewModel) c207707169m3).jl1()) {
                        i = 2;
                    }
                }
                LJFF(i);
                this.e = true;
                return;
            }
            TimonTransmit.android_view_View_postDelayed(LJIIIZ(), new Runnable() { // from class: X.0lB1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(0L);
                }
            }, j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81 */
    @Override // X.AnonymousClass1689
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final void LIZIZ(C16A4 state) {
        boolean z;
        boolean z2;
        boolean z3;
        C1318760kJT c1318760kJT;
        androidx.lifecycle.Observer aObjectS166S0100000_29;
        String str;
        C1318760kJT c1318760kJT2;
        Aweme aweme;
        ?? ValueOf;
        Number numberValueOf;
        int duration;
        Intrinsics.checkNotNullParameter(state, "state");
        if (LJIIIZ().getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.g == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visible:");
        sb.append(z);
        sb.append(", data:");
        sb.append(z2);
        sb.append(", ");
        sb.append(state);
        ALog.d("ExpandView", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.g, state)) {
            return;
        }
        if (this.g == null) {
            LJIIIZ().setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJIIIZ());
        }
        this.g = state;
        if (!C16B0.LJFF(this.c.LIZLLL) && !C16B0.LJ(this.c.LIZLLL)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (state.LIZIZ && !z3 && this.a.e != QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
            LJIIIIZZ(state.LJ);
            VideoItemParams videoItemParams = this.a.c;
            if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                Iterator it = ((ArrayList) this.i).iterator();
                while (it.hasNext()) {
                    c1318760kJT.dl1((androidx.lifecycle.Observer) it.next());
                }
                if (state.LIZIZ) {
                    long j = state.LIZJ;
                    VideoItemParams videoItemParams2 = this.a.c;
                    if (videoItemParams2 != null && (c1318760kJT2 = videoItemParams2.mDataCenter) != null && (aweme = this.b.d) != null) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (C21629519e6.LJJJIL(aweme)) {
                            if (aweme.getMusic() == null) {
                                duration = 0;
                            } else {
                                Music music = aweme.getMusic();
                                Intrinsics.checkNotNull(music);
                                duration = music.getDuration() * 1000;
                            }
                            ValueOf = Integer.valueOf(duration);
                        } else {
                            ValueOf = aweme.duration;
                        }
                        objectRef.element = ValueOf;
                        if (ValueOf != 0) {
                            ValueOf.intValue();
                            if (j >= 0) {
                                if (j > ((Number) objectRef.element).intValue()) {
                                    numberValueOf = Integer.valueOf(((Number) objectRef.element).intValue() - 1);
                                } else if (((Number) objectRef.element).intValue() > 0) {
                                    numberValueOf = Long.valueOf(j);
                                }
                                float fFloatValue = numberValueOf.floatValue();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("video duration:");
                                sb2.append(objectRef.element);
                                sb2.append(", extend time ");
                                sb2.append(j);
                                sb2.append(" and target progress :");
                                sb2.append(fFloatValue);
                                ALog.d("ExpandView", StringBuilderCache.release(sb2));
                                AObjectS0S0400001_42 aObjectS0S0400001_42 = new AObjectS0S0400001_42(objectRef, this, aweme, fFloatValue, c1318760kJT2, 3);
                                ((ArrayList) this.i).add(aObjectS0S0400001_42);
                                c1318760kJT2.al1("video_progress", aObjectS0S0400001_42, false);
                            }
                        }
                    }
                    for (AnchorIntentionAction anchorIntentionAction : state.LIZLLL) {
                        int[] iArr = C16AC.LIZ;
                        int i = iArr[anchorIntentionAction.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                aObjectS166S0100000_29 = new Observer() { // from class: X.03C1
                                    @Override // androidx.lifecycle.Observer
                                    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                                    }
                                };
                            } else {
                                aObjectS166S0100000_29 = new AObjectS179S0100000_42(this, BalanceExecutionNormalLow.ID);
                            }
                        } else {
                            aObjectS166S0100000_29 = new AObjectS166S0100000_29(this, 281);
                        }
                        int i2 = iArr[anchorIntentionAction.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                str = "feed_focus_from_avatar";
                            }
                        } else {
                            str = "video_digg";
                        }
                        ((ArrayList) this.i).add(aObjectS166S0100000_29);
                        c1318760kJT.al1(str, aObjectS166S0100000_29, false);
                    }
                }
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(LJIIIZ());
            LJIIIZ().setVisibility(8);
        }
        C16AQ c16aq = this.h;
        if (c16aq != null) {
            c16aq.run();
        }
        this.h = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [X.0Wk1, android.view.View] */
    public void LJIIIIZZ(List<MinorTag> tags) {
        AbstractC835960Wk3 abstractC835960Wk3;
        boolean z;
        boolean z2;
        Pair pair;
        Pair pairCopy$default;
        Intrinsics.checkNotNullParameter(tags, "tags");
        ViewGroup viewGroupLJIIIZ = LJIIIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroupLJIIIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderSecondLine tags:");
        sb.append(tags.size());
        ALog.d("ExpandView", StringBuilderCache.release(sb));
        if (tags.isEmpty()) {
            viewGroupLJIIIZ.setVisibility(8);
            return;
        }
        PoiVideoSetting.LIZ.getClass();
        if (PoiVideoSetting.LIZIZ()) {
            C207707169m c207707169m = this.b;
            if ((c207707169m instanceof PoiViewModel) && ((PoiViewModel) c207707169m).jl1()) {
                LJII(tags);
            } else {
                final Context context = viewGroupLJIIIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ?? r1 = new FrameLayout(context) { // from class: X.0Wk1
                    public final AttributeSet a;
                    public final int b;
                    public AbstractC835960Wk3 c;
                    public AbstractC835960Wk3 d;
                    public List<MinorTag> e;
                    public final TextPaint f;
                    public View g;
                    public boolean h;
                    public float i;
                    public final String j;

                    public final float getDividerWidth() {
                        return this.i;
                    }

                    public final String getGREY_TAG() {
                        return this.j;
                    }

                    public final AbstractC835960Wk3 getMNextStyle() {
                        return this.d;
                    }

                    public final AbstractC835960Wk3 getMPreStyle() {
                        return this.c;
                    }

                    public final void setDividerWidth(float f) {
                        this.i = f;
                    }

                    public final void setMNextStyle(AbstractC835960Wk3 abstractC835960Wk32) {
                        this.d = abstractC835960Wk32;
                    }

                    public final void setMPreStyle(AbstractC835960Wk3 abstractC835960Wk32) {
                        this.c = abstractC835960Wk32;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a = null;
                        this.b = 0;
                        this.f = new TextPaint();
                        this.j = "gray_tag";
                    }

                    public static int LIZIZ(Integer num) {
                        float fLIZ;
                        if (num != null && num.intValue() > 0) {
                            fLIZ = num.intValue();
                        } else {
                            fLIZ = 11.0f;
                        }
                        if (FeedUiOptAB.LIZJ()) {
                            fLIZ = FeedUiOptAB.LIZ(fLIZ);
                        }
                        return UnitUtils.sp2px(fLIZ);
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.ui.min34", "com_ss_android_ugc_aweme_poi_anchor_common_ui_MinorTagViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:73:0x02ab  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x02b6  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void setData(java.util.List<com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag> r18) {
                        /*
                            Method dump skipped, instructions count: 839
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C835940Wk1.setData(java.util.List):void");
                    }

                    public final int LIZJ(PoiAnchorContentElement poiAnchorContentElement, boolean z3) {
                        String textColor;
                        if (z3) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097);
                        }
                        String textColor2 = null;
                        if (poiAnchorContentElement != null) {
                            textColor = poiAnchorContentElement.getTextColor();
                        } else {
                            textColor = null;
                        }
                        if (TextUtils.isEmpty(textColor)) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097);
                        }
                        if (poiAnchorContentElement != null) {
                            try {
                                textColor2 = poiAnchorContentElement.getTextColor();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.com.ui.min34", "gtecol", "java/lang/Exception", ProfileManager.VERSION);
                                return -1;
                            }
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2);
                    }

                    public static void LIZ(DmtTextView dmtTextView, int i, float f) {
                        dmtTextView.setMaxLines(1);
                        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                        dmtTextView.setGravity(16);
                        dmtTextView.setTextSize(0, f);
                        dmtTextView.setTextColor(i);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0168  */
                    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
                        /*
                            Method dump skipped, instructions count: 863
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C835940Wk1.onLayout(boolean, int, int, int, int):void");
                    }
                };
                r1.setData(tags);
                viewGroupLJIIIZ.addView(r1);
            }
        } else {
            int i = 0;
            AbstractC835960Wk3 abstractC835960Wk32 = null;
            for (Object obj : tags) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MinorTag minorTag = (MinorTag) obj;
                Context context2 = viewGroupLJIIIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                MinorTagView minorTagView = new MinorTagView(context2, null, 0);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                viewGroupLJIIIZ.addView(minorTagView, layoutParams);
                if (i2 < tags.size()) {
                    abstractC835960Wk3 = tags.get(i2).LIZJ;
                } else {
                    abstractC835960Wk3 = null;
                }
                AbstractC835960Wk3 currentStyle = minorTag.LIZJ;
                Intrinsics.checkNotNullParameter(currentStyle, "currentStyle");
                if (currentStyle instanceof C836010Wk8) {
                    Boolean bool = Boolean.FALSE;
                    pair = new Pair(bool, bool);
                } else {
                    if (!(abstractC835960Wk32 instanceof C835980Wk5) && !(abstractC835960Wk32 instanceof C835970Wk4)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!(abstractC835960Wk3 instanceof C835980Wk5) && !(abstractC835960Wk3 instanceof C835970Wk4)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    pair = new Pair(Boolean.valueOf(z), Boolean.valueOf(z2));
                }
                if (i2 == tags.size()) {
                    pairCopy$default = Pair.copy$default(pair, null, Boolean.FALSE, 1, null);
                } else {
                    pairCopy$default = pair;
                }
                if (!((Boolean) pair.getFirst()).booleanValue() && i != 0) {
                    layoutParams.setMarginStart(C08SH.LIZ(4));
                }
                minorTagView.LIZ(minorTag, ((Boolean) pairCopy$default.getSecond()).booleanValue());
                abstractC835960Wk32 = minorTag.LIZJ;
                i = i2;
            }
        }
        viewGroupLJIIIZ.requestLayout();
    }

    public AbstractC207701169g(PoiBaseAnchor<?, ?, ?> anchor, C207707169m vm, IEvent et) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = anchor;
        this.b = vm;
        this.c = et;
        this.d = new AnimatorSet();
        this.i = new ArrayList();
    }
}
