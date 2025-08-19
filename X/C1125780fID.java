package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125780fID {

    @SerializedName("capsule_main_icon")
    public final C1125750fIA LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1125780fID) && Intrinsics.areEqual(this.LIZ, ((C1125780fID) obj).LIZ);
    }

    public final int hashCode() {
        C1125750fIA c1125750fIA = this.LIZ;
        if (c1125750fIA == null) {
            return 0;
        }
        return c1125750fIA.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskDefaultCapsule(mainIcon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1125750fIA LIZ() {
        return this.LIZ;
    }

    public C1125780fID() {
        this(null);
    }

    public C1125780fID(C1125750fIA c1125750fIA) {
        this.LIZ = c1125750fIA;
    }
}
