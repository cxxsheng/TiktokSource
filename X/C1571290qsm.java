package X;

import com.bytedance.ies.security.web.safe.FlexibleSecStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1571290qsm implements InterfaceC1571450qt2 {
    public final boolean LIZ;
    public final /* synthetic */ FlexibleSecStrategy LIZIZ;

    public C1571290qsm(FlexibleSecStrategy flexibleSecStrategy, boolean z) {
        this.LIZIZ = flexibleSecStrategy;
        this.LIZ = z;
    }

    @Override // X.InterfaceC1571450qt2
    public final String LIZIZ(String url, String scene) {
        C1571440qt1 c1571440qt1;
        C1557280qWB c1557280qWB;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LIZ) {
            return url;
        }
        if (!Intrinsics.areEqual(this.LIZIZ.LIZLLL, url) || (c1571440qt1 = this.LIZIZ.LJ) == null || c1571440qt1.LIZIZ == null || (c1571440qt1 != null && (c1557280qWB = c1571440qt1.LIZIZ) != null && c1557280qWB.LIZJ == 9)) {
            FlexibleSecStrategy flexibleSecStrategy = this.LIZIZ;
            flexibleSecStrategy.LJIIIZ.LIZ(flexibleSecStrategy.LJ(url), url, scene);
            return url;
        }
        return url;
    }

    @Override // X.InterfaceC1571450qt2
    public boolean LIZ(String url, String scene, boolean z) {
        C1571440qt1 c1571440qt1;
        C1557280qWB c1557280qWB;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (this.LIZ) {
            return false;
        }
        C1571440qt1 c1571440qt12 = this.LIZIZ.LJ;
        String str = null;
        if (c1571440qt12 != null) {
            str = c1571440qt12.LIZ;
        }
        if (Intrinsics.areEqual(str, url) && (c1571440qt1 = this.LIZIZ.LJ) != null && c1571440qt1.LIZIZ != null && (c1571440qt1 == null || (c1557280qWB = c1571440qt1.LIZIZ) == null || c1557280qWB.LIZJ != 9)) {
            return false;
        }
        if (z) {
            FlexibleSecStrategy flexibleSecStrategy = this.LIZIZ;
            return flexibleSecStrategy.LJIIIZ.LIZIZ(flexibleSecStrategy.LJ(url), url, scene);
        }
        FlexibleSecStrategy flexibleSecStrategy2 = this.LIZIZ;
        flexibleSecStrategy2.LJIIIZ.LIZ(flexibleSecStrategy2.LJ(url), url, scene);
        return false;
    }
}
