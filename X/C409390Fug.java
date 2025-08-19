package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409390Fug {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("subtitle")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409390Fug)) {
            return false;
        }
        C409390Fug c409390Fug = (C409390Fug) obj;
        return Intrinsics.areEqual(this.LIZ, c409390Fug.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409390Fug.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansToolPublishedDialogModel(title=");
        sb.append(this.LIZ);
        sb.append(", subtitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C409390Fug() {
        this("", "");
    }

    public C409390Fug(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
