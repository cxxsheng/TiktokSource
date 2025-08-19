package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeFactory;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaWrap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870720yfj {
    public static final /* synthetic */ int LIZ = 0;

    public static YogaNode LIZ() {
        YogaNode initStyle = YogaNodeFactory.create();
        Intrinsics.checkNotNullParameter(initStyle, "$this$initStyle");
        initStyle.setHeightAuto();
        initStyle.setWidthAuto();
        initStyle.setMarginAuto(YogaEdge.ALL);
        initStyle.setFlexBasisAuto();
        initStyle.setPositionType(YogaPositionType.RELATIVE);
        initStyle.setFlexDirection(YogaFlexDirection.ROW);
        initStyle.setWrap(YogaWrap.NO_WRAP);
        initStyle.setFlexGrow(0.0f);
        initStyle.setFlexShrink(1.0f);
        initStyle.setJustifyContent(YogaJustify.FLEX_START);
        initStyle.setAlignItems(YogaAlign.STRETCH);
        initStyle.setAlignSelf(YogaAlign.AUTO);
        initStyle.setMeasureFunction(new C1871300ygf());
        return initStyle;
    }

    public static void LIZIZ(int i, int i2, YogaNode yogaNode, YogaNode yogaNode2) {
        if (yogaNode != null && yogaNode2 != null) {
            if (yogaNode.getChildCount() != 0 && (!Intrinsics.areEqual(yogaNode.getChildAt(0), yogaNode2))) {
                int childCount = yogaNode.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    yogaNode.removeChildAt(i3);
                }
            }
            if (!Intrinsics.areEqual(yogaNode2.getOwner(), yogaNode)) {
                YogaNode owner = yogaNode2.getOwner();
                if (owner != null) {
                    while (owner.getChildCount() != 0) {
                        owner.removeChildAt(0);
                    }
                    owner.setMeasureFunction(new C1871300ygf());
                }
                yogaNode.setMeasureFunction(null);
                yogaNode.addChildAt(yogaNode2, yogaNode.getChildCount());
            }
            yogaNode2.setFlexShrink(0.0f);
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int mode = View.MeasureSpec.getMode(i);
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                yogaNode.setHeight(size2);
            }
            if (mode == 1073741824) {
                yogaNode.setWidth(size);
            }
            try {
                yogaNode.calculateLayout(Float.NaN, Float.NaN);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.yoga.YogaHelper", "createLayout", "java/lang/Throwable", ProfileManager.VERSION);
                C1868760ycZ.LIZ(th);
            }
        }
    }
}
