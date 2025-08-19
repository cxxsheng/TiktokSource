package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20661915mQ {

    @SerializedName("im_info")
    public final C20661515mM LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20661915mQ) && Intrinsics.areEqual(this.LIZ, ((C20661915mQ) obj).LIZ);
    }

    public final int hashCode() {
        C20661515mM c20661515mM = this.LIZ;
        if (c20661515mM == null) {
            return 0;
        }
        return c20661515mM.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomVideo(imInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20661515mM LIZ() {
        return this.LIZ;
    }

    public C20661915mQ() {
        this(null);
    }

    public C20661915mQ(C20661515mM c20661515mM) {
        this.LIZ = c20661515mM;
    }
}
