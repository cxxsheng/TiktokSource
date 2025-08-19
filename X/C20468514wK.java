package X;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StageEventType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.14wK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20468514wK implements Handler.Callback {
    public static final List<String> h = Collections.singletonList("SentryMonitor");
    public TransmitHandler c;
    public SharedPreferences d;
    public final C20469214wR e;
    public final Map<String, C20468614wL> a = Collections.synchronizedMap(new LinkedHashMap());
    public boolean b = true;
    public boolean f = true;
    public final AtomicBoolean g = new AtomicBoolean(false);

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZJ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final boolean LJ() {
        if (!this.f && !this.e.LJIILIIL) {
            return false;
        }
        return true;
    }

    public final void LJI() {
        C20468614wL c20468614wL;
        ArrayList arrayList;
        int i;
        C20468614wL c20468614wL2;
        String str;
        if (this.d == null) {
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, h, "start load cache map from sp...", new Object[0]);
        long j = this.d.getLong("uptime", 0L);
        if (j > 0 && System.currentTimeMillis() - j > TimeUnit.DAYS.toMillis(this.e.LJIIIIZZ)) {
            this.d.edit().clear().apply();
            return;
        }
        Map<String, ?> all = this.d.getAll();
        if (all.isEmpty()) {
            return;
        }
        int i2 = 2;
        HashMap map = new HashMap(all.size() * 2);
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key) && !"uptime".equals(key)) {
                String str2 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str2)) {
                    AtomicLong atomicLong = C20468414wJ.LIZ;
                    if (str2 != null && !str2.isEmpty()) {
                        arrayList = new ArrayList();
                        int length = str2.length();
                        int i3 = 0;
                        for (int i4 = 0; i4 < length; i4++) {
                            if (str2.charAt(i4) == '|') {
                                arrayList.add(str2.substring(i3, i4));
                                i3 = i4 + 1;
                            }
                        }
                        if (i3 <= length) {
                            arrayList.add(str2.substring(i3));
                        }
                    } else {
                        arrayList = new ArrayList();
                    }
                    if (!arrayList.isEmpty()) {
                        if (((String) arrayList.get(0)).equals("v3")) {
                            try {
                                i = Integer.parseInt((String) arrayList.get(i2));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.im.SentryMonitor$StageEvent", "des2", "java/lang/Throwable", ProfileManager.VERSION);
                                i = -1;
                            }
                            EventStage eventStageValueOf = EventStage.valueOf((String) arrayList.get(3));
                            if (TextUtils.isEmpty((CharSequence) arrayList.get(1))) {
                                str = null;
                            } else {
                                str = (String) arrayList.get(1);
                            }
                            c20468614wL2 = new C20468614wL(eventStageValueOf, new C20468714wM(str, i, (String) arrayList.get(4), key, Long.parseLong((String) arrayList.get(5)), StageEventType.parse((String) arrayList.get(6))));
                        } else if (arrayList.size() == 4) {
                            c20468614wL2 = new C20468614wL(EventStage.valueOf((String) arrayList.get(0)), new C20468714wM(Long.parseLong((String) arrayList.get(2)), StageEventType.V3_EVENT, (String) arrayList.get(1), key));
                        } else if (arrayList.size() == 5) {
                            c20468614wL2 = new C20468614wL(EventStage.valueOf((String) arrayList.get(0)), new C20468714wM(Long.parseLong((String) arrayList.get(2)), StageEventType.parse((String) arrayList.get(3)), (String) arrayList.get(1), key));
                        }
                        c20468614wL2.LIZJ = true;
                        map.put(key, c20468614wL2);
                    }
                }
                i2 = 2;
            }
        }
        synchronized (this.a) {
            for (Map.Entry entry2 : map.entrySet()) {
                String str3 = (String) entry2.getKey();
                C20468614wL c20468614wL3 = (C20468614wL) entry2.getValue();
                if (this.a.containsKey(entry2.getKey()) && (c20468614wL = this.a.get(entry2.getKey())) != null) {
                    c20468614wL3.LIZJ = false;
                    c20468614wL3.LIZ.LIZ(c20468614wL.LIZ);
                }
                this.a.put(str3, c20468614wL3);
            }
        }
    }

    public C20468514wK(C20469214wR c20469214wR) {
        this.e = c20469214wR;
    }

    public final boolean LJFF(String str) {
        if (LJ()) {
            return true;
        }
        Map<String, Integer> map = this.e.LJIIJJI;
        if (map == null) {
            return false;
        }
        return map.containsKey(str);
    }

    public final void LJII(Map<String, C20468614wL> map) {
        SharedPreferences.Editor editorEdit;
        if (map != null && !map.isEmpty()) {
            SharedPreferences sharedPreferences = this.d;
            if (sharedPreferences != null) {
                editorEdit = sharedPreferences.edit();
            } else {
                editorEdit = null;
            }
            synchronized (this.a) {
                for (String str : map.keySet()) {
                    this.a.remove(str);
                    if (editorEdit != null) {
                        editorEdit.remove(str);
                    }
                }
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
        }
    }

    public final void LIZ(C20468614wL c20468614wL) {
        C21668519kO.LJIJJ().LJFF(8, h, "start handle stage ({})", c20468614wL);
        synchronized (this.a) {
            if (!LJFF(c20468614wL.LIZ.LIZ)) {
                return;
            }
            C20468614wL c20468614wL2 = this.a.get(c20468614wL.LIZ.LIZIZ);
            if (c20468614wL2 == null) {
                this.a.put(c20468614wL.LIZ.LIZIZ, c20468614wL);
            } else {
                c20468614wL2.LIZJ = false;
                c20468614wL2.LIZ.LIZ(c20468614wL.LIZ);
                if (c20468614wL.LIZIZ.ordinal() > c20468614wL2.LIZIZ.ordinal()) {
                    c20468614wL2.LIZIZ = c20468614wL.LIZIZ;
                }
            }
            TransmitHandler transmitHandler = this.c;
            if (transmitHandler != null) {
                QmiHandler.removeMessages2(transmitHandler, 4);
                this.c.sendEmptyMessageDelayed(4, 500L);
            }
        }
    }

    public final Pair<Map<String, C20468614wL>, Long> LIZLLL(long j) {
        int length;
        if (this.a.isEmpty()) {
            return new Pair<>(null, Long.valueOf(j));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (this.a) {
            for (Map.Entry<String, C20468614wL> entry : this.a.entrySet()) {
                C20468614wL value = entry.getValue();
                linkedHashMap.put(entry.getKey(), value);
                C20468714wM c20468714wM = value.LIZ;
                if (c20468714wM != null) {
                    length = c20468714wM.LIZ.length();
                } else {
                    length = 0;
                }
                j -= length + 133;
                if (j < 0) {
                    break;
                }
            }
        }
        return new Pair<>(linkedHashMap, Long.valueOf(j));
    }

    public final void LIZJ(Message message) {
        int i = message.what;
        if (i != 4) {
            if (i != 8) {
                if (i == 12) {
                    LJI();
                    return;
                }
                return;
            }
            LIZ((C20468614wL) message.obj);
            return;
        }
        C21668519kO.LJIJJ().LJFF(8, h, "start flush cache map (size={}) to sp...", Integer.valueOf(this.a.size()));
        SharedPreferences.Editor editorEdit = this.d.edit();
        synchronized (this.a) {
            Iterator<Map.Entry<String, C20468614wL>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                C20468614wL value = it.next().getValue();
                if (!value.LIZJ && LJFF(value.LIZ.LIZ)) {
                    editorEdit.putString(value.LIZ.LIZIZ, value.LIZ());
                    value.LIZJ = true;
                }
            }
        }
        editorEdit.putLong("uptime", System.currentTimeMillis());
        editorEdit.apply();
    }

    public static void LIZIZ(Map map, JSONArray jSONArray) {
        if (map.isEmpty()) {
            return;
        }
        HashMap map2 = new HashMap();
        for (C20468614wL c20468614wL : map.values()) {
            JSONArray jSONArray2 = (JSONArray) map2.get(c20468614wL.LIZIZ);
            if (jSONArray2 == null) {
                jSONArray2 = new JSONArray();
                map2.put(c20468614wL.LIZIZ, jSONArray2);
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("monitor_id", c20468614wL.LIZ.LIZIZ);
                StageEventType stageEventType = c20468614wL.LIZ.LIZLLL;
                if (stageEventType != null) {
                    jSONObject.put("event_type", stageEventType.getLabel());
                }
                if (!TextUtils.isEmpty(c20468614wL.LIZ.LIZ)) {
                    jSONObject.put("event", c20468614wL.LIZ.LIZ);
                }
                long j = c20468614wL.LIZ.LIZJ;
                if (j > 0) {
                    jSONObject.put("local_time_ms", j);
                }
                if (!TextUtils.isEmpty(c20468614wL.LIZ.LJ)) {
                    jSONObject.put("event_priority", c20468614wL.LIZ.LJ);
                }
                int i = c20468614wL.LIZ.LJFF;
                if (i >= 0) {
                    jSONObject.put("global_priority", i);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.mon.v3.im.SentryMonitor$StageEvent", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            }
            jSONArray2.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("event", "sdk_stage");
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry entry : map2.entrySet()) {
                jSONObject3.put(((EventStage) entry.getKey()).toString(), entry.getValue());
            }
            jSONObject2.put("params", jSONObject3);
            jSONObject2.put("local_time_ms", System.currentTimeMillis());
            jSONObject2.put("event_id", C20468414wJ.LIZIZ.incrementAndGet());
            jSONObject2.put("datetime", C20468414wJ.LIZJ.format(new Date()));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.app1.mon.v3.im.SentryMonitor", "appendMapToJSONArray", "java/lang/Throwable", ProfileManager.VERSION);
        }
        jSONArray.put(jSONObject2);
    }
}
