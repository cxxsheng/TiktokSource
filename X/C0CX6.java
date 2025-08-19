package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CX6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CX6 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CX6)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return 1055710176;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressPanelInputParams(visible=");
        sb.append(false);
        sb.append(", layout=");
        sb.append((Object) null);
        sb.append(", editText=");
        sb.append((Object) null);
        sb.append(", autoDisplayKeyboard=");
        sb.append(false);
        sb.append(", panelHeightWithoutKeyboard=");
        sb.append(0);
        sb.append(", panelHeightWithKeyboard=");
        sb.append(0);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
