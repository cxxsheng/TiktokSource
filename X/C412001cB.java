package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C412001cB {
    public final JSONObject LIZ;

    public C412001cB() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C412001cB) && Intrinsics.areEqual(this.LIZ, ((C412001cB) obj).LIZ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HubbleAsrDialogDismissEvent(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412001cB(int i) {
        this.LIZ = null;
    }
}
