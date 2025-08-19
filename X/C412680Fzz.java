package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412680Fzz {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final JsonObject LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412680Fzz)) {
            return false;
        }
        C412680Fzz c412680Fzz = (C412680Fzz) obj;
        return Intrinsics.areEqual(this.LIZ, c412680Fzz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412680Fzz.LIZIZ);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchSettingConfig(content=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public C412680Fzz() {
        this(null, null);
    }

    public C412680Fzz(JsonObject jsonObject, String str) {
        this.LIZ = jsonObject;
        this.LIZIZ = str;
    }
}
