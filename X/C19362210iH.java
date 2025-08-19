package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19362210iH {
    public final String LIZ;
    public final View LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19362210iH)) {
            return false;
        }
        C19362210iH c19362210iH = (C19362210iH) obj;
        return Intrinsics.areEqual(this.LIZ, c19362210iH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19362210iH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        View view = this.LIZIZ;
        return iHashCode + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnackBarConfig(leftText=");
        sb.append(this.LIZ);
        sb.append(", parentView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19362210iH() {
        this(null, null);
    }

    public C19362210iH(String str, View view) {
        this.LIZ = str;
        this.LIZIZ = view;
    }
}
