package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0haZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214040haZ {

    @SerializedName("use_intent")
    public boolean LIZ;

    @SerializedName("default_text")
    public String LIZIZ;

    @SerializedName("intent_text")
    public C1214050haa LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1214040haZ)) {
            return false;
        }
        C1214040haZ c1214040haZ = (C1214040haZ) obj;
        return this.LIZ == c1214040haZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1214040haZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1214040haZ.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1214050haa c1214050haa = this.LIZJ;
        return iHashCode + (c1214050haa != null ? c1214050haa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSearchLongPressStrategy(useIntent=");
        sb.append(this.LIZ);
        sb.append(", defaultText=");
        sb.append(this.LIZIZ);
        sb.append(", intentText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1214050haa LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1214040haZ() {
        this(false, null, null);
    }

    public C1214040haZ(boolean z, String str, C1214050haa c1214050haa) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = c1214050haa;
    }
}
