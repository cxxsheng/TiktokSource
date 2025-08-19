package X;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O0M, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O0M {
    public static final void LIZ(Object obj, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (obj == null && !C0O03.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkNonNull: required field ");
            sb.append(name);
            sb.append(" is null");
            StringBuilderCache.release(sb);
        }
    }

    public static final void LIZIZ(Rect rect, ViewGroup.MarginLayoutParams marginLayoutParams) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(marginLayoutParams, "<this>");
        int i4 = 0;
        if (rect != null) {
            i = rect.left;
        } else {
            i = 0;
        }
        marginLayoutParams.leftMargin = i;
        if (rect != null) {
            i2 = rect.top;
        } else {
            i2 = 0;
        }
        marginLayoutParams.topMargin = i2;
        if (rect != null) {
            i3 = rect.right;
        } else {
            i3 = 0;
        }
        marginLayoutParams.rightMargin = i3;
        if (rect != null) {
            i4 = rect.bottom;
        }
        marginLayoutParams.bottomMargin = i4;
    }
}
