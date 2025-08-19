package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21247917yk implements InterfaceC21252217zR {
    public final String LIZ;
    public final int LIZIZ;
    public final InterfaceC263170ACy LIZJ;
    public final Function0<InterfaceC21248117ym<?>> LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC21252217zR
    public final String getName() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21252217zR
    public final int getTag() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC21252217zR
    public final InterfaceC263170ACy getType() {
        return this.LIZJ;
    }

    public final InterfaceC21248117ym<?> LIZ() {
        return (InterfaceC21248117ym) this.LJ.getValue();
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final InterfaceC21248117ym<?> LIZIZ() {
        InterfaceC21248117ym<?> interfaceC21248117ymLIZ = LIZ();
        if (interfaceC21248117ymLIZ != null) {
            return interfaceC21248117ymLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("meta must not be null, protoName=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FieldMeta(protoName='");
        sb.append(this.LIZ);
        sb.append("', tag=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(", meta=");
        sb.append(LIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21247917yk)) {
            return false;
        }
        C21247917yk c21247917yk = (C21247917yk) obj;
        if (Intrinsics.areEqual(this.LIZ, c21247917yk.LIZ) && this.LIZIZ == c21247917yk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21247917yk.LIZJ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21247917yk(String protoName, int i, InterfaceC263170ACy type, Function0<? extends InterfaceC21248117ym<?>> function0) {
        Intrinsics.checkNotNullParameter(protoName, "protoName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = protoName;
        this.LIZIZ = i;
        this.LIZJ = type;
        this.LIZLLL = function0;
        this.LJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 18));
    }
}
