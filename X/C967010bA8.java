package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bA8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967010bA8 {

    @SerializedName("black_activities")
    public final String[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C967010bA8) && Intrinsics.areEqual(this.LIZ, ((C967010bA8) obj).LIZ);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RapidDialogConfig(blackActivities=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public C967010bA8() {
        this(C1316000kF1.LIZ);
    }

    public C967010bA8(String[] blackActivities) {
        Intrinsics.checkNotNullParameter(blackActivities, "blackActivities");
        this.LIZ = blackActivities;
    }
}
