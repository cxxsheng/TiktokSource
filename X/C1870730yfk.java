package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870730yfk {
    public static final boolean LIZ = C1870220yev.LIZLLL().LIZJ().LIZ;
    public static final YogaNode LIZIZ;

    static {
        YogaNode standardNode$lambda$1 = YogaNodeFactory.create();
        Intrinsics.checkNotNullExpressionValue(standardNode$lambda$1, "standardNode$lambda$1");
        C1870700yfh.LIZIZ(standardNode$lambda$1);
        standardNode$lambda$1.setMeasureFunction(new C1871290yge());
        LIZIZ = standardNode$lambda$1;
    }

    public static YogaNode LIZJ() {
        if (LIZ) {
            YogaNode yogaNodeCloneWithoutChildren = LIZIZ.cloneWithoutChildren();
            Intrinsics.checkNotNullExpressionValue(yogaNodeCloneWithoutChildren, "{\n            standardNo…thoutChildren()\n        }");
            return yogaNodeCloneWithoutChildren;
        }
        YogaNode createYogaNode$lambda$2 = YogaNodeFactory.create();
        Intrinsics.checkNotNullExpressionValue(createYogaNode$lambda$2, "createYogaNode$lambda$2");
        C1870700yfh.LIZIZ(createYogaNode$lambda$2);
        createYogaNode$lambda$2.setMeasureFunction(new C1871290yge());
        return createYogaNode$lambda$2;
    }

    public static void LIZIZ(int i, int i2, YogaNode yogaNode) {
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
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.yoga.YogaHelper", "createLayout", "java/lang/Throwable", ProfileManager.VERSION);
            C1870220yev.LIZJ();
            Ensure.ensureNotReachHere(th);
        }
    }

    public static void LIZ(int i, int i2, YogaNode virtualRoot, YogaNode root) {
        Intrinsics.checkNotNullParameter(virtualRoot, "virtualRoot");
        Intrinsics.checkNotNullParameter(root, "root");
        synchronized (virtualRoot) {
            if (virtualRoot.getChildCount() != 0 && !Intrinsics.areEqual(virtualRoot.getChildAt(0), root)) {
                int childCount = virtualRoot.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    virtualRoot.removeChildAt(i3);
                }
            }
            if (!Intrinsics.areEqual(root.getOwner(), virtualRoot)) {
                YogaNode owner = root.getOwner();
                if (owner != null) {
                    while (owner.getChildCount() != 0) {
                        owner.removeChildAt(0);
                    }
                    owner.setMeasureFunction(new C1871290yge());
                }
                virtualRoot.setMeasureFunction(null);
                virtualRoot.addChildAt(root, virtualRoot.getChildCount());
            }
            root.setFlexShrink(0.0f);
            LIZIZ(i, i2, virtualRoot);
        }
    }
}
