package X;

import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20972416vP<T> {
    public final T LIZ;

    public final String toString() {
        T t2 = this.LIZ;
        if (Intrinsics.areEqual(t2, Boolean.valueOf(t2 instanceof FlexModel))) {
            return C20972216vN.LJ((FlexModel) this.LIZ);
        }
        return String.valueOf(this.LIZ);
    }

    public C20972416vP(T t2) {
        this.LIZ = t2;
    }
}
