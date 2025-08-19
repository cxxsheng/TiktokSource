package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406960mbj {

    @SerializedName("publish_button_title")
    public final String LIZ;

    @SerializedName("delete_button_title")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1406960mbj)) {
            return false;
        }
        C1406960mbj c1406960mbj = (C1406960mbj) obj;
        return Intrinsics.areEqual(this.LIZ, c1406960mbj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1406960mbj.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentNotesQuickActionConfig(publishButtonTitle=");
        sb.append(this.LIZ);
        sb.append(", deleteButtonTitle=");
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

    public C1406960mbj() {
        this("发布新喊话", "删除喊话");
    }

    public C1406960mbj(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
