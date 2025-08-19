package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C435301fw {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C435301fw)) {
            return false;
        }
        C435301fw c435301fw = (C435301fw) obj;
        return Intrinsics.areEqual(this.LIZ, c435301fw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c435301fw.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialCameraEffectPanelCategory(key=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C435301fw() {
        this(null, null);
    }

    public C435301fw(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
