package X;

import android.app.Application;
import android.graphics.drawable.Drawable;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mIR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395000mIR {
    public static int LIZIZ(C0RDW id, int i, InterfaceC696430RDi positionProvider) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        int iC4 = positionProvider.C4(id);
        if (iC4 >= 0 && iC4 != id.getOrdinal()) {
            return iC4;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1395010mIS LIZ(AbsToolbarItemConfiguration config, InterfaceC696430RDi positionProvider, InterfaceC1394870mIE sectionProvider) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        Intrinsics.checkNotNullParameter(sectionProvider, "sectionProvider");
        config.LJIJI();
        Integer numValueOf = (Integer) config.b.getValue();
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(config.LJJIII());
            config.LIZJ(numValueOf.intValue(), false);
        }
        C0RDW c0rdwLJJIJIL = config.LJJIJIL();
        int iLIZIZ = LIZIZ(c0rdwLJJIJIL, c0rdwLJJIJIL.getOrdinal(), positionProvider);
        ToolbarSection toolbarSectionLIZ = sectionProvider.LIZ(c0rdwLJJIJIL);
        int iLJJIJIIJI = config.LJJIJIIJI();
        C2226908hE c2226908hELJJIJIIJIL = config.LJJIJIIJIL();
        Drawable drawableLJJIJ = config.LJJIJ();
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        CharSequence charSequenceLJJIZ = config.LJJIZ(config.LJJJ(), application);
        Application application2 = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
        return new C1395010mIS(c0rdwLJJIJIL, iLIZIZ, iLJJIJIIJI, c2226908hELJJIJIIJIL, drawableLJJIJ, charSequenceLJJIZ, config.LJJIIJ(config.LJJIIZI(), application2), config.LJJIL(), config.LJJIJLIJ(), config.LJIILJJIL(), config.LJJIIJZLJL(), config.LJJIIZ(), config.LJFF(), toolbarSectionLIZ, numValueOf.intValue(), config.LJIIZILJ(), config.LJ(), config.LJJIJL());
    }
}
