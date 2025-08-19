package X;

import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11VT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11VT implements Comparable<C11VT> {
    public final C11RP a;
    public final IAirCompressInterceptCallback b;
    public final int c;

    public final int hashCode() {
        String str;
        Object[] objArr = new Object[2];
        C11RP c11rp = this.a;
        String str2 = null;
        if (c11rp != null) {
            str = c11rp.LJI;
        } else {
            str = null;
        }
        objArr[0] = str;
        if (c11rp != null) {
            str2 = c11rp.LIZJ;
        }
        objArr[1] = str2;
        return Objects.hash(objArr);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AirCompressTask downloadUrl = ");
        C11RP c11rp = this.a;
        String str2 = null;
        if (c11rp != null) {
            str = c11rp.LJI;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", fileName = ");
        C11RP c11rp2 = this.a;
        if (c11rp2 != null) {
            str2 = c11rp2.LIZJ;
        }
        sb.append(str2);
        sb.append(", restoreFrom = ");
        sb.append(this.c);
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C11VT c11vt) {
        C11VT other = c11vt;
        Intrinsics.checkNotNullParameter(other, "other");
        return other.c - this.c;
    }

    public final boolean equals(Object obj) {
        String str;
        C11VT c11vt;
        C11RP c11rp;
        String str2;
        String str3;
        if (obj instanceof C11VT) {
            C11RP c11rp2 = this.a;
            String str4 = null;
            if (c11rp2 != null && (str = c11rp2.LJI) != null && str.length() != 0 && (c11rp = (c11vt = (C11VT) obj).a) != null && (str2 = c11rp.LJI) != null && str2.length() != 0) {
                C11RP c11rp3 = this.a;
                if (c11rp3 != null) {
                    str3 = c11rp3.LJI;
                } else {
                    str3 = null;
                }
                C11RP c11rp4 = c11vt.a;
                if (c11rp4 != null) {
                    str4 = c11rp4.LJI;
                }
                return Intrinsics.areEqual(str3, str4);
            }
        }
        return false;
    }

    public C11VT(int i, C11RP c11rp, IAirCompressInterceptCallback iAirCompressInterceptCallback) {
        this.a = c11rp;
        this.b = iAirCompressInterceptCallback;
        this.c = i;
    }
}
