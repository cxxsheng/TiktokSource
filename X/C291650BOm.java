package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.social.relation.HorizontalGestureFixRecyclerView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0BOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291650BOm extends FrameLayout {
    public HorizontalGestureFixRecyclerView a;
    public C291670BOo b;
    public InterfaceC291660BOn c;

    public final void setTaskList(List<? extends C19509011Ef> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C291670BOo c291670BOo = this.b;
        if (c291670BOo != null) {
            ((ArrayList) c291670BOo.b).clear();
            ((ArrayList) c291670BOo.b).addAll(list);
            c291670BOo.notifyDataSetChanged();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.rel1.use7.gu.ui.EmptyPostGuideTaskContainerView", "com_ss_android_ugc_aweme_social_relation_userinfo_guide_ui_EmptyPostGuideTaskContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291650BOm(Context context) {
        boolean z;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        if (ScreenUtils.getScreenWidth(getContext()) <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 376, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            z = true;
        } else {
            z = false;
        }
        C291670BOo c291670BOo = new C291670BOo(z);
        this.b = c291670BOo;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        HorizontalGestureFixRecyclerView horizontalGestureFixRecyclerView = new HorizontalGestureFixRecyclerView(context2);
        horizontalGestureFixRecyclerView.setLayoutManager(linearLayoutManager);
        horizontalGestureFixRecyclerView.setNestedScrollingEnabled(false);
        float f = 10;
        horizontalGestureFixRecyclerView.addItemDecoration(new C0BM3(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        new ALambdaS890S0100000_6(this, 716).invoke(horizontalGestureFixRecyclerView.a);
        this.a = horizontalGestureFixRecyclerView;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        float f2 = 16;
        marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        addView(this.a, marginLayoutParams);
        HorizontalGestureFixRecyclerView horizontalGestureFixRecyclerView2 = this.a;
        if (horizontalGestureFixRecyclerView2 != null) {
            horizontalGestureFixRecyclerView2.setAdapter(c291670BOo);
        }
    }
}
