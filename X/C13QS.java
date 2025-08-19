package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13QS, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QS implements C13QJ {
    public static final C13QS LIZ = new C13QS();

    @Override // X.C13QJ
    public final long LIZIZ() {
        return 0L;
    }

    @Override // X.C13QJ
    public final long LIZJ() {
        return 0L;
    }

    @Override // X.C13QJ
    public final C13QJ LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this;
    }

    @Override // X.C13QJ
    public final String key() {
        return "";
    }

    public final String toString() {
        return "NoCache";
    }

    @Override // X.C13QJ
    public final float LIZLLL() {
        return C13QP.LIZ(this);
    }

    @Override // X.C13QJ
    public final boolean LJFF() {
        return C13QP.LIZIZ(this);
    }

    @Override // X.C13QJ
    public final List<C13QJ> children() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C13QJ
    public final boolean isCached() {
        return C13QP.LIZJ(this);
    }
}
