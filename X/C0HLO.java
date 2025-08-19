package X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HLO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HLO implements WeakHandler.IHandler {
    public static int c = -1;
    public static int d = -1;
    public static volatile C0HLO e;
    public final Context a;
    public final WeakHandler b;

    public C0HLO(Context context) {
        WeakHandler weakHandler = new WeakHandler(C440770HAa.LIZJ().LIZIZ(), this);
        QmiHandler.setName2(weakHandler, "NetReportTask_<init>_mWeakHandler");
        this.b = weakHandler;
        this.a = context;
    }

    public static C0HLO LIZ(Context context) {
        if (e == null) {
            synchronized (C0HLO.class) {
                if (e == null) {
                    e = new C0HLO(context.getApplicationContext());
                }
            }
        }
        return e;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1) {
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HLR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(false);
                }
            }, TimeUnit.SECONDS.toMillis(message.arg1));
        }
    }

    public final void LIZIZ(boolean z) {
        boolean z2;
        if (c <= 0) {
            c = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(this.a).LJJIL();
        }
        try {
            JSONArray jSONArrayLIZ = C439650H5s.LIZIZ(this.a).LIZ(c);
            if (jSONArrayLIZ != null && jSONArrayLIZ.length() > 0) {
                JSONArray jSONArray = new JSONArray();
                ArrayList arrayList = new ArrayList();
                int length = jSONArrayLIZ.length();
                if (length >= c) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                for (int i = 0; i < length; i++) {
                    try {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLIZ, i);
                        if (jSONObject != null) {
                            long jOptLong = jSONObject.optLong("_id");
                            String strOptString = jSONObject.optString("event");
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                            if (!TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("event", strOptString);
                                jSONObject2.put("params", jSONObjectOptJSONObject);
                                jSONArray.put(jSONObject2);
                                arrayList.add(Long.valueOf(jOptLong));
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.all.ev.netreport.NetReportTask", "netReport", "java/lang/Throwable", ProfileManager.VERSION);
                        C0HTH.LIZJ("BDAlliance", "report error", th);
                        Context context = this.a;
                        String stackTraceString = Log.getStackTraceString(th);
                        C0HWX c0hwx = C443700HLh.LIZ;
                        c0hwx.LJIILL(context);
                        ((C0HWL) c0hwx.LJII()).LJIL(stackTraceString);
                        return;
                    }
                }
                String strLIZJ = ToolUtils.LIZJ(C441170HBo.LIZ("/cloudpush/promotion/keep_alive/"), Utils.LIZLLL(2, this.a));
                C0HTH.LIZ("BDAlliance", "report hasMore=" + z2 + ", isRetry=" + z + ", report size = " + jSONArrayLIZ.length() + ", ids=" + arrayList.toString());
                Pair<String, Throwable> pairLIZIZ = Utils.LIZIZ(strLIZJ, jSONArray.toString());
                String str = (String) pairLIZIZ.first;
                Throwable th2 = (Throwable) pairLIZIZ.second;
                if (th2 != null) {
                    Context context2 = this.a;
                    String stackTraceString2 = Log.getStackTraceString(th2);
                    C0HWX c0hwx2 = C443700HLh.LIZ;
                    c0hwx2.LJIILL(context2);
                    ((C0HWL) c0hwx2.LJII()).LJIL(stackTraceString2);
                }
                if (!TextUtils.isEmpty(str)) {
                    if ("success".equals(new JSONObject(str).optString("message", "response.message is empty"))) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Long l = (Long) it.next();
                            C439650H5s c439650H5sLIZIZ = C439650H5s.LIZIZ(this.a);
                            long jLongValue = l.longValue();
                            synchronized (c439650H5sLIZIZ) {
                                SQLiteDatabase sQLiteDatabase = c439650H5sLIZIZ.LIZ;
                                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                                    c439650H5sLIZIZ.LIZ.delete("event", "_id = ?", new String[]{String.valueOf(jLongValue)});
                                }
                            }
                        }
                        if (z2) {
                            LIZJ(d, false);
                            return;
                        }
                        return;
                    }
                    if (!z) {
                        LIZJ(d, true);
                        return;
                    }
                    return;
                }
                if (!z) {
                    LIZJ(d, true);
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.all.ev.netreport.NetReportTask", "netReport", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("BDAlliance", "getEventsWithId error", th3);
        }
    }

    public final void LIZJ(final int i, boolean z) {
        if (!z) {
            if (!QmiHandler.hasMessages2(this.b, 1)) {
                C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HLP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Message.obtain(this.b.b, 1).arg1 = i;
                        if (C0HLO.d <= 0) {
                            C0HLO.d = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(this.b.a).LJIJ();
                        }
                        this.b.b.sendEmptyMessageDelayed(1, TimeUnit.SECONDS.toMillis(C0HLO.d));
                    }
                });
                return;
            }
            return;
        }
        C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HLQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ(true);
            }
        }, TimeUnit.SECONDS.toMillis(i));
    }
}
