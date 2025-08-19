package com.bytedance.android.live.pcdn.api;

import X.C1HKE;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class PCDNLogger implements C1HKE {
    public static final PCDNLogger INSTANCE = new PCDNLogger();
    public static C1HKE sLogger = new C1HKE() { // from class: X.1HKF
        @Override // X.C1HKE
        public final void d(String str, String str2) {
        }

        @Override // X.C1HKE
        public final void e(String str, String str2, Throwable th) {
        }

        @Override // X.C1HKE
        public final void i(String str, String str2) {
        }

        @Override // X.C1HKE
        public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        }

        @Override // X.C1HKE
        public final void v(String str, String str2) {
        }

        @Override // X.C1HKE
        public final void w(String str, String str2) {
        }

        @Override // X.C1HKE
        public final void w(String str, Throwable th) {
        }
    };

    public final void setOuterLogger(C1HKE c1hke) {
        sLogger = c1hke;
    }

    @Override // X.C1HKE
    public void d(String str, String str2) {
        sLogger.d(str, str2);
    }

    @Override // X.C1HKE
    public void i(String str, String str2) {
        sLogger.i(str, str2);
    }

    @Override // X.C1HKE
    public void v(String str, String str2) {
        sLogger.v(str, str2);
    }

    @Override // X.C1HKE
    public void w(String str, Throwable th) {
        sLogger.w(str, th);
    }

    @Override // X.C1HKE
    public void w(String str, String str2) {
        sLogger.w(str, str2);
    }

    @Override // X.C1HKE
    public void e(String str, String str2, Throwable th) {
        sLogger.e(str, str2, th);
    }

    @Override // X.C1HKE
    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        sLogger.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
    }
}
