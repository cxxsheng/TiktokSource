package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919030zve {

    @SerializedName("photos")
    public final List<String> LIZ;

    @SerializedName("music_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919030zve)) {
            return false;
        }
        C1919030zve c1919030zve = (C1919030zve) obj;
        return Intrinsics.areEqual(this.LIZ, c1919030zve.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1919030zve.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAlbum(photos=");
        sb.append(this.LIZ);
        sb.append(", musicUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C1919030zve() {
        this(null, null);
    }

    public C1919030zve(List<String> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
