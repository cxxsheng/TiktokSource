package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.173U, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C173U {
    public final InterfaceC20901816k1 LIZ;
    public final String[] LIZIZ = {"manual_pk", "random_pk", "non_connection_screen"};

    public static C173V LIZLLL() {
        C20940816qJ c20940816qJ = C20940816qJ.LIZ;
        c20940816qJ.getClass();
        return (C173V) C20940816qJ.LJIIJJI.getValue(c20940816qJ, C20940816qJ.LIZIZ[9]);
    }

    public static void LJFF() {
        Preference preference = AnonymousClass1768.LJLILLLLZI;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        List list = (List) preference.getValue(null, kPropertyArr[79]);
        list.add(Double.valueOf(System.currentTimeMillis()));
        preference.setValue(null, kPropertyArr[79], list);
    }

    public C173U(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public static void LJI(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Preference preference = AnonymousClass1768.LJLJI;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        Map map = (Map) preference.getValue(null, kPropertyArr[80]);
        if (map.get(userId) == null) {
            map.put(userId, new ArrayList());
        }
        Object obj = map.get(userId);
        Intrinsics.checkNotNull(obj);
        ((List) obj).add(Double.valueOf(System.currentTimeMillis()));
        preference.setValue(null, kPropertyArr[80], map);
    }

    public static boolean LIZIZ(int i) {
        Preference preference = AnonymousClass1768.LJLIIL;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        Map map = (Map) preference.getValue(null, kPropertyArr[77]);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance()");
        int i2 = new C173W(calendar).LIZ.get(6);
        if (map.get(String.valueOf(i)) == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(String.valueOf(i2));
            map.put(String.valueOf(i), arrayList);
            preference.setValue(null, kPropertyArr[77], map);
            return true;
        }
        List list = (List) map.get(String.valueOf(i));
        Intrinsics.checkNotNull(list);
        if (list.size() > 3 || list.contains(String.valueOf(i2))) {
            return false;
        }
        list.add(String.valueOf(i2));
        preference.setValue(null, kPropertyArr[77], map);
        return true;
    }

    public final boolean LIZ(int i, String str) {
        List list;
        if (!LIZLLL().getControlEnable() || (list = (List) ((Map) AnonymousClass1768.LJLJI.getValue(null, AnonymousClass1768.LIZ[80])).get(str)) == null || list.size() < LIZLLL().getRefuseTimeLimit() || LIZLLL().getRefuseTimeLimit() <= 0) {
            return true;
        }
        double dDoubleValue = ((Number) list.get(list.size() - LIZLLL().getRefuseTimeLimit())).doubleValue();
        double dDoubleValue2 = ((Number) list.get(list.size() - 1)).doubleValue();
        if (System.currentTimeMillis() - dDoubleValue2 >= LIZLLL().getRefuseIntevalDelay() || dDoubleValue2 - dDoubleValue >= LIZLLL().getRefuseInterval()) {
            return true;
        }
        C21198317qk.LIZ(R.string.__res_0x7f119c97, 0);
        LJ(i, 0, "rejection_control", str);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ(int i, int i2, String str) {
        if (!LIZLLL().getControlEnable()) {
            return true;
        }
        Preference preference = AnonymousClass1768.LJLIL;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        long jLongValue = ((Number) preference.getValue(null, kPropertyArr[78])).longValue();
        C20940816qJ c20940816qJ = C20940816qJ.LIZ;
        c20940816qJ.getClass();
        if (!((Boolean) C20940816qJ.LJIIJ.getValue(c20940816qJ, C20940816qJ.LIZIZ[8])).booleanValue() && C946800adX.LIZIZ() - jLongValue < LIZLLL().getStartInterval()) {
            C21198317qk.LIZ(R.string.__res_0x7f119c2c, 0);
            LJ(i, i2, "10s_control", str);
            return false;
        }
        List list = (List) AnonymousClass1768.LJLILLLLZI.getValue(null, kPropertyArr[79]);
        if (list != null) {
            try {
                if (list.size() >= LIZLLL().getEndTimesLimit()) {
                    double dDoubleValue = ((Number) list.get(list.size() - LIZLLL().getEndTimesLimit())).doubleValue();
                    double dDoubleValue2 = ((Number) list.get(list.size() - 1)).doubleValue();
                    if (dDoubleValue2 - dDoubleValue < LIZLLL().getEndTimeInterval() && System.currentTimeMillis() - dDoubleValue2 < LIZLLL().getEndTimeInterval()) {
                        C21198317qk.LIZ(R.string.__res_0x7f119c03, 0);
                        LJ(i, i2, "times_control", str);
                        return false;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.pk.ut.pki", "canstpk", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        AnonymousClass1768.LJLIL.setValue(null, AnonymousClass1768.LIZ[78], Long.valueOf(C946800adX.LIZIZ()));
        return true;
    }

    public final void LJ(int i, int i2, String str, String str2) {
        long j;
        C20903816kL c20903816kLN;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("control_type", str);
        if (i >= 0) {
            j = i;
        } else {
            j = 0;
        }
        if (str2 != null) {
            str2 = null;
        }
        String[] strArr = this.LIZIZ;
        if (i2 < strArr.length && i2 >= 0) {
            linkedHashMap.put("connection_type", strArr[i2]);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C210257179o c210257179oQR = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).QR();
        C20935816pV c20935816pV = new C20935816pV(c210257179oQR);
        c20935816pV.LIZLLL(j);
        c20935816pV.LJ(str2);
        ((ArrayList) c20936016pX.LIZ).add(c210257179oQR.LIZ);
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            c20903816kLN.LJIIL(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_frequency_control_toast_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
