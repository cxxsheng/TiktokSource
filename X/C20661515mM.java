package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20661515mM {

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final Integer LIZ;

    @SerializedName("message_content")
    public final String LIZIZ;

    @SerializedName("icon")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20661515mM)) {
            return false;
        }
        C20661515mM c20661515mM = (C20661515mM) obj;
        return Intrinsics.areEqual(this.LIZ, c20661515mM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20661515mM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20661515mM.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImInfo(messageType=");
        sb.append(this.LIZ);
        sb.append(", messageContent=");
        sb.append(this.LIZIZ);
        sb.append(", imCover=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C20661515mM() {
        this(null, null, null);
    }

    public C20661515mM(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
