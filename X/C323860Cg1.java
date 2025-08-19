package X;

import X.C284510Ayk;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonElement;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonMeta;
import com.bytedance.android.shopping.anchorv4.bottom.BottomButtonVO;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityTime;
import com.bytedance.android.shopping.anchorv4.voavhs.baseinfo.ActivityVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Cg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323860Cg1 extends LinearLayout implements ActionHubAccessor, SecKillCountDownTimer.CountDownTimerListener {
    public InterfaceC319430CXi a;
    public final String b;
    public BottomButtonElement c;
    public AnchorV4VM d;
    public boolean e;
    public final Lazy f;

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return this.c;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    private final C284510Ayk getCustomSubTitleView() {
        return (C284510Ayk) this.f.getValue();
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        BottomButtonElement bottomButtonElement = this.c;
        if (bottomButtonElement != null) {
            return bottomButtonElement.getAction();
        }
        return null;
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        AnchorV4VM anchorV4VM = this.d;
        if (anchorV4VM != null) {
            anchorV4VM.Zl1(false);
        }
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        LIZIZ(j);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.dispatchTouchEvent(ev);
        return true;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.BottomButtonElementView", "com_bytedance_android_shopping_anchorv4_bottom_BottomButtonElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(long j) {
        String countDownTemplate;
        TextElement content;
        TextElement textElementCopy;
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UICountDown countDown = companion.getCountDown(context, j, this.e);
        BottomButtonElement bottomButtonElement = this.c;
        if (bottomButtonElement != null && (countDownTemplate = bottomButtonElement.getCountDownTemplate()) != null && StringsKt__StringsKt.contains$default((CharSequence) countDownTemplate, (CharSequence) "%s", false, 2, (Object) null)) {
            String str = String.format(countDownTemplate, Arrays.copyOf(new Object[]{countDown.getDetailString()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            C284510Ayk customSubTitleView = getCustomSubTitleView();
            customSubTitleView.getClass();
            TextWithOneIconElement descriptionVO = customSubTitleView.getDescriptionVO();
            if (descriptionVO != null && (content = descriptionVO.getContent()) != null && (textElementCopy = content.copy(content.action, content.fontStyle, str, content.link, content.highlights, content.statusId, content.states, content.tag, content.textGravity, content.truncate)) != null) {
                customSubTitleView.getTextElementView().LJIJJ(textElementCopy);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323860Cg1(final Context context, String str) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        this.b = str;
        this.f = LazyKt__LazyJVMKt.lazy(new Function0<C284510Ayk>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.BottomButtonElementView$customSubTitleView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [X.0Ayk] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C284510Ayk invoke() {
                return new TextWithOneIconElementView(context, this.b) { // from class: X.0Ayk
                    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.BottomCustomTextWithOneIconElementView", "com_bytedance_android_shopping_anchorv4_bottom_BottomCustomTextWithOneIconElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null, 0, null, str);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }
                };
            }
        });
        setOrientation(1);
        setGravity(17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void LIZ(BottomButtonElement bottomButtonElement, BottomButtonVO bottomButtonVO, AnchorV4VM anchorV4VM) {
        boolean z;
        BottomButtonMeta bottomButtonMetaValue;
        Long lValueOf;
        ActivityTime activityTime;
        ActivityTime activityTime2;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = bottomButtonElement;
        this.d = anchorV4VM;
        if (bottomButtonElement == null) {
            setVisibility(8);
            return;
        }
        Long intervalTime = bottomButtonElement.getIntervalTime();
        if (intervalTime != null && intervalTime.longValue() == 100) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        ExtensionsKt.LJIIIZ(this, bottomButtonElement.getBackground());
        TextWithOneIconElement mainTitle = bottomButtonElement.getMainTitle();
        Long lValueOf2 = 0;
        lValueOf2 = 0;
        if (mainTitle != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TextWithOneIconElementView textWithOneIconElementView = new TextWithOneIconElementView(context, lValueOf2, this.b, 14);
            TextWithOneIconElementView.LIZ(textWithOneIconElementView, mainTitle, null, false, null, 14);
            addView(textWithOneIconElementView);
        }
        TextWithOneIconElement subTitle = bottomButtonElement.getSubTitle();
        if (subTitle != null) {
            if (bottomButtonElement.getDisplayAsCountDown()) {
                C284510Ayk customSubTitleView = getCustomSubTitleView();
                customSubTitleView.getClass();
                customSubTitleView.b = "monospace";
                TextElementView textElementView = customSubTitleView.getTextElementView();
                textElementView.getClass();
                textElementView.b = "monospace";
            }
            C284510Ayk customSubTitleView2 = getCustomSubTitleView();
            TextWithOneIconElementView.LIZ(customSubTitleView2, subTitle, null, false, null, 14);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            marginLayoutParams.topMargin = C357840Dtj.LIZIZ(2);
            addView(customSubTitleView2, marginLayoutParams);
            if (bottomButtonElement.getDisplayAsCountDown()) {
                ActivityVO activityVOTl1 = anchorV4VM.Tl1(null);
                if (activityVOTl1 != null && (activityTime2 = activityVOTl1.getActivityTime()) != null) {
                    lValueOf = Long.valueOf(activityTime2.getEndTime());
                } else {
                    lValueOf = null;
                }
                ActivityVO activityVOTl12 = anchorV4VM.Tl1(null);
                if (activityVOTl12 != null && (activityTime = activityVOTl12.getActivityTime()) != null) {
                    lValueOf2 = Long.valueOf(activityTime.getServerTime());
                }
                if (lValueOf != null && lValueOf.longValue() > 0 && lValueOf2 != 0 && lValueOf2.longValue() > 0) {
                    LIZIZ((lValueOf.longValue() - (System.currentTimeMillis() / 1000)) * 1000);
                }
            }
        }
        ActionHubAccessor.DefaultImpls.LIZ(this, this, bottomButtonElement.getAction());
        if (bottomButtonElement.getDisplayAsCountDown() || (bottomButtonVO != null && (bottomButtonMetaValue = bottomButtonVO.getBottomButtonMetaValue()) != null && bottomButtonMetaValue.getAppointMeta() != null)) {
            anchorV4VM.Hl1(this);
        }
    }
}
