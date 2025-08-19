package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C360001Lf {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C360001Lf)) {
            return false;
        }
        C360001Lf c360001Lf = (C360001Lf) obj;
        return Intrinsics.areEqual(this.LIZ, c360001Lf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c360001Lf.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JourneyContentLanguageExtra(title=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C360001Lf() {
        this("", "");
    }

    public C360001Lf(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
