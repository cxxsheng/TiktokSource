package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995260bth extends C995320btn {

    @SerializedName("nearby_dialog_open_session_id")
    public final String LIZIZ;
    public final XReadableMap LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C995260bth)) {
            return false;
        }
        C995260bth c995260bth = (C995260bth) obj;
        return Intrinsics.areEqual(this.LIZIZ, c995260bth.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c995260bth.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        XReadableMap xReadableMap = this.LIZJ;
        return iHashCode + (xReadableMap != null ? xReadableMap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimEndModel(sessionId=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C995260bth() {
        this(null, null);
    }

    public C995260bth(String str, XReadableMap xReadableMap) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = xReadableMap;
    }
}
