package X;

import android.content.Context;
import android.media.MediaDrm;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IA2, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IA2 {
    public final List<C0IAM> LIZ = new ArrayList();
    public final Context LIZIZ;
    public final C0IAH LIZJ;
    public final C0IA6 LIZLLL;

    public abstract List<String> LIZIZ();

    public static boolean LIZJ(JSONObject jSONObject) {
        if (!TextUtils.isEmpty(jSONObject.optString("device_id")) && !TextUtils.isEmpty(jSONObject.optString("install_id"))) {
            return false;
        }
        return true;
    }

    public final void LIZ(Map<String, JSONObject> map) {
        C0IAM c0iam;
        for (Map.Entry<String, JSONObject> entry : map.entrySet()) {
            String key = entry.getKey();
            try {
                if (!LIZIZ().contains(entry.getKey())) {
                    Logger.debug();
                } else {
                    switch (key.hashCode()) {
                        case 3073450:
                            if (key.equals("d_a0")) {
                                final JSONObject value = entry.getValue();
                                c0iam = new C0IAM(value) { // from class: X.0IAO
                                    @Override // X.C0IAM
                                    public final String LIZJ() {
                                        return "d_a0";
                                    }

                                    @Override // X.C0IAM
                                    public final String LIZLLL() throws JSONException {
                                        JSONArray jSONArrayOptJSONArray = this.c.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                        if (jSONArrayOptJSONArray == null) {
                                            return "";
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                            try {
                                                String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                                                jSONObject.put(string, this.d.LIZ(string));
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.im.DA0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                if (e.getCause() != null) {
                                                    this.b = e.getCause().getMessage();
                                                } else {
                                                    this.b = e.getMessage();
                                                }
                                            }
                                        }
                                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    }
                                };
                                break;
                            } else {
                                break;
                            }
                        case 3073481:
                            if (key.equals("d_b0")) {
                                final JSONObject value2 = entry.getValue();
                                c0iam = new C0IAM(value2) { // from class: X.0I4q
                                    @Override // X.C0IAM
                                    public final String LIZJ() {
                                        return "d_b0";
                                    }

                                    @Override // X.C0IAM
                                    public final String LIZLLL() {
                                        return String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime());
                                    }
                                };
                                break;
                            } else {
                                break;
                            }
                        case 3073698:
                            if (key.equals("d_i0")) {
                                final JSONObject value3 = entry.getValue();
                                c0iam = new C0IAM(value3) { // from class: X.0IAN
                                    @Override // X.C0IAM
                                    public final String LIZJ() {
                                        return "d_i0";
                                    }

                                    @Override // X.C0IAM
                                    public final String LIZLLL() {
                                        JSONArray jSONArrayOptJSONArray = this.c.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                                            return "";
                                        }
                                        String[] strArr = new String[jSONArrayOptJSONArray.length()];
                                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                            try {
                                                strArr[i] = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.im.DI0Loader", "lo", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                        }
                                        Logger.debug();
                                        try {
                                            C0IAE c0iae = this.d;
                                            if (c0iae == null) {
                                                return "";
                                            }
                                            return c0iae.LIZIZ(strArr);
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.extra_finger.im.DI0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                            if (e2.getCause() != null) {
                                                this.b = e2.getCause().getMessage();
                                                return "";
                                            }
                                            this.b = e2.getMessage();
                                            return "";
                                        }
                                    }
                                };
                                break;
                            } else {
                                break;
                            }
                        case 3073822:
                            if (key.equals("d_m0")) {
                                final JSONObject value4 = entry.getValue();
                                c0iam = new C0IAM(value4) { // from class: X.0I1B
                                    @Override // X.C0IAM
                                    public final String LIZJ() {
                                        return "d_m0";
                                    }

                                    @Override // X.C0IAM
                                    public final String LIZLLL() throws Throwable {
                                        MediaDrm mediaDrm;
                                        try {
                                            int i = Build.VERSION.SDK_INT;
                                            mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
                                            try {
                                                try {
                                                    String strLIZ = C440250H8a.LIZ(mediaDrm.getPropertyByteArray("deviceUniqueId"));
                                                    if (i >= 28) {
                                                        try {
                                                            mediaDrm.close();
                                                            return strLIZ;
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.im.DM0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                            if (e.getCause() != null) {
                                                                this.b = e.getCause().getMessage();
                                                                return strLIZ;
                                                            }
                                                            this.b = e.getMessage();
                                                            return strLIZ;
                                                        }
                                                    }
                                                    try {
                                                        mediaDrm.release();
                                                        return strLIZ;
                                                    } catch (Exception e2) {
                                                        CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.extra_finger.im.DM0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                        if (e2.getCause() != null) {
                                                            this.b = e2.getCause().getMessage();
                                                            return strLIZ;
                                                        }
                                                        this.b = e2.getMessage();
                                                        return strLIZ;
                                                    }
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.im.DM0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                    if (e.getCause() != null) {
                                                        this.b = e.getCause().getMessage();
                                                    } else {
                                                        this.b = e.getMessage();
                                                    }
                                                    if (Build.VERSION.SDK_INT >= 28) {
                                                        if (mediaDrm != null) {
                                                            try {
                                                                mediaDrm.close();
                                                                return "";
                                                            } catch (Exception e4) {
                                                                CatcherTrace.reportThrowable(e4, "c.s.a.dev4.dtrait.extra_finger.im.DM0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                                if (e4.getCause() != null) {
                                                                    this.b = e4.getCause().getMessage();
                                                                    return "";
                                                                }
                                                                this.b = e4.getMessage();
                                                                return "";
                                                            }
                                                        }
                                                        return "";
                                                    }
                                                    if (mediaDrm != null) {
                                                        try {
                                                            mediaDrm.release();
                                                            return "";
                                                        } catch (Exception e5) {
                                                            CatcherTrace.reportThrowable(e5, "c.s.a.dev4.dtrait.extra_finger.im.DM0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                            if (e5.getCause() != null) {
                                                                this.b = e5.getCause().getMessage();
                                                                return "";
                                                            }
                                                            this.b = e5.getMessage();
                                                            return "";
                                                        }
                                                    }
                                                    return "";
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    if (mediaDrm != null) {
                                                        try {
                                                            mediaDrm.close();
                                                            throw th;
                                                        } catch (Exception e6) {
                                                            CatcherTrace.reportThrowable(e6, "c.s.a.dev4.dtrait.extra_finger.im.DM0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                            if (e6.getCause() != null) {
                                                                this.b = e6.getCause().getMessage();
                                                                throw th;
                                                            }
                                                            this.b = e6.getMessage();
                                                            throw th;
                                                        }
                                                    }
                                                } else if (mediaDrm != null) {
                                                    try {
                                                        mediaDrm.release();
                                                        throw th;
                                                    } catch (Exception e7) {
                                                        CatcherTrace.reportThrowable(e7, "c.s.a.dev4.dtrait.extra_finger.im.DM0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                                        if (e7.getCause() != null) {
                                                            this.b = e7.getCause().getMessage();
                                                            throw th;
                                                        }
                                                        this.b = e7.getMessage();
                                                        throw th;
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e8) {
                                            e = e8;
                                            mediaDrm = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            mediaDrm = null;
                                        }
                                    }
                                };
                                break;
                            } else {
                                break;
                            }
                        case 3073977:
                            if (key.equals("d_r0")) {
                                final JSONObject value5 = entry.getValue();
                                c0iam = new C0IAM(value5) { // from class: X.0IAS
                                    @Override // X.C0IAM
                                    public final String LIZJ() {
                                        return "d_r0";
                                    }

                                    @Override // X.C0IAM
                                    public final String LIZLLL() {
                                        C0IAE c0iae;
                                        JSONArray jSONArrayOptJSONArray = this.c.optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                                        if (jSONArrayOptJSONArray == null) {
                                            return "";
                                        }
                                        String strOptString = "";
                                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                            try {
                                                strOptString = jSONArrayOptJSONArray.optString(i);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.extra_finger.im.DR0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                        try {
                                            c0iae = this.d;
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.extra_finger.im.DR0Loader", "lo", "java/lang/Exception", ProfileManager.VERSION);
                                            if (e2.getCause() != null) {
                                                this.b = e2.getCause().getMessage();
                                            } else {
                                                this.b = e2.getMessage();
                                                return "";
                                            }
                                        }
                                        if (c0iae == null) {
                                            return "";
                                        }
                                        String strLIZJ = c0iae.LIZJ(strOptString);
                                        if (TextUtils.isEmpty(strLIZJ)) {
                                            return "";
                                        }
                                        return strLIZJ;
                                    }
                                };
                                break;
                            } else {
                                break;
                            }
                        default:
                            continue;
                    }
                    ((ArrayList) this.LIZ).add(c0iam);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.abs5.AbsLoaderHandler", "addLoader", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C0IA2(Context context, C0IA6 c0ia6, C0IAH c0iah) {
        this.LIZLLL = c0ia6;
        this.LIZJ = c0iah;
        this.LIZIZ = context;
    }
}
