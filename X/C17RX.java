package X;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17RX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17RX {
    public static C21071117Ra LIZ;
    public static final HashMap<String, C21071117Ra> LIZIZ = new HashMap<>();

    public static boolean LIZIZ(String lotteryType) {
        Intrinsics.checkNotNullParameter(lotteryType, "lotteryType");
        if (LIZIZ.get(lotteryType) != null) {
            return true;
        }
        return false;
    }

    public static void LIZ(C21072517Ro c21072517Ro) {
        String string;
        Object objCreateFailure;
        C21071117Ra c21071117Ra;
        int i;
        InterfaceC1162704Zy<? extends InterfaceC1476180oPN> interfaceC1162704ZyVH0;
        InterfaceC1476180oPN value;
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        if (c21072517Ro == null) {
            return;
        }
        ReadOnlyProperty readOnlyProperty = C21071917Ri.LJ;
        KProperty<?>[] kPropertyArr = C21071917Ri.LIZ;
        if (readOnlyProperty.getValue(null, kPropertyArr[3]) != null && ((ArrayList) readOnlyProperty.getValue(null, kPropertyArr[3])).size() > 0) {
            Iterator it = ((ArrayList) readOnlyProperty.getValue(null, kPropertyArr[3])).iterator();
            while (it.hasNext()) {
                C21071117Ra c21071117Ra2 = (C21071117Ra) it.next();
                if (!TextUtils.isEmpty(c21071117Ra2.LIZ)) {
                    String str = c21071117Ra2.LIZ;
                    Integer numValueOf = Integer.valueOf(c21072517Ro.LIZLLL);
                    if (numValueOf == null) {
                        C17R1 c17r1LJFF = C1635900sYz.LJFF();
                        if (c17r1LJFF != null && (interfaceC1162704ZyVH0 = c17r1LJFF.VH0()) != null && (value = interfaceC1162704ZyVH0.getValue()) != null && (state = value.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
                            i = c21072517RoLIZ.LIZLLL;
                        } else {
                            i = 0;
                        }
                        string = String.valueOf(i);
                    } else {
                        string = numValueOf.toString();
                    }
                    if (TextUtils.equals(str, string)) {
                        LIZ = c21071117Ra2;
                        String str2 = c21072517Ro.LJIIIZ;
                        if (str2 != null) {
                            try {
                                Object objFromJson = GsonHelper.get().fromJson(str2, C17RZ.class);
                                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                                C17RZ c17rz = (C17RZ) objFromJson;
                                C21071417Rd c21071417Rd = c17rz.LIZ;
                                if (c21071417Rd != null && (c21071117Ra = LIZ) != null) {
                                    Intrinsics.checkNotNull(c21071117Ra);
                                    c21071117Ra.LIZIZ = c21071417Rd;
                                }
                                C21071317Rc c21071317Rc = c17rz.LIZIZ;
                                if (c21071317Rc != null) {
                                    C21071117Ra c21071117Ra3 = LIZ;
                                    if (c21071117Ra3 != null) {
                                        Intrinsics.checkNotNull(c21071117Ra3);
                                        c21071117Ra3.LIZJ = c21071317Rc;
                                    }
                                    objCreateFailure = Unit.INSTANCE;
                                } else {
                                    objCreateFailure = null;
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.lot1.lot16", "hdytycon", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Result.m1865boximpl(objCreateFailure);
                        }
                        LIZIZ.put(c21071117Ra2.LIZ, LIZ);
                    }
                }
            }
        }
    }
}
