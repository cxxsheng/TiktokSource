package X;

import androidx.compose.ui.node.LayoutNode;

/* renamed from: X.0FBS, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FBS {
    public static final C373280EdX LIZ = new C373280EdX(1.0f, 1.0f);

    public static final C0FK8 LIZ(LayoutNode layoutNode) {
        C0FK8 c0fk8 = layoutNode.i;
        if (c0fk8 != null) {
            return c0fk8;
        }
        "LayoutNode should be attached to an owner".toString();
        throw new IllegalStateException("LayoutNode should be attached to an owner");
    }
}
