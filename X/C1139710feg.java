package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0feg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139710feg<T> implements InterfaceC1142880fjn {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final T LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1139710feg)) {
            return false;
        }
        C1139710feg c1139710feg = (C1139710feg) obj;
        return this.LIZ == c1139710feg.LIZ && Intrinsics.areEqual(this.LIZIZ, c1139710feg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1139710feg.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        T t2 = this.LIZJ;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyCatResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1142880fjn
    public final int getErrorCode() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1142880fjn
    public final String getErrorMsg() {
        return this.LIZIZ;
    }

    public C1139710feg() {
        this(-1, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C1139710feg(int i, String str, T t2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = t2;
    }
}
