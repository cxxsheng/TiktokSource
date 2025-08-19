package X;

import X.C1870560yfT;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522600pcF<T extends C1870560yfT> {

    @SerializedName("rule")
    public final String LIZ;

    @SerializedName("pre_load_config")
    public final List<T> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1522600pcF)) {
            return false;
        }
        C1522600pcF c1522600pcF = (C1522600pcF) obj;
        return Intrinsics.areEqual(this.LIZ, c1522600pcF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1522600pcF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<T> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadEntity(rule=");
        sb.append(this.LIZ);
        sb.append(", preLoadConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<T> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1522600pcF() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1522600pcF(String str, List<? extends T> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
