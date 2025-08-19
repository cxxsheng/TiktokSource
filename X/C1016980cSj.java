package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016980cSj {
    public final String LIZ;
    public final String LIZIZ;
    public final Bundle LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1016980cSj)) {
            return false;
        }
        C1016980cSj c1016980cSj = (C1016980cSj) obj;
        return Intrinsics.areEqual(this.LIZ, c1016980cSj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1016980cSj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1016980cSj.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Bundle bundle = this.LIZJ;
        return iHashCode + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeSwitchInfo(fromPage=");
        sb.append(this.LIZ);
        sb.append(", toPage=");
        sb.append(this.LIZIZ);
        sb.append(", args=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1016980cSj(String str, String toPage, Bundle bundle) {
        Intrinsics.checkNotNullParameter(toPage, "toPage");
        this.LIZ = str;
        this.LIZIZ = toPage;
        this.LIZJ = bundle;
    }
}
