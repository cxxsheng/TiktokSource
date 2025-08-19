package X;

import com.bytedance.ies.sve_core.WidgetEffect;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;

/* renamed from: X.11rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19674011rT {
    public final WidgetEffect LIZ;
    public final Function1<InterfaceC19675511ri, InterfaceC19618211iT> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19674011rT) {
            return CheckNpe.checkEqual(((C19674011rT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetEffectBindInfo:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19674011rT(WidgetEffect widgetEffect, Function1<? super InterfaceC19675511ri, ? extends InterfaceC19618211iT> function1) {
        this.LIZ = widgetEffect;
        this.LIZIZ = function1;
    }
}
