package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19269310Ka {
    public final int LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public Bundle LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19269310Ka)) {
            return false;
        }
        C19269310Ka c19269310Ka = (C19269310Ka) obj;
        return this.LIZ == c19269310Ka.LIZ && Intrinsics.areEqual(this.LIZIZ, c19269310Ka.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19269310Ka.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubTabItemData(tabType=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", tabIcResId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19269310Ka(int i, String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = i;
        this.LIZIZ = tabName;
        this.LIZJ = null;
    }
}
