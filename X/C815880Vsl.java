package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vsl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815880Vsl {

    @SerializedName("GuideContent")
    public final C815870Vsk LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C815880Vsl) && Intrinsics.areEqual(this.LIZ, ((C815880Vsl) obj).LIZ);
    }

    public final int hashCode() {
        C815870Vsk c815870Vsk = this.LIZ;
        if (c815870Vsk == null) {
            return 0;
        }
        return c815870Vsk.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LVTEntryCardData(guideContent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C815870Vsk LIZ() {
        return this.LIZ;
    }

    public C815880Vsl(C815870Vsk c815870Vsk) {
        this.LIZ = c815870Vsk;
    }
}
