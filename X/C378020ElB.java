package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.localize.LocalizeInitServiceImpl;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeDependencySpi;

/* renamed from: X.0ElB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378020ElB implements ILocalizeDependencySpi {
    public static final C378020ElB LIZIZ = new C378020ElB();
    public final /* synthetic */ ILocalizeDependencySpi LIZ;

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDependencySpi
    public final InterfaceC377150Ejm getAbility() {
        return this.LIZ.getAbility();
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDependencySpi
    public final InterfaceC376710Ej4 settings() {
        return this.LIZ.settings();
    }

    public C378020ElB() {
        ILocalizeDependencySpi iLocalizeDependencySpiLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalizeDependencySpi.class, false);
        if (serviceFromMap != null) {
            iLocalizeDependencySpiLIZ = (ILocalizeDependencySpi) serviceFromMap;
        } else {
            iLocalizeDependencySpiLIZ = LocalizeInitServiceImpl.LIZ();
        }
        this.LIZ = iLocalizeDependencySpiLIZ;
    }
}
