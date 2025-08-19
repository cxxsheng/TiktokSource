package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186131AaO implements InterfaceC2186101AaL {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC2187131Ac0 LIZJ;
    public final List<String> LIZLLL;

    @Override // X.InterfaceC2186101AaL
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2186101AaL
    public final InterfaceC2187131Ac0 getCategory() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2186101AaL
    public final String getKey() {
        return this.LIZ;
    }

    public C2186131AaO(String key, String thumbnail, C2187101Abx category, List showForUids) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(showForUids, "showForUids");
        this.LIZ = key;
        this.LIZIZ = thumbnail;
        this.LIZJ = category;
        this.LIZLLL = showForUids;
    }
}
