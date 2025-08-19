package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.portrait.api.MutablePortraitProducer;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12s9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19933012s9 {
    public static final C19933312sC LIZ = new MutablePortraitProducer() { // from class: X.12sC
        public static final /* synthetic */ int c = 0;

        @Override // X.AbstractC19909312oK
        public final void LIZIZ() {
            LJI().LIZIZ("cl_net_quality_level", new C19931912ry());
            LJI().LIZIZ("cl_is_charging", null);
            LJI().LIZIZ("cl_battery_pct", null);
            LJI().LIZIZ("cl_is_wifi", null);
        }

        @Override // X.AbstractC19909312oK
        public final ConcurrentHashMap<String, String> LJ() {
            Set<String> setKeySet = LJI().LIZIZ.keySet();
            if (setKeySet != null) {
                Iterator<String> it = setKeySet.iterator();
                while (it.hasNext()) {
                    LIZJ(PortraitType.USER, it.next(), null, null);
                }
            }
            return LJI().LIZLLL();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.AbstractC19909312oK
        public final C1760580vo5 LIZJ(PortraitType type, String str, String str2, JSONObject jSONObject) {
            int iLJFF;
            Intrinsics.checkNotNullParameter(type, "type");
            if (str == null) {
                return null;
            }
            int i = 0;
            int batteryLevel = 0;
            switch (str.hashCode()) {
                case -54408432:
                    if (str.equals("cl_is_charging")) {
                        C19931312rs c19931312rsLJI = LJI();
                        C1281950jM6 c1281950jM6LIZ = C1282060jMH.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                        if (c1281950jM6LIZ != null) {
                            i = c1281950jM6LIZ.LIZIZ.LIZLLL;
                        }
                        c19931312rsLJI.LJI(Integer.valueOf(i), str);
                        break;
                    }
                    break;
                case 234045236:
                    if (str.equals("cl_is_wifi")) {
                        C19931312rs c19931312rsLJI2 = LJI();
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        if (applicationContext != null) {
                            iLJFF = NetworkUtils.LJFF(applicationContext);
                        } else {
                            iLJFF = -1;
                        }
                        c19931312rsLJI2.LJI(Integer.valueOf(iLJFF), str);
                        break;
                    }
                    break;
                case 1253160652:
                    if (str.equals("cl_net_quality_level")) {
                        LJI().LJI(Integer.valueOf(TTNetInit.getEffectiveConnectionType()), str);
                        break;
                    }
                    break;
                case 1268176089:
                    if (str.equals("cl_battery_pct")) {
                        C19931312rs c19931312rsLJI3 = LJI();
                        C1281950jM6 c1281950jM6LIZ2 = C1282060jMH.LIZ(AppContextManager.INSTANCE.getApplicationContext());
                        if (c1281950jM6LIZ2 != null) {
                            batteryLevel = c1281950jM6LIZ2.getBatteryLevel();
                        }
                        c19931312rsLJI3.LJI(Integer.valueOf(batteryLevel), str);
                        break;
                    }
                    break;
            }
            String strLIZJ = LJI().LIZJ(str);
            if (strLIZJ == null) {
                return null;
            }
            return new C1760580vo5(strLIZJ);
        }
    };
}
