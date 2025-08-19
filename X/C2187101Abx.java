package X;

import com.bytedance.ies.logic.model.ProfileNaviCategoryType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Abx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187101Abx implements InterfaceC2187131Ac0 {
    public static final /* synthetic */ int LJIILL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final ProfileNaviCategoryType LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final ArrayList<InterfaceC2186311Aag> LJFF;
    public C2187221Ac9 LJI;
    public final ArrayList<C2186131AaO> LJII;
    public String LJIIIIZZ;
    public final ArrayList<C2187141Ac1> LJIIIZ;
    public List<String> LJIIJ;
    public List<String> LJIIJJI;
    public List<String> LJIIL;
    public List<String> LJIILIIL;
    public boolean LJIILJJIL;

    @Override // X.InterfaceC2187131Ac0
    public final ArrayList<C2186131AaO> LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC2187131Ac0
    public final C2187221Ac9 LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC2187131Ac0
    public final boolean LIZJ() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC2187131Ac0
    public final List<String> LIZLLL() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC2187131Ac0
    public final List<String> LJ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC2187131Ac0
    public final List<String> LJFF() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC2187131Ac0
    public final ArrayList<C2187141Ac1> LJI() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC2187131Ac0
    public final List<String> LJII() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC2187131Ac0
    public final boolean LJIIIIZZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC2187131Ac0
    public final ArrayList<InterfaceC2186311Aag> getEffects() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2187131Ac0
    public final String getGroupId() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC2187131Ac0
    public final String getKey() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2187131Ac0
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2187131Ac0
    public final ProfileNaviCategoryType getType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2187131Ac0
    public final void LJIIIZ(C2187221Ac9 c2187221Ac9) {
        this.LJI = c2187221Ac9;
    }

    public C2187101Abx(String key, String name, ProfileNaviCategoryType type, String tabKey, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        this.LIZ = key;
        this.LIZIZ = name;
        this.LIZJ = type;
        this.LIZLLL = tabKey;
        this.LJ = z;
        this.LJFF = new ArrayList<>();
        new HashMap();
        this.LJII = new ArrayList<>();
        this.LJIIIZ = new ArrayList<>();
        this.LJIIJ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIJJI = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIL = CollectionsKt__CollectionsKt.emptyList();
        this.LJIILIIL = CollectionsKt__CollectionsKt.emptyList();
    }
}
