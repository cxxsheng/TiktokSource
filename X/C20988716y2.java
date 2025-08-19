package X;

import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16y2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20988716y2 {

    @SerializedName("message")
    public final ILinkerMessageBridge LIZ;

    @SerializedName("state_transition")
    public final C20989416y9 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20988716y2)) {
            return false;
        }
        C20988716y2 c20988716y2 = (C20988716y2) obj;
        return Intrinsics.areEqual(this.LIZ, c20988716y2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20988716y2.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C20989416y9 c20989416y9 = this.LIZIZ;
        return iHashCode + (c20989416y9 == null ? 0 : c20989416y9.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMessageData(message=");
        sb.append(this.LIZ);
        sb.append(", sideEffect=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20988716y2(ILinkerMessageBridge message, C20989416y9 c20989416y9) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = c20989416y9;
    }
}
