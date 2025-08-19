package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Umg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786630Umg {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TipsPreloadData(url=");
        sb.append(this.LIZ);
        sb.append(", txtColor=");
        sb.append(this.LIZIZ);
        sb.append(", leftMargin=");
        sb.append(this.LIZJ);
        sb.append(", enterTag=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        String str = this.LIZ;
        int iIntValue = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Integer num = this.LIZJ;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return i2 + iIntValue;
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
        if (!Intrinsics.areEqual(C786630Umg.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster.entrance.download.TipsNineHelper.TipsPreloadData");
        C786630Umg c786630Umg = (C786630Umg) obj;
        if (Intrinsics.areEqual(this.LIZ, c786630Umg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c786630Umg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c786630Umg.LIZJ)) {
            return true;
        }
        return false;
    }

    public C786630Umg(String str, String str2, Integer num, String enterTag) {
        Intrinsics.checkNotNullParameter(enterTag, "enterTag");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = enterTag;
    }
}
