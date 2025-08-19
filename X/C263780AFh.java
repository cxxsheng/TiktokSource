package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.User.AnchorInfo")
/* renamed from: X.0AFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263780AFh implements InterfaceC263790AFi {

    @SerializedName("level")
    public long LIZ;

    @IgnoreProtoFieldCheck
    @SerializedName("type")
    public long LIZIZ;

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        return i + ((int) ((j2 >>> 32) ^ j2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C263780AFh.class != obj.getClass()) {
            return false;
        }
        C263780AFh c263780AFh = (C263780AFh) obj;
        if (this.LIZ == c263780AFh.LIZ && this.LIZIZ == c263780AFh.LIZIZ) {
            return true;
        }
        return false;
    }
}
