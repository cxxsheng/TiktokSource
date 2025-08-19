package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import java.lang.ref.Reference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870500yfN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(YogaNode yogaNode) {
        NodeHolder nodeHolder;
        View viewLJIILL;
        int childCount = yogaNode.getChildCount();
        for (int i = 0; i < childCount; i++) {
            YogaNode childAt = yogaNode.getChildAt(i);
            if (childAt != null) {
                if (childAt.isMeasureDefined() && childAt.getChildCount() == 0) {
                    Reference reference = (Reference) childAt.getData();
                    Object obj = null;
                    if (reference != null) {
                        obj = reference.get();
                    }
                    if (!(obj instanceof NodeViewHolder) || (nodeHolder = (NodeHolder) obj) == null || (viewLJIILL = nodeHolder.LJIILL()) == null || viewLJIILL.isLayoutRequested()) {
                        childAt.dirty();
                    }
                }
                LIZ(childAt);
            }
        }
    }

    public static boolean LIZIZ(TempoView view, int i, int i2, YogaNode yogaNode, Function0 function0) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (yogaNode == null || !view.getNeedYogaLayout$tempo2_core_release().get()) {
            return false;
        }
        synchronized (view) {
            if (view.getVirtualRootNode() == null) {
                return false;
            }
            if (view.getNeedYogaLayout$tempo2_core_release().compareAndSet(true, false)) {
                try {
                    LIZ(yogaNode);
                    boolean z = C1870730yfk.LIZ;
                    C1870730yfk.LIZ(i, i2, view.getVirtualRootNode(), yogaNode);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.h.YogaLayoutHelper", "tryLayout", "java/lang/Exception", ProfileManager.VERSION);
                    view.getNeedYogaLayout$tempo2_core_release().set(true);
                }
                function0.invoke();
            }
            return true;
        }
    }
}
