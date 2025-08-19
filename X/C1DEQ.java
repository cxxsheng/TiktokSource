package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEQ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEQ {
    public static final Keva LIZ = Keva.getRepo("general_boot_landing");

    public static List LIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C1DEP c1depLIZIZ = LIZIZ(uid);
        if (c1depLIZIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<C1DEZ> listLJ = c1depLIZIZ.LJ();
        if (listLJ != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            for (C1DEZ c1dez : listLJ) {
                c1dez.LJI = c1depLIZIZ.LIZIZ();
                arrayList.add(c1dez);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static C1DEP LIZIZ(String uid) {
        boolean z;
        Object objCreateFailure;
        String strLJFF;
        Intrinsics.checkNotNullParameter(uid, "uid");
        String string = LIZ.getString("general_boot_landing_strategy", "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            GsonUtil gsonUtil = GsonUtil.LIZ;
            objCreateFailure = (C1DEP) GsonUtil.LIZ(string, new TypeToken<C1DEP>() { // from class: X.1BaL
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mai.lan2.new21.gen50", "ggenlanstr3ali", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String msg = O.C("getGeneralLandingStrategies ", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1BSH.LIZIZ.LIZ("GeneralBootLandingDataStore", msg);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1DEP c1dep = (C1DEP) objCreateFailure;
        if (c1dep != null) {
            strLJFF = c1dep.LJFF();
        } else {
            strLJFF = null;
        }
        if (!Intrinsics.areEqual(strLJFF, uid)) {
            return null;
        }
        return c1dep;
    }

    public static void LIZJ(String uid, C1DEP strategy) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Keva keva = LIZ;
        keva.storeInt("current_landing_count", 0);
        strategy.LJII(uid);
        GsonUtil.LIZ.getClass();
        keva.storeString("general_boot_landing_strategy", GsonUtil.LIZIZ(strategy));
    }
}
