package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Hj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453150Hj4 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final View.OnClickListener LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C453150Hj4) {
            return CheckNpe.checkEqual(((C453150Hj4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemButton:%s,%s,%s", LIZ());
    }

    public C453150Hj4(String str, boolean z, View.OnClickListener onClickListener) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = onClickListener;
    }
}
