package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854590XXq {

    @SerializedName("dark")
    public final String LIZ;

    @SerializedName("light")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C854590XXq)) {
            return false;
        }
        C854590XXq c854590XXq = (C854590XXq) obj;
        return Intrinsics.areEqual(this.LIZ, c854590XXq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c854590XXq.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C854590XXq() {
        this("", "");
    }

    public final boolean LIZJ() {
        return !TextUtils.isEmpty(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideItemIcon(dark=");
        sb.append(this.LIZ);
        sb.append(", light=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C854590XXq(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
