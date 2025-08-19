package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.util.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18N3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18N3 {
    public static C18N7 LIZJ;
    public static final List<C18N8> LIZ = new ArrayList();
    public static final List<C18N6> LIZIZ = new ArrayList();
    public static final Integer LIZLLL = AnnieConfigSettingKeys.LIVE_HYBRID_ALOG_INTERVAL_TIME.LIZ();

    public static void LIZIZ(C18N5 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZJ(new C18N6(null, params, false, params.LIZ, 13));
    }

    public static void LIZJ(C18N6 c18n6) {
        if (c18n6.LIZLLL) {
            Integer intervalTime = LIZLLL;
            Intrinsics.checkNotNullExpressionValue(intervalTime, "intervalTime");
            if (intervalTime.intValue() > 0 && ThreadUtils.LIZIZ()) {
                ((ArrayList) LIZIZ).add(c18n6);
                if (LIZJ == null) {
                    C18N7 c18n7 = new Runnable() { // from class: X.18N7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            final ArrayList arrayList = new ArrayList();
                            List<C18N6> list = C18N3.LIZIZ;
                            arrayList.addAll(list);
                            ((ArrayList) list).clear();
                            Schedulers.single().scheduleDirect(new Runnable() { // from class: X.18N4
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    for (C18N6 c18n62 : arrayList) {
                                        List<C18N8> list2 = C18N3.LIZ;
                                        C18N5 c18n5 = c18n62.LIZ;
                                        if (c18n5 != null) {
                                            C18N3.LIZLLL(c18n5);
                                        }
                                        C18N5 c18n52 = c18n62.LIZIZ;
                                        if (c18n52 != null && C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
                                            LogLevel logLevel = c18n52.LIZIZ;
                                            int[] iArr = C21312818Lz.LIZ;
                                            logLevel.ordinal();
                                        }
                                        Iterator it = ((ArrayList) C18N3.LIZ).iterator();
                                        while (it.hasNext()) {
                                            ((C18N8) it.next()).LIZ();
                                        }
                                    }
                                }
                            });
                            C18N3.LIZJ = null;
                        }
                    };
                    LIZJ = c18n7;
                    ThreadUtils.LIZ().postDelayed(c18n7, intervalTime.intValue());
                    return;
                }
                return;
            }
        }
        C18N5 c18n5 = c18n6.LIZ;
        if (c18n5 != null) {
            LIZLLL(c18n5);
        }
        C18N5 c18n52 = c18n6.LIZIZ;
        if (c18n52 != null && C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            LogLevel logLevel = c18n52.LIZIZ;
            int[] iArr = C21312818Lz.LIZ;
            logLevel.ordinal();
        }
        Iterator<C18N8> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public static void LIZLLL(C18N5 c18n5) {
        Throwable th;
        int i = C21312818Lz.LIZ[c18n5.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LIZIZ(c18n5);
                    return;
                }
                return;
            } else {
                if (c18n5.LIZJ != null) {
                    ((InterfaceC1483520obD) Annie.LJIIIZ(InterfaceC1483520obD.class, "host")).e(c18n5.LIZ, c18n5.LIZJ);
                    return;
                }
                if (c18n5.LIZLLL == null) {
                    return;
                }
                InterfaceC1483520obD interfaceC1483520obD = (InterfaceC1483520obD) Annie.LJIIIZ(InterfaceC1483520obD.class, "host");
                String str = c18n5.LIZ;
                String str2 = c18n5.LIZLLL;
                Intrinsics.checkNotNull(str2);
                interfaceC1483520obD.e(str, str2);
                return;
            }
        }
        InterfaceC1483520obD interfaceC1483520obD2 = (InterfaceC1483520obD) Annie.LJIIIZ(InterfaceC1483520obD.class, "host");
        String str3 = c18n5.LIZ;
        String message = c18n5.LIZLLL;
        if (message == null && ((th = c18n5.LIZJ) == null || (message = th.getMessage()) == null)) {
            message = "";
        }
        interfaceC1483520obD2.i(str3, message);
    }

    public static void LIZ(C18N5 params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
            LIZJ(new C18N6(params, params, z, params.LIZ, 4));
        } else {
            LIZJ(new C18N6(params, null, z, params.LIZ, 6));
        }
    }
}
