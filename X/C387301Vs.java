package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C387301Vs {

    @SerializedName("enable_entrance_list")
    public final String[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C387301Vs) && Intrinsics.areEqual(this.LIZ, ((C387301Vs) obj).LIZ);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CircleSearchPageConfig(enableEntranceList=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public C387301Vs() {
        this(new String[0]);
    }

    public C387301Vs(String[] enableEntranceList) {
        Intrinsics.checkNotNullParameter(enableEntranceList, "enableEntranceList");
        this.LIZ = enableEntranceList;
    }
}
