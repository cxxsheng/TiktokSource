package X;

import com.ss.android.ugc.aweme.setting.search.SettingSearchRootSectionType;
import com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251651Cxs {
    public final ISettingSearchRegistry LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public SettingSearchRootSectionType LJIIIZ;

    public C2251651Cxs(ISettingSearchRegistry registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.LIZ = registry;
        this.LIZIZ = registry.getId();
        this.LIZJ = registry.getTitle();
        this.LIZLLL = registry.LJ();
        this.LJ = registry.getPageUrl();
        this.LJFF = registry.LJFF();
        registry.LIZLLL();
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
    }
}
