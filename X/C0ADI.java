package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADI {

    @SerializedName("loading_text")
    public final List<String> LIZ;

    @SerializedName("sender_msg")
    public final C0ADH LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADI)) {
            return false;
        }
        C0ADI c0adi = (C0ADI) obj;
        return Intrinsics.areEqual(this.LIZ, c0adi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adi.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C0ADH c0adh = this.LIZIZ;
        return iHashCode + (c0adh != null ? c0adh.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatPageStaticRawConfig(loadingText=");
        sb.append(this.LIZ);
        sb.append(", senderMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final C0ADH LIZIZ() {
        return this.LIZIZ;
    }

    public C0ADI() {
        this(null, null);
    }

    public C0ADI(List<String> list, C0ADH c0adh) {
        this.LIZ = list;
        this.LIZIZ = c0adh;
    }
}
