package com.bytedance.android.live.broadcast.preview.container;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PaidLiveTryDurationSelectView extends ConstraintLayout {
    public boolean a;
    public final Lazy b;
    public final Lazy c;
    public int d;

    public final int getCurrentSelectDuration() {
        return this.d;
    }

    private final int getInitCheckDuration() {
        return ((Number) this.c.getValue()).intValue();
    }

    public final List<Integer> getDurationItemList() {
        return (List) this.b.getValue();
    }

    public final void setPanelEnable(boolean z) {
        float f;
        this.a = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        setAlpha(f);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.a) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.con.PaidLiveTryDurationSelectView", "com_bytedance_android_live_broadcast_preview_container_PaidLiveTryDurationSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.con.PaidLiveTryDurationSelectView", "com_bytedance_android_live_broadcast_preview_container_PaidLiveTryDurationSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(RadioButton radioButton, Integer num) {
        String strRelease;
        if (num != null) {
            num.intValue();
            int iIntValue = num.intValue();
            if (iIntValue < 60) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iIntValue);
                sb.append((char) 31186);
                strRelease = StringBuilderCache.release(sb);
            } else {
                int i = iIntValue / 60;
                int i2 = iIntValue % 60;
                if (i2 == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i);
                    sb2.append("分钟");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(i);
                    sb3.append("分钟");
                    sb3.append(i2);
                    sb3.append((char) 31186);
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
            radioButton.setText(strRelease);
            radioButton.setTag(num);
            if (num.intValue() == getInitCheckDuration()) {
                radioButton.setChecked(true);
                this.d = num.intValue();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidLiveTryDurationSelectView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = LazyKt__LazyJVMKt.lazy((PaidLiveTryDurationSelectView$durationItemList$2) new Function0<List<? extends Integer>>() { // from class: com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView$durationItemList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<? extends Integer> invoke() {
                List<? extends Integer> value = new SettingKey<List<? extends Integer>>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PAID_LIVE_SELECT_TRY_DURATION
                    {
                        new TypeToken<List<? extends Integer>>() { // from class: X.01jq
                        }.getType();
                        CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{30, 60, 180, 300});
                    }
                }.getValue();
                if (value.size() != 4) {
                    if (value.size() > 4) {
                        return value.subList(0, 4);
                    }
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{30, 60, 180, 300});
                }
                return value;
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS527S0200000_2(context, this, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e87, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gog);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.goa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        List<Integer> durationItemList = getDurationItemList();
        Intrinsics.checkNotNullExpressionValue(durationItemList, "<get-durationItemList>(...)");
        D1((RadioButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (Integer) CollectionsKt___CollectionsKt.getOrNull(durationItemList, 0));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gob);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        List<Integer> durationItemList2 = getDurationItemList();
        Intrinsics.checkNotNullExpressionValue(durationItemList2, "<get-durationItemList>(...)");
        D1((RadioButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (Integer) CollectionsKt___CollectionsKt.getOrNull(durationItemList2, 1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.goc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        List<Integer> durationItemList3 = getDurationItemList();
        Intrinsics.checkNotNullExpressionValue(durationItemList3, "<get-durationItemList>(...)");
        D1((RadioButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (Integer) CollectionsKt___CollectionsKt.getOrNull(durationItemList3, 2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.god);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        List<Integer> durationItemList4 = getDurationItemList();
        Intrinsics.checkNotNullExpressionValue(durationItemList4, "<get-durationItemList>(...)");
        D1((RadioButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (Integer) CollectionsKt___CollectionsKt.getOrNull(durationItemList4, 3));
        ((RadioGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.05gf
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                if (radioGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(radioGroup, i2)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getTag() instanceof Integer)) {
                    Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                    this.LIZ.d = ((Integer) tag).intValue();
                }
            }
        });
    }
}
