package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321151Fmg {
    public final String LIZ;
    public final int LIZIZ;
    public final View LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2321151Fmg) {
            return CheckNpe.checkEqual(((C2321151Fmg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GoodsShelfCardPreloadManager$NativeCacheEntity:%s,%s,%s", LIZ());
    }

    public C2321151Fmg(int i, String tag, View view) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = tag;
        this.LIZIZ = i;
        this.LIZJ = view;
    }
}
