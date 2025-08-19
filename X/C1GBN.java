package X;

import Y.ARunnableS380S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;

/* renamed from: X.1GBN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GBN {
    public final String LIZ;
    public final JsonObject LIZIZ;

    public final String toString() {
        return this.LIZIZ.toString();
    }

    public C1GBN(String str) {
        JsonObject jsonObject;
        this.LIZ = str;
        C21313918Mk c21313918Mk = C1GBO.LIZ;
        String string = "";
        if (c21313918Mk.LIZ.contains(str)) {
            c21313918Mk.LIZIZ.storeLong(str, System.currentTimeMillis());
            string = c21313918Mk.LIZ.getString(str, "");
        } else {
            c21313918Mk.LIZIZ.storeLong(str, System.currentTimeMillis());
            c21313918Mk.LIZ.storeString(str, "");
            if (c21313918Mk.LIZIZ.count() >= c21313918Mk.LIZJ) {
                ThreadUtil.LIZJ(new ARunnableS380S0100000_44(c21313918Mk, 102));
            }
        }
        try {
            if (TextUtils.isEmpty(string)) {
                jsonObject = new JsonObject();
            } else {
                jsonObject = GsonUtils.LIZIZ.parse(string).getAsJsonObject();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.sto1.pag5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LIZJ("[PageStorage]The info is invalid, fallback to empty: ", th);
            jsonObject = new JsonObject();
        }
        this.LIZIZ = jsonObject;
    }

    public final <T> T LIZ(String str, Class<? extends T> cls) {
        try {
            return (T) GsonUtils.LIZIZ().fromJson(this.LIZIZ.get(str), (Class) cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.sto1.pag5", "g", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LIZJ("[PageStorage]Get page info error:", th);
            return null;
        }
    }

    public final <T> void LIZIZ(String str, T t2) {
        C21313918Mk c21313918Mk;
        synchronized (this.LIZIZ) {
            try {
                this.LIZIZ.add(str, GsonUtils.LIZIZ().toJsonTree(t2));
                c21313918Mk = C1GBO.LIZ;
                String str2 = this.LIZ;
                String string = this.LIZIZ.toString();
                c21313918Mk.LIZIZ.storeLong(str2, System.currentTimeMillis());
                c21313918Mk.LIZ.storeString(str2, string);
            } finally {
            }
            if (c21313918Mk.LIZIZ.count() >= c21313918Mk.LIZJ) {
                ThreadUtil.LIZJ(new ARunnableS380S0100000_44(c21313918Mk, 102));
            }
        }
    }
}
