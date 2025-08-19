package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.LogEvent;
import com.ss.android.ugc.aweme.applog.GsonTypeAdapter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19hR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21650219hR {
    public static C21651219hb LIZ;

    public static void LIZIZ(AppLog appLog, LogEvent logEvent) {
        C21650919hY c21650919hY = new C21650919hY(AppLog.ActionQueueType.EVENT);
        c21650919hY.LIZIZ = logEvent;
        appLog.enqueue(c21650919hY);
    }

    public static void LIZJ(AppLog appLog, String str, JSONObject jSONObject) {
        C21650919hY c21650919hY = new C21650919hY(AppLog.ActionQueueType.SAVE_MISC_LOG);
        c21650919hY.LIZLLL = str;
        c21650919hY.LIZIZ = jSONObject;
        appLog.enqueue(c21650919hY);
    }

    public static void LIZ(AppLog appLog, LogEvent logEvent, boolean z) {
        C21651219hb c21651219hb = LIZ;
        if (c21651219hb != null) {
            synchronized (c21651219hb) {
                if (!z) {
                    C1259220ilR.LIZJ();
                    if (!C21651219hb.LIZLLL) {
                        c21651219hb.LIZJ.add(logEvent);
                        if (c21651219hb.LIZJ.size() >= c21651219hb.LIZIZ) {
                            if (c21651219hb.LIZ == null) {
                                Object value = GsonTypeAdapter.LIZJ.getValue();
                                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                c21651219hb.LIZ = (Gson) value;
                            }
                            String json = GsonProtectorUtils.toJson(c21651219hb.LIZ, c21651219hb.LIZJ);
                            c21651219hb.LIZJ.clear();
                            C1259220ilR.LIZIZ(1, json);
                        }
                        return;
                    }
                    ArrayList<String> arrayListLIZ = C1259220ilR.LIZ(1);
                    if (arrayListLIZ != null && !arrayListLIZ.isEmpty()) {
                        try {
                            Type type = TypeToken.getParameterized(ArrayList.class, LogEvent.class).getType();
                            Iterator<String> it = arrayListLIZ.iterator();
                            while (it.hasNext()) {
                                String next = it.next();
                                if (next != null && !next.isEmpty()) {
                                    String stringJustDisk = C1259220ilR.LIZIZ.getStringJustDisk(next, "");
                                    C1259220ilR.LIZIZ.erase(next);
                                    if (stringJustDisk != null && !stringJustDisk.isEmpty()) {
                                        if (c21651219hb.LIZ == null) {
                                            Object value2 = GsonTypeAdapter.LIZJ.getValue();
                                            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                                            c21651219hb.LIZ = (Gson) value2;
                                        }
                                        List list = (List) c21651219hb.LIZ.fromJson(stringJustDisk, type);
                                        if (list != null && !list.isEmpty()) {
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                LIZIZ(appLog, (LogEvent) it2.next());
                                            }
                                        }
                                    }
                                }
                            }
                        } finally {
                            C1259220ilR.LIZLLL.put(1, Boolean.TRUE);
                        }
                    }
                    if (!c21651219hb.LIZJ.isEmpty()) {
                        Iterator<LogEvent> it3 = c21651219hb.LIZJ.iterator();
                        while (it3.hasNext()) {
                            LIZIZ(appLog, it3.next());
                        }
                        c21651219hb.LIZJ.clear();
                    }
                }
            }
        }
        LIZIZ(appLog, logEvent);
    }
}
