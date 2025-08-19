package X;

import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerPlayInfoHelper;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.1De5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264861De5 implements CoroutineScope {
    public static final C2264861De5 a = new C2264861De5();
    public static final C2264831De2 b = new C2264831De2();
    public static final ICastInnerService c = ICastInnerService.LIZ.getInstance();
    public static final C2264801Ddz d = C2264801Ddz.LIZ;
    public static final CoroutineContext e = Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return e;
    }

    public static void LIZIZ() {
        CastInnerPlayInfoHelper.LIZIZ = null;
        CastInnerDataHelper.LJ = 0;
        ((ArrayList) CastInnerDataHelper.LIZJ).clear();
        ((ArrayList) CastInnerDataHelper.LIZLLL).clear();
        ((ArrayList) CastInnerPlayInfoHelper.LIZ).clear();
    }

    public final AbstractC2264811De0 LIZ(C2264901De9 castParams) {
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        int i = castParams.LJI;
        if (i == 108) {
            return new C2264871De6(castParams);
        }
        if (i != 109 && i != 101) {
            return new C2264851De4(castParams);
        }
        return new C2264851De4(castParams);
    }
}
