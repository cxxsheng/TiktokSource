package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446920HXr extends BaseJson {
    public final Map<String, C0HY2> a = new ConcurrentHashMap();

    public C446920HXr() {
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : ((ConcurrentHashMap) this.a).entrySet()) {
            String str = (String) entry.getKey();
            C0HY2 c0hy2 = (C0HY2) entry.getValue();
            c0hy2.getClass();
            JSONObject jSONObject2 = new JSONObject();
            c0hy2.add(jSONObject2, "last_alive_time", c0hy2.a);
            c0hy2.add(jSONObject2, "last_is_fore_ground", c0hy2.b);
            add(jSONObject, str, jSONObject2);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C446920HXr(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = (JSONObject) jSONObject.get(next);
                if (jSONObject2 != null) {
                    this.a.put(next, new C0HY2(jSONObject2));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.set1.instrumentation.AppAliveInfoModel", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LJJ(String str, boolean z) {
        C0HY2 c0hy2 = (C0HY2) ((ConcurrentHashMap) this.a).get(str);
        if (c0hy2 == null) {
            c0hy2 = new C0HY2();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getItemDataForCurPid] itemData is null,insert new,mItemDataMap.size() is ");
            sb.append(((ConcurrentHashMap) this.a).size());
            sb.append(" pid is ");
            sb.append(str);
            C0HZA.LIZIZ("AppAliveInfoModel", StringBuilderCache.release(sb));
            if (((ConcurrentHashMap) this.a).size() == 2) {
                String str2 = null;
                long j = Long.MAX_VALUE;
                for (String str3 : ((ConcurrentHashMap) this.a).keySet()) {
                    C0HY2 c0hy22 = (C0HY2) ((ConcurrentHashMap) this.a).get(str3);
                    if (c0hy22 == null) {
                        ((ConcurrentHashMap) this.a).remove(str3);
                    } else {
                        long j2 = c0hy22.a;
                        if (j2 < j) {
                            str2 = str3;
                            j = j2;
                        }
                    }
                }
                if (((ConcurrentHashMap) this.a).size() == 2 && !TextUtils.isEmpty(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[getItemDataForCurPid] remove ");
                    sb2.append(str2);
                    C0HZA.LIZIZ("AppAliveInfoModel", StringBuilderCache.release(sb2));
                    ((ConcurrentHashMap) this.a).remove(str2);
                }
            }
        } else {
            C0HZA.LIZIZ("AppAliveInfoModel", "[getItemDataForCurPid] itemData is not null,return it");
        }
        c0hy2.b = z;
        ((ConcurrentHashMap) this.a).put(str, c0hy2);
    }
}
