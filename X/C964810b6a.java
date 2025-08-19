package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964810b6a {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("width")
    public final Integer LIZIZ;

    @SerializedName("height")
    public final Integer LIZJ;
    public transient Integer LIZLLL;
    public transient Function1<? super View, Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964810b6a)) {
            return false;
        }
        C964810b6a c964810b6a = (C964810b6a) obj;
        return Intrinsics.areEqual(this.LIZ, c964810b6a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964810b6a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964810b6a.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconStruct(url=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C964810b6a(String str, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
