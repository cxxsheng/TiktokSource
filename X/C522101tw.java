package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C522101tw {

    @SerializedName("educational_background_info")
    public final C522001tv LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C522101tw) && Intrinsics.areEqual(this.LIZ, ((C522101tw) obj).LIZ);
    }

    public final int hashCode() {
        C522001tv c522001tv = this.LIZ;
        if (c522001tv == null) {
            return 0;
        }
        return c522001tv.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OcrData(educationBackgroundInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C522001tv LIZ() {
        return this.LIZ;
    }

    public C522101tw() {
        this(null);
    }

    public C522101tw(C522001tv c522001tv) {
        this.LIZ = c522001tv;
    }
}
