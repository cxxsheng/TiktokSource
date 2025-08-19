package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADH, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADH {

    @SerializedName("background")
    public final List<String> LIZ;

    @SerializedName("text_color")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADH)) {
            return false;
        }
        C0ADH c0adh = (C0ADH) obj;
        return Intrinsics.areEqual(this.LIZ, c0adh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adh.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SenderMsgConfig(background=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0ADH() {
        this(null, null);
    }

    public C0ADH(List<String> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
