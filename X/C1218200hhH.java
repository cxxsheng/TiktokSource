package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218200hhH {

    @SerializedName("flag")
    public final String LIZ;

    @SerializedName("keys")
    public String[] LIZIZ;

    @SerializedName("intent")
    public String LIZJ;

    @SerializedName("text")
    public String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSearchConfig(flag=");
        sb.append(this.LIZ);
        sb.append(", keys=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", intent=");
        sb.append(this.LIZJ);
        sb.append(", text=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String[] LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1218200hhH() {
        this("default", null, "其他", "识别图片");
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.LIZ;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String[] strArr = this.LIZIZ;
        if (strArr != null) {
            iHashCode2 = Arrays.hashCode(strArr);
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.LIZLLL;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        }
        return i3 + iHashCode4;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1218200hhH.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.search_picture.ab.VSearchConfig");
        C1218200hhH c1218200hhH = (C1218200hhH) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1218200hhH.LIZ)) {
            return false;
        }
        String[] strArr = this.LIZIZ;
        if (strArr != null) {
            String[] strArr2 = c1218200hhH.LIZIZ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (c1218200hhH.LIZIZ != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZJ, c1218200hhH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1218200hhH.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C1218200hhH(String str, String[] strArr, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = strArr;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
