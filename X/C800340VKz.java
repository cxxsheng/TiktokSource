package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AccountDepeService;
import com.ss.android.ugc.aweme.login.depenimpl.AccountDepeImpl;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800340VKz {
    @JvmStatic
    public static void LIZ(Bundle bundle) {
        if (!C0VIY.LIZ.isEmpty()) {
            try {
                C0VIY.LIZ.remove(0).LIZ(bundle);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.log4.acc27", "runexactaflog", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th);
                LIZ(bundle);
                return;
            }
        }
        Iterator<C0VL0> it = C0VIY.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onComplete();
        }
        C0VIY.LIZIZ.clear();
    }

    @JvmStatic
    public static void LIZIZ(Bundle bundle) {
        AccountDepeService accountDepeServiceLIZIZ;
        List<C0VL1> arrayList;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AccountDepeService.class, false);
        if (serviceFromMap != null) {
            accountDepeServiceLIZIZ = (AccountDepeService) serviceFromMap;
        } else {
            accountDepeServiceLIZIZ = AccountDepeImpl.LIZIZ();
        }
        List<C0VL1> listLIZ = accountDepeServiceLIZIZ.LIZ(bundle);
        AccountLog.LIZJ("AccountAction", "start action after login");
        if (listLIZ == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ)) == null) {
            arrayList = new ArrayList<>();
        }
        C0VIY.LIZ = arrayList;
        Iterator<C0VL0> it = C0VIY.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onStart();
        }
        LIZ(bundle);
    }
}
