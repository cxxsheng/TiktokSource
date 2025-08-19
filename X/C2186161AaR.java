package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186161AaR implements InterfaceC2186311Aag {
    public final String LIZ;
    public String LIZIZ;
    public final InterfaceC2187131Ac0 LIZJ;
    public final Effect LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC2186311Aag
    public final Effect LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2186101AaL
    public final String LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC2186101AaL
    public final InterfaceC2187131Ac0 getCategory() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2186101AaL
    public final String getKey() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2186311Aag
    public final String getPath() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2186311Aag
    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public C2186161AaR(String key, String path, InterfaceC2187131Ac0 interfaceC2187131Ac0, Effect baseEffect, String thumbnail) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(baseEffect, "baseEffect");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        this.LIZ = key;
        this.LIZIZ = path;
        this.LIZJ = interfaceC2187131Ac0;
        this.LIZLLL = baseEffect;
        this.LJ = thumbnail;
    }
}
