package com.bytedance.android.livesdk.chatroom.end.relax;

import android.view.View;
import android.widget.FrameLayout;
import com.lynx.tasm.behavior.shadow.LayoutNode;
import com.lynx.tasm.behavior.shadow.MeasureFunc;
import com.lynx.tasm.behavior.shadow.MeasureMode;
import com.lynx.tasm.behavior.shadow.MeasureOutput;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class DynamicCompShadowNode extends ShadowNode implements MeasureFunc {
    public DynamicComp a;

    public DynamicCompShadowNode() {
        setMeasureFunc(this);
    }

    @Override // com.lynx.tasm.behavior.shadow.MeasureFunc
    public final long measure(LayoutNode layoutNode, float f, MeasureMode widthMode, float f2, MeasureMode heightMode) {
        FrameLayout wrapperLayout;
        FrameLayout wrapperLayout2;
        Intrinsics.checkNotNullParameter(widthMode, "widthMode");
        Intrinsics.checkNotNullParameter(heightMode, "heightMode");
        int measuredWidth = (int) f;
        int measuredHeight = 0;
        if (this.a != null) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, widthMode.intValue());
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec((int) f2, heightMode.intValue());
            DynamicComp dynamicComp = this.a;
            Intrinsics.checkNotNull(dynamicComp);
            FrameLayout wrapperLayout3 = dynamicComp.getWrapperLayout();
            if (wrapperLayout3 != null) {
                wrapperLayout3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            DynamicComp dynamicComp2 = this.a;
            if (dynamicComp2 != null && (wrapperLayout2 = dynamicComp2.getWrapperLayout()) != null) {
                measuredWidth = wrapperLayout2.getMeasuredWidth();
            }
            DynamicComp dynamicComp3 = this.a;
            if (dynamicComp3 != null && (wrapperLayout = dynamicComp3.getWrapperLayout()) != null) {
                measuredHeight = wrapperLayout.getMeasuredHeight();
            }
        }
        return MeasureOutput.make(measuredWidth, measuredHeight);
    }
}
