package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC612920NuB extends AbstractC608220Nmb {
    public C612990NuI e;
    public C612250Nt6 f;
    public C609240NoF g;
    public C02M8 h;

    public boolean LIZIZ() {
        if (this.e != null && this.f == null && this.g == null) {
            return true;
        }
        return false;
    }

    public AbstractC612920NuB(int i) {
        super(i);
    }

    @Override // X.InterfaceC609260NoH
    public <T> T LIZ(C609280NoJ<T> elementKey) {
        T t2;
        Intrinsics.checkNotNullParameter(elementKey, "elementKey");
        if (Intrinsics.areEqual(elementKey, C613050NuO.LIZ)) {
            t2 = (T) this.e;
            if (t2 == null) {
                return null;
            }
            return t2;
        }
        if (Intrinsics.areEqual(elementKey, C613040NuN.LIZ)) {
            t2 = (T) this.f;
            if (t2 == null) {
                return null;
            }
        } else if (Intrinsics.areEqual(elementKey, C609270NoI.LIZ)) {
            t2 = (T) this.g;
            if (t2 == null) {
                return null;
            }
        } else if (!Intrinsics.areEqual(elementKey, C613010NuK.LIZ) || (t2 = (T) this.h) == null) {
            return null;
        }
        return t2;
    }
}
