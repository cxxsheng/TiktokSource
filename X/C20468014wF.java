package X;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.14wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20468014wF implements Handler.Callback {
    public static final List<String> f = Collections.singletonList("StatsMonitor");
    public TransmitHandler b;
    public SharedPreferences d;
    public final C20469214wR e;
    public boolean a = true;
    public final Map<String, Integer> c = new ConcurrentHashMap();

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LJFF() {
        int iIntValue;
        SharedPreferences sharedPreferences = this.d;
        if (sharedPreferences == null) {
            return;
        }
        long j = sharedPreferences.getLong("uptime", 0L);
        if (j > 0 && System.currentTimeMillis() - j > TimeUnit.DAYS.toMillis(this.e.LJIIIIZZ)) {
            this.d.edit().clear().apply();
            return;
        }
        Map<String, ?> all = this.d.getAll();
        if (all.isEmpty()) {
            return;
        }
        synchronized (this.c) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key) && !"uptime".equals(entry.getKey())) {
                    if (entry.getValue() != null) {
                        iIntValue = ((Integer) entry.getValue()).intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer num = (Integer) ((ConcurrentHashMap) this.c).get(key);
                    if (num == null) {
                        ((ConcurrentHashMap) this.c).put(key, Integer.valueOf(iIntValue));
                    } else {
                        ((ConcurrentHashMap) this.c).put(key, Integer.valueOf(iIntValue + num.intValue()));
                    }
                }
            }
        }
        TransmitHandler transmitHandler = this.b;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 8);
            this.b.sendEmptyMessageDelayed(8, 500L);
        }
    }

    public C20468014wF(C20469214wR c20469214wR) {
        this.e = c20469214wR;
    }

    public final Pair<Map<String, Integer>, Long> LIZJ(long j) {
        if (((ConcurrentHashMap) this.c).isEmpty()) {
            return new Pair<>(null, Long.valueOf(j));
        }
        return new Pair<>(new HashMap(this.c), Long.valueOf(j - (((ConcurrentHashMap) this.c).size() * 30)));
    }

    public final void LJ(C20468114wG c20468114wG) {
        int iIntValue;
        synchronized (this.c) {
            Integer num = (Integer) ((ConcurrentHashMap) this.c).get(c20468114wG.LIZ);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue + c20468114wG.LIZIZ;
            ((ConcurrentHashMap) this.c).put(c20468114wG.LIZ, Integer.valueOf(i));
        }
        TransmitHandler transmitHandler = this.b;
        if (transmitHandler != null) {
            QmiHandler.removeMessages2(transmitHandler, 8);
            this.b.sendEmptyMessageDelayed(8, 500L);
        }
    }

    public final void LIZIZ(Message message) {
        int iIntValue;
        int i = message.what;
        if (i != 8) {
            if (i != 16) {
                if (i == 24) {
                    LJFF();
                    return;
                }
                return;
            }
            LJ((C20468114wG) message.obj);
            return;
        }
        SharedPreferences.Editor editorEdit = this.d.edit();
        editorEdit.clear();
        synchronized (this.c) {
            for (Map.Entry entry : ((ConcurrentHashMap) this.c).entrySet()) {
                String str = (String) entry.getKey();
                if (entry.getValue() != null) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                } else {
                    iIntValue = 0;
                }
                editorEdit.putInt(str, iIntValue);
            }
        }
        editorEdit.putLong("uptime", System.currentTimeMillis());
        editorEdit.apply();
    }

    public final void LJI(Map<String, Integer> map) {
        int iIntValue;
        if (map != null && !map.isEmpty()) {
            synchronized (this.c) {
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (entry.getValue() != null) {
                        iIntValue = entry.getValue().intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer num = (Integer) ((ConcurrentHashMap) this.c).get(key);
                    if (num != null) {
                        int iMax = Math.max(0, num.intValue() - iIntValue);
                        if (iMax == 0) {
                            ((ConcurrentHashMap) this.c).remove(key);
                        } else {
                            ((ConcurrentHashMap) this.c).put(key, Integer.valueOf(iMax));
                        }
                    }
                }
            }
            QmiHandler.removeMessages2(this.b, 8);
            this.b.sendEmptyMessageDelayed(8, 500L);
        }
    }

    public final void LIZLLL(int i, String str) {
        if (!this.a) {
            return;
        }
        C20468114wG c20468114wG = new C20468114wG(str, i);
        TransmitHandler transmitHandler = this.b;
        if (transmitHandler != null) {
            transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(16, c20468114wG), 16L);
        } else {
            LJ(c20468114wG);
        }
    }

    public static void LIZ(Map map, JSONArray jSONArray) {
        if (map.isEmpty()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event", "sdk_stats");
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                Integer num = (Integer) entry.getValue();
                if (num != null && num.intValue() > 0) {
                    jSONObject2.put((String) entry.getKey(), num);
                }
            }
            jSONObject.put("params", jSONObject2);
            jSONObject.put("local_time_ms", System.currentTimeMillis());
            jSONObject.put("event_id", C20468414wJ.LIZIZ.incrementAndGet());
            jSONObject.put("datetime", C20468414wJ.LIZJ.format(new Date()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.im.StatsMonitor", "appendMapToJSONArray", "java/lang/Throwable", ProfileManager.VERSION);
            C21668519kO.LJIJJ().LJIIIIZZ(8, f, "appendMapToJSONArray failed", th, new Object[0]);
        }
        jSONArray.put(jSONObject);
    }
}
