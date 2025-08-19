package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488370Iym {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    @SerializedName("user_level")
    public final int LIZJ;

    @SerializedName("badge_url")
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMessageEntity(content=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", userLevel=");
        sb.append(this.LIZJ);
        sb.append(", badgeUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C488370Iym)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, ((C488370Iym) obj).LIZ);
    }

    public C488370Iym(String str, int i, int i2, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str2;
    }
}
