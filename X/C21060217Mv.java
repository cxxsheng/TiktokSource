package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21060217Mv {
    public static final String LIZ(InterfaceC21060117Mu interfaceC21060117Mu) {
        Intrinsics.checkNotNullParameter(interfaceC21060117Mu, "<this>");
        RectF rectFLIZIZ = LIZIZ(interfaceC21060117Mu);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC21060117Mu);
        sb.append(" [");
        sb.append(interfaceC21060117Mu.getLeft());
        sb.append(", ");
        sb.append(interfaceC21060117Mu.getTop());
        sb.append(", ");
        sb.append(interfaceC21060117Mu.getRight());
        sb.append(", ");
        sb.append(interfaceC21060117Mu.getBottom());
        sb.append("] ");
        sb.append(rectFLIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static final RectF LIZIZ(InterfaceC21060117Mu interfaceC21060117Mu) {
        float left;
        float top;
        float right;
        Intrinsics.checkNotNullParameter(interfaceC21060117Mu, "<this>");
        InterfaceC21060117Mu root = interfaceC21060117Mu.getRoot();
        Intrinsics.checkNotNullParameter(root, "<this>");
        float fMax = Math.max(0, root.getRight() - root.getLeft());
        float fMax2 = Math.max(0, root.getBottom() - root.getTop());
        float bottom = 0.0f;
        if (fMax == 0.0f) {
            left = 0.0f;
        } else {
            left = interfaceC21060117Mu.getLeft() / fMax;
        }
        if (fMax2 == 0.0f) {
            top = 0.0f;
        } else {
            top = interfaceC21060117Mu.getTop() / fMax2;
        }
        if (fMax == 0.0f) {
            right = 0.0f;
        } else {
            right = interfaceC21060117Mu.getRight() / fMax;
        }
        if (fMax2 != 0.0f) {
            bottom = interfaceC21060117Mu.getBottom() / fMax2;
        }
        return new RectF(left, top, right, bottom);
    }
}
