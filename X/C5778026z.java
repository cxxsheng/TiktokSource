package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.026z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5778026z {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("white_list")
    public final String[] LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansCountWhitListModel(enable=");
        sb.append(this.LIZ);
        sb.append(", whiteList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public C5778026z() {
        this(false, new String[0]);
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = i * 31;
        String[] strArr = this.LIZIZ;
        if (strArr != null) {
            iHashCode = Arrays.hashCode(strArr);
        } else {
            iHashCode = 0;
        }
        return i2 + iHashCode;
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
        if (!Intrinsics.areEqual(C5778026z.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.settings.FansCountWhitListModel");
        C5778026z c5778026z = (C5778026z) obj;
        if (this.LIZ != c5778026z.LIZ) {
            return false;
        }
        String[] strArr = this.LIZIZ;
        if (strArr != null) {
            String[] strArr2 = c5778026z.LIZIZ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (c5778026z.LIZIZ != null) {
            return false;
        }
        return true;
    }

    public C5778026z(boolean z, String[] strArr) {
        this.LIZ = z;
        this.LIZIZ = strArr;
    }
}
