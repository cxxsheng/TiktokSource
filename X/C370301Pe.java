package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370301Pe {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370301Pe)) {
            return false;
        }
        C370301Pe c370301Pe = (C370301Pe) obj;
        return Intrinsics.areEqual(this.LIZ, c370301Pe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c370301Pe.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackUrlModel(uri=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public C370301Pe() {
        this(null, null);
    }

    public C370301Pe(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
