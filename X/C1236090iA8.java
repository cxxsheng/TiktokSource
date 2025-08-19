package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.dep.SecRulerAdapter;
import com.bytedance.squirtle.security.inlet.ExportedComposeHelper;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iA8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236090iA8 {
    public static boolean LIZ = true;
    public static boolean LIZIZ = true;
    public static final CopyOnWriteArrayList<C1236110iAA> LIZJ = new CopyOnWriteArrayList<>();
    public static ScheduledFuture<?> LIZLLL;

    public static void LIZLLL() {
        ScheduledFuture<?> scheduledFuture = LIZLLL;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            LIZLLL = ThreadUtils.LJFF.schedule(new Runnable() { // from class: X.02S4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C1236090iA8.LIZJ();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.inlet.mon.ExportedComposeCollector$sendPendingTask$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }, 5000L, TimeUnit.MILLISECONDS);
        }
    }

    public static void LIZJ() {
        AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
        if (!C721202kx.LJI() && LIZJ.size() > 0) {
            LIZLLL();
            return;
        }
        CopyOnWriteArrayList<C1236110iAA> copyOnWriteArrayList = LIZJ;
        if (copyOnWriteArrayList.size() > 0) {
            List<C1236110iAA> list = CollectionsKt___CollectionsKt.toList(copyOnWriteArrayList);
            copyOnWriteArrayList.clear();
            for (C1236110iAA msg : list) {
                Intrinsics.checkExpressionValueIsNotNull(msg, "msg");
                LIZ(msg);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.HashMap, java.util.LinkedHashMap, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C1236110iAA r6) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1236090iA8.LIZ(X.0iAA):void");
    }

    public static void LIZIZ(C1236100iA9 c1236100iA9) {
        Bundle bundleLIZ;
        String str;
        String scheme;
        String strLIZIZ;
        String encodedPath;
        Map mapLIZIZ = C02G7.LIZIZ(c1236100iA9.LIZLLL);
        List<String> listLIZJ = ExportedComposeHelper.LIZ().LIZJ().LIZJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : mapLIZIZ.entrySet()) {
            if (listLIZJ.isEmpty() || listLIZJ.contains(entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(entry.getKey(), C02G6.LIZ((String) entry.getValue()));
        }
        List<String> listLIZ = ExportedComposeHelper.LIZ().LIZJ().LIZ();
        Intent intent = c1236100iA9.LIZJ;
        if (intent != null) {
            bundleLIZ = C0H25.LIZ(intent);
        } else {
            bundleLIZ = null;
        }
        Pair pairLIZ = C02G7.LIZ(bundleLIZ, listLIZ);
        int i = C1236150iAE.LIZ[c1236100iA9.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        str = "provider";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = "receiver";
                }
            } else {
                str = "service";
            }
        } else {
            str = "activity";
        }
        String str2 = c1236100iA9.LIZIZ;
        String str3 = c1236100iA9.LJ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c1236100iA9.LJFF;
        if (str4 == null) {
            str4 = "";
        }
        Uri uri = c1236100iA9.LIZLLL;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            scheme = "";
        }
        Uri uri2 = c1236100iA9.LIZLLL;
        if (uri2 == null || (strLIZIZ = C5767026o.LIZIZ(uri2)) == null) {
            strLIZIZ = "";
        }
        Uri uri3 = c1236100iA9.LIZLLL;
        if (uri3 == null || (encodedPath = uri3.getEncodedPath()) == null) {
            encodedPath = "";
        }
        String strLIZJ = C1242220iK1.LIZJ(linkedHashMap);
        String strLIZJ2 = C1242220iK1.LIZJ(linkedHashMap2);
        String strLIZJ3 = C1242220iK1.LIZJ(pairLIZ.getFirst());
        String strLIZJ4 = C1242220iK1.LIZJ(pairLIZ.getSecond());
        String str5 = c1236100iA9.LJII;
        if (str5 == null) {
            str5 = "";
        }
        Boolean bool = c1236100iA9.LJIIIIZZ;
        Boolean bool2 = Boolean.TRUE;
        C1236110iAA c1236110iAA = new C1236110iAA(str, str2, str3, str4, scheme, strLIZIZ, encodedPath, strLIZJ, strLIZJ2, strLIZJ3, strLIZJ4, str5, Intrinsics.areEqual(bool, bool2) ? 1 : 0, Intrinsics.areEqual(c1236100iA9.LJIIIZ, bool2) ? 1 : 0, c1236100iA9.LJIIJJI ? 1 : 0, null, c1236100iA9.LJIIJ);
        AtomicBoolean atomicBoolean = SecRulerAdapter.LIZ;
        if (!C721202kx.LJI()) {
            LIZJ.add(c1236110iAA);
            LIZLLL();
        } else {
            LIZ(c1236110iAA);
        }
    }
}
