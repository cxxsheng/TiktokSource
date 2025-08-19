package X;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.exception.DslTemplateException;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.AbsoluteLayout;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.BaseRoundedDopContainerLayout;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.DopFlexboxLayoutManager;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.grid.DopGridLayoutManager;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003350c6k extends AbstractC993540bqv<ViewGroup> {
    public C1003370c6m LJIJI;
    public C1003360c6l LJIJJ;

    @Override // X.AbstractC993540bqv, X.AbstractC1002860c5x
    public final /* bridge */ /* synthetic */ void LJJ(View view) {
        LJJ((ViewGroup) view);
    }

    @Override // X.AbstractC993540bqv
    public final void LJJIJ(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!(view instanceof C549110LYs) && !(view instanceof C549120LYt) && !(view instanceof AbsoluteLayout)) {
            super.LJJIJ(view);
        }
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final View LIZLLL(final Context context) throws Exception {
        ViewGroup c1002970c68;
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJII = LJII();
        final int i = 0;
        final AttributeSet attributeSet = null;
        if (Intrinsics.areEqual(strLJII, "flex")) {
            if (LJJIIJ() == 2) {
                this.LJIJI = new C1003370c6m(this);
                BaseRoundedDopContainerLayout baseRoundedDopContainerLayout = new BaseRoundedDopContainerLayout(context, attributeSet, i) { // from class: X.0LYs
                    @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.BaseRoundedDopContainerLayout, X.AbstractC1420905aW, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.fle3.DopFlexboxLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_flex_DopFlexboxLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, attributeSet, i);
                        Intrinsics.checkNotNullParameter(context, "context");
                        setLayoutManager(new DopFlexboxLayoutManager(context));
                    }
                };
                c1002970c68 = baseRoundedDopContainerLayout;
                if (C993500bqr.LIZ(this)) {
                    FpsMonitorFactory.Companion.create(LJFF()).startRecyclerView(baseRoundedDopContainerLayout);
                    c1002970c68 = baseRoundedDopContainerLayout;
                }
            } else {
                this.LJIJI = new C1003370c6m(this);
                c1002970c68 = new C1002970c68(context);
            }
        } else if (Intrinsics.areEqual(strLJII, "grid")) {
            C1003360c6l c1003360c6l = new C1003360c6l(this);
            this.LJIJJ = c1003360c6l;
            Intrinsics.checkNotNull(c1003360c6l);
            final int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(c1003360c6l.LIZ());
            if (iSumOfInt <= 0) {
                iSumOfInt = 1;
            }
            BaseRoundedDopContainerLayout baseRoundedDopContainerLayout2 = new BaseRoundedDopContainerLayout(context, iSumOfInt) { // from class: X.0LYt
                @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.BaseRoundedDopContainerLayout, androidx.recyclerview.widget.RecyclerView, android.view.View
                public final void onDraw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    super.onDraw(canvas);
                }

                @Override // com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.BaseRoundedDopContainerLayout, X.AbstractC1420905aW, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.gri.DopGridLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_grid_DopGridLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
                public final void onMeasure(int i2, int i3) {
                    super.onMeasure(i2, i3);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    setLayoutManager(new DopGridLayoutManager(context, iSumOfInt, 1));
                }

                @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
                public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
                    super.onLayout(z, i2, i3, i4, i5);
                }
            };
            c1002970c68 = baseRoundedDopContainerLayout2;
            if (C993500bqr.LIZ(this)) {
                FpsMonitorFactory.Companion.create(LJFF()).startRecyclerView(baseRoundedDopContainerLayout2);
                c1002970c68 = baseRoundedDopContainerLayout2;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown display ");
            sb.append(strLJII);
            throw new DslTemplateException(StringBuilderCache.release(sb));
        }
        if (!((ArrayList) this.LJIJ).isEmpty()) {
            AbsoluteLayout absoluteLayout = new AbsoluteLayout(context, null, 0);
            absoluteLayout.LIZ(c1002970c68, this);
            return absoluteLayout;
        }
        return c1002970c68;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC993540bqv
    /* renamed from: LJJIIZI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(android.view.ViewGroup r15) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1003350c6k.LJJ(android.view.ViewGroup):void");
    }
}
