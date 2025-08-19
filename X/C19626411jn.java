package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19626411jn {

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZ;

    @SerializedName("icon")
    public final String LIZIZ;

    @SerializedName("download_btn")
    public final C19619011ib LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19626411jn)) {
            return false;
        }
        C19626411jn c19626411jn = (C19626411jn) obj;
        return Intrinsics.areEqual(this.LIZ, c19626411jn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19626411jn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19626411jn.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C19619011ib c19619011ib = this.LIZJ;
        return iHashCode2 + (c19619011ib != null ? c19619011ib.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeBigGameData(gameDescription=");
        sb.append(this.LIZ);
        sb.append(", gameIcon=");
        sb.append(this.LIZIZ);
        sb.append(", downloadBtn=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19619011ib LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C19626411jn() {
        this(null, null, null);
    }

    public C19626411jn(String str, String str2, C19619011ib c19619011ib) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c19619011ib;
    }
}
