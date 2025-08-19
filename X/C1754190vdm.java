package X;

import com.bytedance.librarian.Librarian;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0vdm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754190vdm {
    public static final C1754190vdm LIZ = new C1754190vdm();
    public static boolean LIZIZ;

    public final void LIZ() {
        if (!LIZIZ) {
            synchronized (this) {
                if (LIZIZ) {
                    return;
                }
                PlatformAbility.LIZIZ.getHostEnv().LIZ();
                Librarian.LIZLLL("wcdb2");
                IMLog2.LJIIJ(IMModuleTag.WCDB2, "load WCDB2.x so success", null);
                LIZIZ = true;
            }
        }
    }
}
