package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.delegate.OrderLogisticsDelegateV2;
import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model.OrderLogisticsData;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Axr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200681Axr implements InterfaceC2200781Ay1, InterfaceC2185861AZx {
    public static final C2200681Axr LIZ = new C2200681Axr();
    public static final List<InterfaceC2200701Axt> LIZIZ = new CopyOnWriteArrayList();
    public static final InterfaceC2200691Axs LIZJ;
    public static C2200711Axu LIZLLL;
    public static final Set<String> LJ;

    static {
        InterfaceC2200691Axs c2200741Axx;
        Object obj = Boolean.TRUE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_order_new_counter", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getNEW_COUNTER", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (((Boolean) obj).booleanValue()) {
            c2200741Axx = new OrderLogisticsDelegateV2(LIZ);
        } else {
            c2200741Axx = new C2200741Axx(LIZ);
        }
        LIZJ = c2200741Axx;
        LJ = new LinkedHashSet();
    }

    public static void LIZJ(InterfaceC2200701Axt interfaceC2200701Axt) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZIZ;
        if (!copyOnWriteArrayList.contains(interfaceC2200701Axt)) {
            copyOnWriteArrayList.add(interfaceC2200701Axt);
            C2200711Axu c2200711Axu = LIZLLL;
            if (c2200711Axu != null && interfaceC2200701Axt != null) {
                interfaceC2200701Axt.LJIILL(c2200711Axu);
            }
        }
    }

    public static void LJ(InterfaceC2200701Axt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZIZ;
        if (copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.remove(listener);
        }
    }

    @Override // X.InterfaceC2185861AZx
    public final void LIZ(OrderLogisticsData message) {
        InterfaceC2200701Axt interfaceC2200701Axt;
        Intrinsics.checkNotNullParameter(message, "message");
        C2200711Axu c2200711Axu = new C2200711Axu(null, message, 1);
        LIZLLL = c2200711Axu;
        int size = ((CopyOnWriteArrayList) LIZIZ).size();
        for (int i = 0; i < size; i++) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZIZ;
            if (i < copyOnWriteArrayList.size() && (interfaceC2200701Axt = (InterfaceC2200701Axt) copyOnWriteArrayList.get(i)) != null) {
                interfaceC2200701Axt.LJIILL(c2200711Axu);
            }
        }
    }

    @Override // X.InterfaceC2200781Ay1
    public final void LIZIZ(OrderMessage message) {
        InterfaceC2200701Axt interfaceC2200701Axt;
        Intrinsics.checkNotNullParameter(message, "message");
        C2200711Axu c2200711Axu = new C2200711Axu(message, null, 2);
        LIZLLL = c2200711Axu;
        int size = ((CopyOnWriteArrayList) LIZIZ).size();
        for (int i = 0; i < size; i++) {
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LIZIZ;
            if (i < copyOnWriteArrayList.size() && (interfaceC2200701Axt = (InterfaceC2200701Axt) copyOnWriteArrayList.get(i)) != null) {
                interfaceC2200701Axt.LJIILL(c2200711Axu);
            }
        }
    }

    public static void LIZLLL(int i) {
        String strLIZ;
        LIZJ.LIZJ();
        C2200711Axu c2200711Axu = LIZLLL;
        if (c2200711Axu != null && (strLIZ = c2200711Axu.LIZ()) != null && strLIZ.length() != 0 && !"unknown_message".equals(strLIZ)) {
            Set<String> set = LJ;
            if (!set.contains(strLIZ)) {
                Intrinsics.checkNotNull(strLIZ);
                set.add(strLIZ);
                C2200661Axp.LIZ.getClass();
                String strValueOf = String.valueOf(i);
                JSONObject jSONObjectOptJSONObject = C2200661Axp.LIZIZ.optJSONObject(strValueOf);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                    C2200661Axp.LIZIZ.put(strValueOf, jSONObjectOptJSONObject);
                }
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long jOptLong = jSONObjectOptJSONObject.optLong("logistics_yellow_dot_last_time", 0L);
                    int iOptInt = jSONObjectOptJSONObject.optInt("logistics_yellow_dot_shown_times", 0);
                    if (C2200661Axp.LIZLLL(jOptLong, jCurrentTimeMillis)) {
                        jSONObjectOptJSONObject.put("logistics_yellow_dot_last_time", jCurrentTimeMillis);
                        jSONObjectOptJSONObject.put("logistics_yellow_dot_shown_times", iOptInt + 1);
                    } else {
                        jSONObjectOptJSONObject.put("logistics_yellow_dot_last_time", jCurrentTimeMillis);
                        jSONObjectOptJSONObject.put("logistics_yellow_dot_shown_times", 1);
                    }
                    C2200661Axp.LIZIZ.put(String.valueOf(i), jSONObjectOptJSONObject);
                    C0NHX c0nhx = C0NHX.LIZ;
                    String strLIZ2 = C2200661Axp.LIZ();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2200661Axp.LIZIZ);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    c0nhx.putString(strLIZ2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.log18", "reclog5notstim1tod", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
