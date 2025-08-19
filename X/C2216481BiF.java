package X;

import Y.ACallableS433S0100000_47;
import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IOptimizeConfig;
import com.dragon.reader.lib.monitor.IReaderMonitor;
import com.dragon.reader.lib.util.ReaderLog;
import io.reactivex.Completable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216481BiF implements IReaderMonitor {
    public ReaderClient LIZ;
    public final List<C2216501BiH> LIZIZ;
    public int LIZJ;

    public C2216481BiF() {
        List<C2216501BiH> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkExpressionValueIsNotNull(listSynchronizedList, "Collections.synchronized…rrayList<MonitorModel>())");
        this.LIZIZ = listSynchronizedList;
        this.LIZJ = -1;
    }

    public final JSONObject LIZJ(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        ReaderClient readerClient = this.LIZ;
        if (readerClient != null) {
            jSONObject.put("bookId", readerClient.getBookProviderProxy().getBookId());
            jSONObject.put("chapterId", readerClient.getBookProviderProxy().getBook().getProgressData().getId());
            return jSONObject;
        }
        return jSONObject;
    }

    public static JSONObject LIZLLL(JSONObject jSONObject) throws JSONException {
        long j;
        WeakReference<Context> weakReference;
        Context context;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        if (C0H9C.LIZ <= 0 && (weakReference = C0H9B.LIZ) != null && (context = weakReference.get()) != null) {
            C0H9C.LIZ(context);
        }
        if (C0H9C.LIZ <= 0) {
            j = -1;
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - C0H9C.LIZ;
            if (jElapsedRealtime < 0) {
                j = -2;
            } else {
                j = jElapsedRealtime / 1000;
            }
        }
        jSONObject.put("installPastTime", j);
        return jSONObject;
    }

    @Override // com.dragon.reader.lib.monitor.IReaderMonitor
    public final void initReaderType(int i) {
        this.LIZJ = i;
        if (i != -1 && (!this.LIZIZ.isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[initReaderType]pendingEvent.size = ");
            sb.append(this.LIZIZ.size());
            ReaderLog.info("DefaultReaderMonitor", StringBuilderCache.release(sb), new Object[0]);
            Completable.defer(new ACallableS433S0100000_47(this, 3)).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    @Override // com.dragon.reader.lib.monitor.IReaderMonitor
    public final void monitorSDKStatus(String str, boolean z) throws JSONException {
        monitorSDKStatus(str, z, null, null, null);
    }

    @Override // com.dragon.reader.lib.monitor.IReaderMonitor
    public final void monitorSDKAssignDuration(String str, boolean z, long j) throws JSONException {
        LIZIZ(str, z, j, null, null);
    }

    @Override // com.dragon.reader.lib.monitor.IReaderMonitor
    public final void monitorSDKDuration(String str, boolean z, long j) throws JSONException {
        LIZIZ(str, z, SystemClock.elapsedRealtime() - j, null, null);
    }

    @Override // com.dragon.reader.lib.monitor.IReaderMonitor
    public final void LIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObject4 = jSONObject;
        if (this.LIZJ != -1) {
            if (jSONObject4 == null) {
                jSONObject4 = new JSONObject();
            }
            jSONObject4.put("readerType", this.LIZJ);
            LJ(str, jSONObject4, LIZLLL(jSONObject2), LIZJ(jSONObject3));
            return;
        }
        this.LIZIZ.add(new C2216501BiH(str, jSONObject4, jSONObject2, jSONObject3, true));
    }

    public final void LJ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        IOptimizeConfig optimizeConfig;
        Map<String, Object> mapCreateMonitorArgs;
        ReaderClient readerClient = this.LIZ;
        if (readerClient != null && (optimizeConfig = readerClient.getOptimizeConfig()) != null && (mapCreateMonitorArgs = optimizeConfig.createMonitorArgs()) != null && !mapCreateMonitorArgs.isEmpty()) {
            try {
                for (Map.Entry<String, Object> entry : mapCreateMonitorArgs.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException unused) {
            }
            C2214001BeF.LIZIZ(str, jSONObject, jSONObject2, jSONObject3);
            return;
        }
        C2214001BeF.LIZIZ(str, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.dragon.reader.lib.monitor.IReaderMonitor
    public final void monitorSDKStatus(String str, boolean z, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        int i;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        jSONObject.put("status", i);
        LIZ(str, jSONObject, jSONObject2, jSONObject3);
    }

    public final void LIZIZ(String str, boolean z, long j, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        jSONObject.put("status", i);
        jSONObject2.put("duration", j);
        LIZ(str, jSONObject, jSONObject2, null);
    }
}
