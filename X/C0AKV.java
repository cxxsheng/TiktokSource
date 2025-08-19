package X;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutDetailBridge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AKV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKV {
    public final Map<String, IAnchorLayoutDetailBridge> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0AKV) && Intrinsics.areEqual(this.LIZ, ((C0AKV) obj).LIZ);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LayoutDetails(positionDetails={");
        for (Map.Entry<String, IAnchorLayoutDetailBridge> entry : this.LIZ.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue().getPosition());
            sb2.append(", ");
            sb.append(StringBuilderCache.release(sb2));
        }
        sb.append("})");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0AKV(Map<String, ? extends IAnchorLayoutDetailBridge> positionDetails) {
        Intrinsics.checkNotNullParameter(positionDetails, "positionDetails");
        this.LIZ = positionDetails;
    }
}
