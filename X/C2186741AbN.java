package X;

import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186741AbN {
    public static int LIZIZ;
    public static C2187041Abr LIZJ;
    public static HashMap<String, InterfaceC2187131Ac0> LJ;
    public static Map<String, ? extends InterfaceC2187131Ac0> LJFF;
    public static ProfileNaviUserConfigureModel LJI;
    public static final C2186741AbN LIZ = new C2186741AbN();
    public static final HashMap<Integer, C2187041Abr> LIZLLL = new HashMap<>();

    public final synchronized void LIZ() {
        LIZJ = null;
        LJI = null;
    }

    public final synchronized void LIZIZ(C2187041Abr navi) {
        Intrinsics.checkNotNullParameter(navi, "navi");
        LIZ();
        LIZJ = navi;
        LIZLLL.put(Integer.valueOf(LIZIZ), navi);
    }

    public final synchronized void LIZJ(ProfileNaviUserConfigureModel navi, Function0<Unit> setNaviModelFinish) {
        Intrinsics.checkNotNullParameter(navi, "navi");
        Intrinsics.checkNotNullParameter(setNaviModelFinish, "setNaviModelFinish");
        if (LJFF == null) {
            LJI = navi;
        } else {
            Map<String, ? extends InterfaceC2187131Ac0> map = LJFF;
            Intrinsics.checkNotNull(map);
            LIZIZ(C2187031Abq.LIZ(navi, map));
            if (navi.getUid() != null) {
                setNaviModelFinish.invoke();
            }
        }
    }
}
