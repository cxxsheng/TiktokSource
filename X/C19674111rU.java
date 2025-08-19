package X;

import com.bytedance.ies.sve_core.AndroidLifeCycleEffect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* renamed from: X.11rU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19674111rU {
    public final AndroidLifeCycleEffect LIZ;
    public final Function1<InterfaceC19675511ri, InterfaceC19618211iT> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19674111rU) {
            return CheckNpe.checkEqual(((C19674111rU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AndroidEffectBindInfo:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19674111rU(AndroidLifeCycleEffect androidLifeCycleEffect, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1) {
        this.LIZ = androidLifeCycleEffect;
        this.LIZIZ = function1;
    }
}
