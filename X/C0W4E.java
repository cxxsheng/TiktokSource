package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W4E, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W4E {

    @SerializedName("setting_key")
    public final String LIZ;

    @SerializedName("setting_value")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W4E)) {
            return false;
        }
        C0W4E c0w4e = (C0W4E) obj;
        return Intrinsics.areEqual(this.LIZ, c0w4e.LIZ) && this.LIZIZ == c0w4e.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserSettingsDynamicSettingModel(settingKey=");
        sb.append(this.LIZ);
        sb.append(", settingValue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C0W4E() {
        this("", 0);
    }

    public C0W4E(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
