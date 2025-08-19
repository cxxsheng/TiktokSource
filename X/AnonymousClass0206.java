package X;

import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0206, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0206 {
    public static final boolean LIZ(EnterMiniMethod enterMiniMethod) {
        Intrinsics.checkNotNullParameter(enterMiniMethod, "<this>");
        if (!MusicABTest.createIMusicABTestbyMonsterPlugin(false).isMiniLunaDefaultPopupShow()) {
            return false;
        }
        String method = enterMiniMethod.getMethod();
        EnterMiniMethod.Companion.getClass();
        if (Intrinsics.areEqual(method, EnterMiniMethod.ACTIVITY.getMethod())) {
            return false;
        }
        List<String> listLIZJ = C3239017i.LIZ().LIZJ();
        if (listLIZJ != null && !listLIZJ.isEmpty()) {
            if (!C3239017i.LIZ().LIZJ().contains(enterMiniMethod.getMethod())) {
                return false;
            }
            return AnonymousClass0204.LIZ();
        }
        return AnonymousClass0204.LIZ();
    }
}
