package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C555701zM {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("btn_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C555701zM)) {
            return false;
        }
        C555701zM c555701zM = (C555701zM) obj;
        return Intrinsics.areEqual(this.LIZ, c555701zM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c555701zM.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateConfig(message=");
        sb.append(this.LIZ);
        sb.append(", btnText=");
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

    public C555701zM() {
        this(null, null);
    }

    public C555701zM(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
