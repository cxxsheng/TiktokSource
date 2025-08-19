package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.043x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10794043x extends LinearLayout {
    public int a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public Function1<? super Integer, Unit> f;
    public final List<String> g;
    public int h;

    public final int getItemMargin() {
        return this.e;
    }

    public final int getItemverticalPadding() {
        return this.d;
    }

    public final void setItemMargin(int i) {
        this.e = i;
    }

    public final void setItemverticalPadding(int i) {
        this.d = i;
    }

    public final void setTextColor(int i) {
        this.a = i;
    }

    private final void setSelectedIndex(int i) {
        if (this.h != i) {
            this.h = i;
            Function1<? super Integer, Unit> function1 = this.f;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac7.v.MorePanelSelectorView", "com_ss_android_ugc_aweme_back_ground_play_view_MorePanelSelectorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectIndex(int i) {
        int i2;
        if (i >= 0 && i < this.g.size()) {
            setSelectedIndex(i);
            int size = this.g.size();
            for (int i3 = 0; i3 < size; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
                if (i3 == this.h) {
                    i2 = this.b;
                } else {
                    i2 = this.a;
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setTextColor(i2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, java.lang.Integer] */
    public C10794043x(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0608bb);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0608bc));
        }
        this.b = ((Number) callScope.getCallResult().value).intValue();
        float f = 13;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        setPadding(0, iRoundToInt, 0, iRoundToInt);
        setOrientation(0);
        setGravity(8388629);
        LongPressPanelUtils longPressPanelUtils = LongPressPanelUtils.LIZ;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        longPressPanelUtils.getClass();
        this.c = LongPressPanelUtils.LJIIJ(iRoundToInt2);
        this.g = new ArrayList();
    }

    public final void LIZ(List<String> items, int i, Function1<? super Integer, Unit> function1) {
        int i2;
        Intrinsics.checkNotNullParameter(items, "items");
        if (!items.isEmpty()) {
            ((ArrayList) this.g).clear();
            ((ArrayList) this.g).addAll(items);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            setSelectedIndex(i);
            this.f = function1;
            Iterator it = ((ArrayList) this.g).iterator();
            int i3 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next;
                if (i3 == this.h) {
                    i2 = this.b;
                } else {
                    i2 = this.a;
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                duxTextView.setTextColor(i2);
                duxTextView.setTextSize(0, this.c);
                duxTextView.setText(str);
                duxTextView.setMaxLines(1);
                duxTextView.setGravity(16);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS7S0101000_2(i3, this, 74));
                int i5 = this.d;
                duxTextView.setPadding(0, i5, 0, i5);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i3 != 0) {
                    layoutParams.leftMargin = this.e;
                }
                addView(duxTextView, layoutParams);
                i3 = i4;
            }
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
