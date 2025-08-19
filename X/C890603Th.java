package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.ICommercializeAutoPlayDepend;
import com.ss.android.ugc.aweme.commercialize.utils.CommercializeAutoPlayDepend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C890603Th implements InterfaceC215167192k {
    public static final C890603Th LIZ = new C890603Th();
    public static boolean LIZIZ;

    @Override // X.InterfaceC215167192k
    public final void LIZIZ() {
        LIZIZ = false;
    }

    @Override // X.InterfaceC215167192k
    public final void LIZJ(FragmentActivity activity, String aid, String enterFrom) {
        ICommercializeAutoPlayDepend iCommercializeAutoPlayDependLIZIZ;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZIZ) {
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeAutoPlayDepend.class, false);
        if (serviceFromMap != null) {
            iCommercializeAutoPlayDependLIZIZ = (ICommercializeAutoPlayDepend) serviceFromMap;
        } else {
            iCommercializeAutoPlayDependLIZIZ = CommercializeAutoPlayDepend.LIZIZ();
        }
        if (iCommercializeAutoPlayDependLIZIZ != null && iCommercializeAutoPlayDependLIZIZ.LIZ(activity, aid, enterFrom)) {
            LIZIZ = true;
        }
    }
}
