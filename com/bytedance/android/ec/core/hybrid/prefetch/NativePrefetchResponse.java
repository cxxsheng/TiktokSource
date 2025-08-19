package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C357980Dtx;
import X.C358040Du3;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class NativePrefetchResponse implements Serializable {
    public String data;
    public Long ecNetRequestEnd;
    public Object ttNetExtraInfo;

    public final String getData() {
        return this.data;
    }

    public final Long getEcNetRequestEnd() {
        return this.ecNetRequestEnd;
    }

    public final Object getTtNetExtraInfo() {
        return this.ttNetExtraInfo;
    }

    public final JSONObject getEcNetReportJSON() {
        Object objCreateFailure;
        Object obj = this.ttNetExtraInfo;
        if (obj == null) {
            return null;
        }
        try {
            objCreateFailure = C357980Dtx.LIZ(this.ecNetRequestEnd, ECHybridGsonUtilKt.toJSONString(obj));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat25", "gecnet1rjson", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C358040Du3 c358040Du3 = (C358040Du3) objCreateFailure;
        if (c358040Du3 == null) {
            return null;
        }
        C357980Dtx.LIZ.getClass();
        return C357980Dtx.LJIIIIZZ(c358040Du3);
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setEcNetRequestEnd(Long l) {
        this.ecNetRequestEnd = l;
    }

    public final void setTtNetExtraInfo(Object obj) {
        this.ttNetExtraInfo = obj;
    }
}
