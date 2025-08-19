package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.experiment.EnableUserCenterExp;
import com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDbStorage;
import com.ss.android.ugc.aweme.usercenter.internal.logic.UCReportManager;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379750Eny {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        UCReportManager.LIZ.getClass();
        UCReportManager.LIZ();
        Collection<Pair<String, InterfaceC379550Ene<?, ?>>> collectionValues = TableStorageIns.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InterfaceC379550Ene) ((Pair) it.next()).getSecond()).release();
        }
        TableStorageIns.LIZIZ.clear();
    }

    public static void LIZ(String str) {
        Unit unit;
        if (EnableUserCenterExp.LIZ() && str != null) {
            LIZIZ();
            C1787870wW6 c1787870wW6 = (C1787870wW6) UserCenterDbStorage.LIZ.getValue();
            synchronized (c1787870wW6) {
                C379350EnK.LIZIZ("close all db");
                Collection<C380210Eoi> collectionValues = c1787870wW6.LIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                List<C380210Eoi> list = CollectionsKt___CollectionsKt.toList(collectionValues);
                c1787870wW6.LIZ.clear();
                for (C380210Eoi c380210Eoi : list) {
                    if (c380210Eoi == null) {
                        unit = null;
                    } else {
                        try {
                            c380210Eoi.LIZIZ();
                            unit = Unit.INSTANCE;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.db.use19", "cloal", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(unit);
                }
            }
            UserCenterDbStorage.LIZ(str);
        }
    }
}
