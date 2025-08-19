package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ac1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187141Ac1 implements InterfaceC2186101AaL {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC2187131Ac0 LIZJ;
    public final Effect LIZLLL;
    public final int LJ;
    public final ArrayList<InterfaceC2186311Aag> LJFF;
    public final ArrayList<C2186131AaO> LJI;
    public final ArrayList<C2187081Abv> LJII;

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

    public C2187141Ac1(String key, String thumbnail, InterfaceC2187131Ac0 category, Effect baseEffect, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(baseEffect, "baseEffect");
        this.LIZ = key;
        this.LIZIZ = thumbnail;
        this.LIZJ = category;
        this.LIZLLL = baseEffect;
        this.LJ = i;
        this.LJFF = new ArrayList<>();
        this.LJI = new ArrayList<>();
        this.LJII = new ArrayList<>();
    }
}
