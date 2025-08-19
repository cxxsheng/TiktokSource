package X;

import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.platform.IHostAppLog;
import com.bytedance.classroom.hostapi.platform.IHostMonitor;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostAppLog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostMonitor;
import com.bytedance.classroom.sdk.platform.util.GsonUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ApiServerException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC844770WyG {
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public long LJI;
    public long LJII;

    public abstract void LJ(HashMap<String, Object> map);

    public void LIZLLL() {
        if (!this.LIZIZ && !this.LIZJ) {
            this.LIZIZ = true;
            this.LIZJ = false;
            this.LJI = System.currentTimeMillis();
        }
    }

    public void LIZIZ() throws JSONException {
        JSONObject jSONObject;
        if (!this.LIZJ && this.LIZIZ) {
            this.LIZIZ = false;
            this.LIZJ = true;
            this.LJII = System.currentTimeMillis();
            HashMap<String, Object> map = new HashMap<>();
            LJ(map);
            try {
                String strLIZ = GsonUtils.LIZ(map);
                if (strLIZ != null && strLIZ.length() != 0) {
                    jSONObject = new JSONObject(strLIZ);
                } else {
                    jSONObject = new JSONObject();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ut.CommonExtKt", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            jSONObject.put("status", this.LJ);
            jSONObject.put("code", this.LIZLLL);
            jSONObject.put("total_duration", Math.max(0L, this.LJII - this.LJI));
            jSONObject.put("desc", this.LJFF);
            String str = this.LIZ;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C844080Wx9.LIZ(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            IBaseHostMonitor iBaseHostMonitor = (IBaseHostMonitor) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostMonitor.class));
            if (iBaseHostMonitor != null) {
                iBaseHostMonitor.monitorEvent(this.LIZ, jSONObject, jSONObject, null);
            }
            IBaseHostAppLog iBaseHostAppLog = (IBaseHostAppLog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostAppLog.class));
            if (iBaseHostAppLog != null) {
                iBaseHostAppLog.onEventV3(this.LIZ, jSONObject);
            }
        }
    }

    public AbstractC844770WyG(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LJFF = "";
        this.LJI = System.currentTimeMillis();
        this.LJII = System.currentTimeMillis();
    }

    public final void LIZ(String desc) throws JSONException {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.LJ = 1;
        this.LIZLLL = 0;
        this.LJFF = desc;
        LIZIZ();
    }

    public final void LIZJ(Throwable throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        String str = "";
        if (throwable instanceof NetworkNotAvailabeException) {
            this.LJ = 3;
            this.LIZLLL = 3;
            String message = throwable.getMessage();
            if (message != null) {
                str = message;
            }
            this.LJFF = str;
        } else if (throwable instanceof CronetIOException) {
            int statusCode = ((CronetIOException) throwable).getStatusCode();
            if (statusCode > 0) {
                this.LJ = 2;
            } else {
                this.LJ = 3;
            }
            this.LIZLLL = statusCode;
            String message2 = throwable.getMessage();
            if (message2 == null) {
                message2 = "cronet error";
            }
            this.LJFF = message2;
        } else if (throwable instanceof IOException) {
            this.LJ = 3;
            this.LIZLLL = 3;
            String message3 = throwable.getMessage();
            if (message3 != null) {
                str = message3;
            }
            this.LJFF = str;
        } else if (!(throwable instanceof JsonSyntaxException) && !(throwable instanceof MalformedJsonException)) {
            if (throwable instanceof ApiServerException) {
                this.LJ = 4;
                ApiServerException apiServerException = (ApiServerException) throwable;
                this.LIZLLL = apiServerException.getErrorCode();
                String message4 = apiServerException.getMessage();
                if (message4 == null) {
                    String prompt = apiServerException.getPrompt();
                    if (prompt != null) {
                        str = prompt;
                    }
                } else {
                    str = message4;
                }
                this.LJFF = str;
            } else {
                this.LJ = 3;
                this.LIZLLL = 3;
                String message5 = throwable.getMessage();
                if (message5 != null) {
                    str = message5;
                }
                this.LJFF = str;
            }
        } else {
            this.LJ = 5;
            this.LIZLLL = 5;
            String message6 = throwable.getMessage();
            if (message6 != null) {
                str = message6;
            }
            this.LJFF = str;
        }
        LIZIZ();
    }
}
