package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925480a59 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("support_entrances")
    public final String[] LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSearchUniversalBottomBarConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", supportEntrances=");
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

    public C925480a59() {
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
        if (!Intrinsics.areEqual(C925480a59.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.widget.bottomsearch.LiveSearchUniversalBottomBarConfig");
        C925480a59 c925480a59 = (C925480a59) obj;
        if (this.LIZ != c925480a59.LIZ) {
            return false;
        }
        String[] strArr = this.LIZIZ;
        if (strArr != null) {
            String[] strArr2 = c925480a59.LIZIZ;
            if (strArr2 == null || !Arrays.equals(strArr, strArr2)) {
                return false;
            }
        } else if (c925480a59.LIZIZ != null) {
            return false;
        }
        return true;
    }

    public C925480a59(boolean z, String[] strArr) {
        this.LIZ = z;
        this.LIZIZ = strArr;
    }
}
