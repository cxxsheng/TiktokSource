package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Hkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454310Hkw {
    public static volatile C454310Hkw LIZJ;
    public final Context LIZ;
    public final C02NH<Long, C454320Hkx> LIZIZ;

    public final List<C454320Hkx> LIZ() {
        LinkedHashMap linkedHashMap;
        LinkedList linkedList = new LinkedList();
        if (!C454300Hkv.LIZIZ(this.LIZ).LJ) {
            this.LIZIZ.LIZ();
            return linkedList;
        }
        C02NH<Long, C454320Hkx> c02nh = this.LIZIZ;
        synchronized (c02nh) {
            linkedHashMap = new LinkedHashMap(c02nh.LIZ);
        }
        if (linkedHashMap.isEmpty()) {
            return linkedList;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry != null) {
                linkedList.add(entry.getValue());
            }
        }
        return linkedList;
    }

    public C454310Hkw(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZIZ = new C02NH<>(C454300Hkv.LIZIZ(context).LIZLLL);
        try {
            String strLIZ = C454300Hkv.LJI.LIZ(applicationContext);
            if (!StringUtils.isEmpty(strLIZ)) {
                JSONArray jSONArray = new JSONArray(strLIZ);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    C454320Hkx c454320Hkx = new C454320Hkx();
                    c454320Hkx.LIZ(jSONObjectOptJSONObject);
                    this.LIZIZ.LIZIZ(Long.valueOf(c454320Hkx.LIZ), c454320Hkx);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus.wi.opp.PopWindowMessageCache", "lod", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
