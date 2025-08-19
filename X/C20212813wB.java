package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13wB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20212813wB {
    public final boolean LIZ = true;
    public final String LIZIZ = "click_button_icon";
    public final String LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20212813wB)) {
            return false;
        }
        C20212813wB c20212813wB = (C20212813wB) obj;
        return this.LIZ == c20212813wB.LIZ && Intrinsics.areEqual(this.LIZIZ, c20212813wB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20212813wB.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToRecommendPageEvent(aBoolean=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
