package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968480bCV {

    @SerializedName("install_name")
    public final String LIZ;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968480bCV)) {
            return false;
        }
        C968480bCV c968480bCV = (C968480bCV) obj;
        return Intrinsics.areEqual(this.LIZ, c968480bCV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968480bCV.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Micro(installName=");
        sb.append(this.LIZ);
        sb.append(", packageName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C968480bCV() {
        this("", "");
    }

    public C968480bCV(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
