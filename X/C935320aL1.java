package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.service.IDiagnoseDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aL1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935320aL1 implements IDiagnoseDataManager {
    public static volatile C935320aL1 i;
    public boolean a;
    public boolean b;
    public long c = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public final LinkedList<JSONObject> d = new LinkedList<>();
    public final LinkedList<JSONObject> e = new LinkedList<>();
    public final LinkedList<JSONObject> f = new LinkedList<>();
    public final LinkedList<JSONObject> g = new LinkedList<>();
    public final LinkedList<JSONObject> h = new LinkedList<>();

    @Override // com.bytedance.android.livesdkapi.service.IDiagnoseDataManager
    public final boolean isInit() {
        return this.a;
    }

    public static C935320aL1 LIZIZ() {
        if (i == null) {
            synchronized (C935320aL1.class) {
                if (i == null) {
                    i = new C935320aL1();
                }
            }
        }
        return i;
    }

    @Override // com.bytedance.android.livesdkapi.service.IDiagnoseDataManager
    public final void addDiagnoseData(JSONObject jSONObject) {
        try {
            int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "diagnoseDataType");
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            synchronized (this.h) {
                                LIZJ(this.h, jSONObject);
                            }
                            return;
                        }
                        return;
                    }
                    synchronized (this.g) {
                        LIZJ(this.g, jSONObject);
                    }
                    return;
                }
                synchronized (this.f) {
                    LIZJ(this.f, jSONObject);
                }
                return;
            }
            synchronized (this.d) {
                LIZJ(this.d, jSONObject);
            }
            return;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.dia15", "adiad", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("DiagnoseIDiagnoseDataManager", e);
        }
        CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.dia15", "adiad", "java/lang/Exception", ProfileManager.VERSION);
        ALogger.e("DiagnoseIDiagnoseDataManager", e);
    }

    public final void LIZJ(LinkedList<JSONObject> linkedList, JSONObject jSONObject) throws JSONException {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("addTime", jCurrentTimeMillis);
            boolean z = false;
            while (!linkedList.isEmpty() && !z) {
                JSONObject jSONObjectPeek = linkedList.peek();
                if (jSONObjectPeek != null && jCurrentTimeMillis - jSONObjectPeek.optLong("addTime") > this.c) {
                    linkedList.poll();
                } else {
                    z = true;
                }
            }
            linkedList.add(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dia1.dia15", "ud", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("DiagnoseIDiagnoseDataManager", e);
        }
    }
}
