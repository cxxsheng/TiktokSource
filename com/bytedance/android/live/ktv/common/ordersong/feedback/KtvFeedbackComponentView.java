package com.bytedance.android.live.ktv.common.ordersong.feedback;

import X.C05F3;
import X.C0XNL;
import X.C1621630sBy;
import X.C668970Q5s;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes8.dex */
public final class KtvFeedbackComponentView extends FrameLayout {
    public Map<Integer, View> a;
    public final boolean b;
    public Function3<? super Boolean, ? super String, ? super Integer, Unit> c;

    public final Function3<Boolean, String, Integer, Unit> getOnIssueSelectListener() {
        return this.c;
    }

    public final List<String> getSelectedSet() {
        TextView textView;
        ArrayList arrayList = new ArrayList();
        for (View view : UtilityKotlinExtentionsKt.LJII((ViewGroup) LIZ(R.id.iln))) {
            if (view.isSelected()) {
                CharSequence text = null;
                if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                    text = textView.getText();
                }
                arrayList.add(String.valueOf(text));
            }
        }
        return arrayList;
    }

    public final void setOnIssueSelectListener(Function3<? super Boolean, ? super String, ? super Integer, Unit> function3) {
        this.c = function3;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ordersong.fee2.KtvFeedbackComponentView", "com_bytedance_android_live_ktv_common_ordersong_feedback_KtvFeedbackComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<String> issues) {
        Intrinsics.checkNotNullParameter(issues, "issues");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LIZ(R.id.iln));
        final int i = 0;
        final int i2 = 0;
        for (Object obj : issues) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final String str = (String) obj;
            ViewGroup viewGroup = (ViewGroup) LIZ(R.id.iln);
            final Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final AttributeSet attributeSet = null;
            AppCompatTextView appCompatTextView = new AppCompatTextView(context, attributeSet, i) { // from class: X.0PeT
                public static final int a = UtilityKotlinExtentionsKt.LJIIJ(10);
                public static final int b = UtilityKotlinExtentionsKt.LJIIJ(6);

                @Override // android.widget.TextView, android.view.View
                public void setSelected(boolean z) {
                    super.setSelected(z);
                    if (z) {
                        KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJJII, this);
                        KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJJIIJ, this);
                    } else {
                        KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJJIII, this);
                        KtvOrderSongThemeManager.LIZLLL(KtvOrderSongThemeManager.LJJIIJZLJL, this);
                    }
                }

                @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ordersong.fee2.KtvFeedbackTextView", "com_bytedance_android_live_ktv_common_ordersong_feedback_KtvFeedbackTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, attributeSet, i);
                    Intrinsics.checkNotNullParameter(context, "context");
                    setSelected(false);
                    int i4 = a;
                    int i5 = b;
                    setPadding(i4, i5, i4, i5);
                    setTextSize(12.0f);
                }
            };
            appCompatTextView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, C05F3.LIZ(500L, new Function1<View, Unit>() { // from class: com.bytedance.android.live.ktv.common.ordersong.feedback.KtvFeedbackComponentView$setData$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    View v = view;
                    Intrinsics.checkNotNullParameter(v, "v");
                    KtvFeedbackComponentView ktvFeedbackComponentView = this.this$0;
                    String str2 = str;
                    int i4 = i2;
                    if (!ktvFeedbackComponentView.b) {
                        Iterator it = SequencesKt___SequencesKt.filterNot(UtilityKotlinExtentionsKt.LJII((ViewGroup) ktvFeedbackComponentView.LIZ(R.id.iln)), new ALambdaS888S0100000_4(v, 28)).iterator();
                        while (it.hasNext()) {
                            ((View) it.next()).setSelected(false);
                        }
                    }
                    v.setSelected(!v.isSelected());
                    Function3<? super Boolean, ? super String, ? super Integer, Unit> function3 = ktvFeedbackComponentView.c;
                    if (function3 != null) {
                        function3.invoke(Boolean.valueOf(v.isSelected()), str2, Integer.valueOf(i4));
                    }
                    return Unit.INSTANCE;
                }
            }));
            viewGroup.addView(appCompatTextView);
            i2 = i3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvFeedbackComponentView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d426f, this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d2a});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (((Boolean) C668970Q5s.LLJJIJIIJIL.getValue(null, C668970Q5s.LIZ[141])).booleanValue()) {
            this.b = false;
            TextView textView = (TextView) LIZ(R.id.ilo);
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e6f);
            textView.setText(strLJJIII != null ? strLJJIII : "");
        } else {
            this.b = typedArrayObtainStyledAttributes.getBoolean(1, true);
            TextView textView2 = (TextView) LIZ(R.id.ilo);
            String string = typedArrayObtainStyledAttributes.getString(0);
            textView2.setText(string != null ? string : "");
        }
        typedArrayObtainStyledAttributes.recycle();
        int i = KtvOrderSongThemeManager.LIZ;
        KtvOrderSongThemeManager.LIZLLL(10, (TextView) LIZ(R.id.ilo));
    }
}
