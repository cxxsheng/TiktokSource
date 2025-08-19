package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import org.json.JSONObject;

/* renamed from: X.0jKX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1280980jKX<T> extends C1280960jKV<T> {
    public boolean isComplete;
    public JSONObject jsonObject;
    public final Object lock = new Object();
    public boolean success;

    public JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public boolean isSuccess() {
        return this.success;
    }

    @Override // X.C1280960jKV
    public T getResult() {
        if (this.success) {
            return onVerifySuccess();
        }
        return onVerifyFail();
    }

    @Override // X.C1280960jKV, X.InterfaceC1280970jKW
    public T onVerifyFail() {
        InterfaceC1280970jKW<RES> interfaceC1280970jKW = this.redirectCallback;
        if (interfaceC1280970jKW == 0) {
            return null;
        }
        return (T) interfaceC1280970jKW.onVerifyFail();
    }

    @Override // X.C1280960jKV, X.InterfaceC1280970jKW
    public T onVerifySuccess() {
        InterfaceC1280970jKW<RES> interfaceC1280970jKW = this.redirectCallback;
        if (interfaceC1280970jKW == 0) {
            return null;
        }
        return (T) interfaceC1280970jKW.onVerifySuccess();
    }

    private boolean isHttpJsonSuccess(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (!jSONObject.has("status_code") || jSONObject.optInt("status_code") != 0) {
                if (jSONObject.has("message") && TextUtils.equals("success", jSONObject.optString("message"))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean verifyByConfig(String str) {
        Activity currentActivity;
        if (TextUtils.isEmpty(str) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
            return false;
        }
        SecApiImpl.LIZ().popCaptchaV2(currentActivity, str, new C825810WKy() { // from class: X.0jKZ
            @Override // X.C825810WKy
            public final void onResult(boolean z, int i) {
                C1280980jKX c1280980jKX = this.LIZ;
                c1280980jKX.success = z;
                c1280980jKX.isComplete = true;
                synchronized (c1280980jKX.lock) {
                    this.LIZ.lock.notifyAll();
                }
            }
        });
        synchronized (this.lock) {
            int i = 4;
            while (!this.isComplete) {
                int i2 = i - 1;
                if (i <= 0) {
                    break;
                }
                this.lock.wait(50000L);
                i = i2;
            }
            this.lock.notifyAll();
        }
        return true;
    }

    public boolean verify(int i) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && SecApiImpl.LIZ().needVerifyImage(i)) {
            SecApiImpl.LIZ().popCaptcha(currentActivity, i, new C825810WKy() { // from class: X.0jKY
                @Override // X.C825810WKy
                public final void onResult(boolean z, int i2) {
                    C1280980jKX c1280980jKX = this.LIZ;
                    c1280980jKX.success = z;
                    c1280980jKX.isComplete = true;
                    synchronized (c1280980jKX.lock) {
                        this.LIZ.lock.notifyAll();
                    }
                }
            });
            synchronized (this.lock) {
                int i2 = 4;
                while (!this.isComplete) {
                    int i3 = i2 - 1;
                    if (i2 <= 0) {
                        break;
                    }
                    this.lock.wait(50000L);
                    i2 = i3;
                }
                this.lock.notifyAll();
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean verify(java.lang.String r5, org.json.JSONObject r6) {
        /*
            r4 = this;
            r4.jsonObject = r6
            boolean r0 = r4.isHttpJsonSuccess(r6)
            r3 = 0
            if (r0 == 0) goto La
            return r3
        La:
            java.lang.String r2 = "error_code"
            boolean r0 = r6.has(r2)
            if (r0 == 0) goto L1b
            int r2 = r6.optInt(r2)
        L16:
            boolean r0 = r4.verify(r2)
            return r0
        L1b:
            java.lang.String r1 = "status_code"
            boolean r0 = r6.has(r1)
            if (r0 == 0) goto L28
            int r2 = r6.optInt(r1)
            goto L16
        L28:
            com.ss.android.ugc.aweme.secapi.ISecApi r0 = com.ss.android.ugc.aweme.sec.SecApiImpl.LIZ()
            boolean r0 = r0.isCaptchaUrl(r5)
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.secapi.ISecApi r0 = com.ss.android.ugc.aweme.sec.SecApiImpl.LIZ()
            boolean r0 = r0.isCaptchaUrl(r5)
            if (r0 == 0) goto L8c
            java.lang.String r1 = "message"
            boolean r0 = r6.has(r1)
            if (r0 == 0) goto L89
            java.lang.String r1 = r6.optString(r1)
        L48:
            java.lang.String r0 = "error"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L8c
            java.lang.String r0 = "data"
            java.lang.String r0 = r6.optString(r0)
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            int r3 = r1.optInt(r2)
            java.lang.String r0 = "verify_center_decision_conf"
            java.lang.String r2 = r1.optString(r0)
        L65:
            android.util.Pair r1 = new android.util.Pair
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.<init>(r0, r2)
            java.lang.Object r0 = r1.first
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
            java.lang.Object r0 = r1.second
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L16
            java.lang.Object r0 = r1.second
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.verifyByConfig(r0)
            return r0
        L89:
            java.lang.String r1 = ""
            goto L48
        L8c:
            r2 = 0
            goto L65
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1280980jKX.verify(java.lang.String, org.json.JSONObject):boolean");
    }
}
