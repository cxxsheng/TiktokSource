package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20273914Ek {

    @SerializedName("aweme_id")
    public final String LIZ;

    @SerializedName("label")
    public final C0ODV LIZIZ;

    @SerializedName("guide_btn")
    public final C20972083j LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20273914Ek)) {
            return false;
        }
        C20273914Ek c20273914Ek = (C20273914Ek) obj;
        return Intrinsics.areEqual(this.LIZ, c20273914Ek.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20273914Ek.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20273914Ek.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C0ODV c0odv = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0odv == null ? 0 : c0odv.hashCode())) * 31;
        C20972083j c20972083j = this.LIZJ;
        return iHashCode2 + (c20972083j != null ? c20972083j.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeResult(awemeId=");
        sb.append(this.LIZ);
        sb.append(", guideLabel=");
        sb.append(this.LIZIZ);
        sb.append(", guideButton=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C20972083j LIZIZ() {
        return this.LIZJ;
    }

    public final C0ODV LIZJ() {
        return this.LIZIZ;
    }

    public C20273914Ek() {
        this(null, null, null);
    }

    public C20273914Ek(String str, C0ODV c0odv, C20972083j c20972083j) {
        this.LIZ = str;
        this.LIZIZ = c0odv;
        this.LIZJ = c20972083j;
    }
}
