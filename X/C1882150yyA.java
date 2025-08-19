package X;

import com.bytedance.ies.powerpreload.task.Task;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882150yyA {
    public Task<?> LIZ;
    public final Class<? extends InterfaceC1882230yyI> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1882150yyA) {
            return CheckNpe.checkEqual(((C1882150yyA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskWrapper:%s,%s", LIZ());
    }

    public C1882150yyA(Class<? extends InterfaceC1882230yyI> cls, String str) {
        this.LIZIZ = cls;
        this.LIZJ = str;
    }

    public final boolean LIZIZ(Class<? extends InterfaceC1882230yyI> cls, String str) {
        if (cls == null) {
            if (str != null && str.length() > 0 && Intrinsics.areEqual(str, this.LIZJ)) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(this.LIZIZ, cls) && Intrinsics.areEqual(this.LIZJ, str)) {
            return true;
        }
        return false;
    }
}
