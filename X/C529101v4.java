package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.01v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C529101v4 {
    public final Activity LIZ;
    public final Fragment LIZIZ = null;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final Function3<Boolean, String[], String[], Unit> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C529101v4) {
            return CheckNpe.checkEqual(((C529101v4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimonPermissionRequest:%s,%s,%s,%s,%s", LIZ());
    }

    public C529101v4(Activity activity, String str, List list, Function3 function3) {
        this.LIZ = activity;
        this.LIZJ = str;
        this.LIZLLL = list;
        this.LJ = function3;
    }
}
