package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504060Jiz {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final C504070Jj0 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504060Jiz)) {
            return false;
        }
        C504060Jiz c504060Jiz = (C504060Jiz) obj;
        return Intrinsics.areEqual(this.LIZ, c504060Jiz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504060Jiz.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C504070Jj0 c504070Jj0 = this.LIZIZ;
        return iHashCode + (c504070Jj0 != null ? c504070Jj0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(type=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C504070Jj0 LIZ() {
        return this.LIZIZ;
    }

    public C504060Jiz(String str, C504070Jj0 c504070Jj0) {
        this.LIZ = str;
        this.LIZIZ = c504070Jj0;
    }
}
