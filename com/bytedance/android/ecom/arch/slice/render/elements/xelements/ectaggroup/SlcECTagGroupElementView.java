package com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup;

import X.C0XNL;
import X.C283290Awm;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class SlcECTagGroupElementView extends ViewGroup {
    public SlcECTagGroupLayoutBuilder a;
    public boolean b;

    public final SlcECTagGroupLayoutBuilder getLayoutBuilder$slice_render_release() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x08ad  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r48, int r49) {
        /*
            Method dump skipped, instructions count: 2230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupElementView.onMeasure(int, int):void");
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (!this.b) {
            super.requestLayout();
            SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilder = this.a;
            if (slcECTagGroupLayoutBuilder != null && slcECTagGroupLayoutBuilder.LIZ) {
                slcECTagGroupLayoutBuilder.LIZIZ();
            }
        }
    }

    public final void setLayoutBuilder$slice_render_release(SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilder) {
        this.a = slcECTagGroupLayoutBuilder;
    }

    public SlcECTagGroupElementView(Context context) {
        super(context, null, 0);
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.xelements.ectaggroup.SlcECTagGroupElementView", "com_bytedance_android_ecom_arch_slice_render_elements_xelements_ectaggroup_SlcECTagGroupElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilder = this.a;
        if (slcECTagGroupLayoutBuilder != null) {
            int paddingLeft = getPaddingLeft();
            if (paddingLeft != slcECTagGroupLayoutBuilder.LIZJ) {
                slcECTagGroupLayoutBuilder.LIZJ = paddingLeft;
                slcECTagGroupLayoutBuilder.LIZIZ();
            }
            int paddingRight = getPaddingRight();
            if (paddingRight != slcECTagGroupLayoutBuilder.LIZIZ) {
                slcECTagGroupLayoutBuilder.LIZIZ = paddingRight;
                slcECTagGroupLayoutBuilder.LIZIZ();
            }
            int paddingTop = getPaddingTop();
            if (paddingTop != slcECTagGroupLayoutBuilder.LIZLLL) {
                slcECTagGroupLayoutBuilder.LIZLLL = paddingTop;
                slcECTagGroupLayoutBuilder.LIZIZ();
            }
            int paddingBottom = getPaddingBottom();
            if (paddingBottom != slcECTagGroupLayoutBuilder.LJ) {
                slcECTagGroupLayoutBuilder.LJ = paddingBottom;
                slcECTagGroupLayoutBuilder.LIZIZ();
                return;
            }
            return;
        }
        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(35));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        int iIntValue;
        int i5;
        int measuredWidth;
        int measuredHeight;
        SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilder = this.a;
        if (slcECTagGroupLayoutBuilder != null) {
            ArrayList<Integer> arrayList = slcECTagGroupLayoutBuilder.LJJ;
            if (arrayList != null && !arrayList.isEmpty()) {
                int size = arrayList.size();
                if (slcECTagGroupLayoutBuilder.LJIIL != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (slcECTagGroupLayoutBuilder.LJIIJ != 1.0f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int i6 = slcECTagGroupLayoutBuilder.LJJIFFI + slcECTagGroupLayoutBuilder.LJJII;
                int i7 = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, i8);
                    if (num != null && (iIntValue = num.intValue()) > 0) {
                        int i9 = slcECTagGroupLayoutBuilder.LIZJ;
                        int i10 = slcECTagGroupLayoutBuilder.LIZLLL + (i6 * i8);
                        int i11 = iIntValue + (z2 ? iIntValue - 1 : 0);
                        int i12 = 0;
                        while (i12 < i11) {
                            int i13 = i7 + 1;
                            View childAt = slcECTagGroupLayoutBuilder.LJJIIJZLJL.getChildAt(i7);
                            boolean z4 = childAt instanceof C283290Awm;
                            ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(childAt);
                            if (!(slcViewManager instanceof BaseSlcViewManager)) {
                                slcViewManager = null;
                            }
                            BaseSlcViewManager baseSlcViewManager = (BaseSlcViewManager) slcViewManager;
                            if (baseSlcViewManager != null) {
                                if (i12 > 0) {
                                    i5 = slcECTagGroupLayoutBuilder.LJJIII;
                                } else {
                                    i5 = 0;
                                }
                                int i14 = i9 + i5;
                                if (z3 && z4) {
                                    measuredWidth = Math.round(childAt.getMeasuredWidth() * slcECTagGroupLayoutBuilder.LJIIJ);
                                    measuredHeight = Math.round(childAt.getMeasuredHeight() * slcECTagGroupLayoutBuilder.LJIIJ);
                                } else {
                                    measuredWidth = childAt.getMeasuredWidth();
                                    measuredHeight = childAt.getMeasuredHeight();
                                }
                                int i15 = ((slcECTagGroupLayoutBuilder.LJJII - measuredHeight) / 2) + i10;
                                baseSlcViewManager.applyLayout(i14, i15, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + i15);
                                i9 = i14 + measuredWidth;
                            } else {
                                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(48));
                            }
                            i12++;
                            i7 = i13;
                        }
                    }
                }
                return;
            }
            return;
        }
        SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(34));
    }
}
