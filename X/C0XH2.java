package X;

import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XH2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XH2<Key> {
    public Key LIZ;
    public Key LIZIZ;
    public volatile EzPagingLoadType LIZJ;
    public EzPagingLoadType LIZLLL;
    public final C2321831Fnm LJ;

    public final boolean LIZ() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public C0XH2() {
        C2321781Fnh trace = C2321781Fnh.LIZ;
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.LJ = new C2321831Fnm(trace);
    }

    public final void LIZJ(Key key, Key key2) {
        this.LIZIZ = key;
        this.LIZ = key2;
    }
}
