package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IAE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAE {
    public final Class<?> LIZ;

    public C0IAE() {
        try {
            this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.deviceregister.nativeManager.NativeLogManager");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.man.DTraitNativeManager", "<i", "java/lang/Exception", ProfileManager.VERSION);
            DTraitLogLevel dTraitLogLevel = DTraitLogLevel.ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("native反射失败");
            sb.append(e.getMessage());
            C0IAC.LIZJ(dTraitLogLevel, "[device]", "DTraitNativeManager", StringBuilderCache.release(sb), e);
        }
    }

    public final String LIZ(String str) {
        String str2;
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return "";
        }
        try {
            str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getDA0Result", String.class), null, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.man.DTraitNativeManager", "getA0Result", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        return str2;
    }

    public final String LIZJ(String str) {
        String str2;
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return "";
        }
        try {
            str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getDM0Result", String.class), null, new Object[]{str});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.man.DTraitNativeManager", "getM0Result", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (TextUtils.isEmpty(str2)) {
            return "";
        }
        return str2;
    }

    public final String LIZIZ(String[] strArr) throws JSONException {
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return "";
        }
        try {
            int[] iArr = (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getDI0Result", String[].class), null, new Object[]{strArr});
            if (iArr != null && iArr.length > 0) {
                JSONObject jSONObject = new JSONObject();
                for (int i = 0; i < iArr.length; i++) {
                    jSONObject.put(strArr[i], iArr[i]);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.man.DTraitNativeManager", "getDI0Result", "java/lang/Exception", ProfileManager.VERSION);
        }
        return "";
    }

    public final byte[] LIZLLL(Map map, int i, String str) {
        Class<?> cls = this.LIZ;
        if (cls == null) {
            return new byte[0];
        }
        try {
            Class<?> cls2 = Integer.TYPE;
            byte[] bArr = (byte[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getMMMapResult", Map.class, cls2, cls2, String.class), null, new Object[]{map, Integer.valueOf(i), 0, str});
            if (bArr != null) {
                return bArr;
            }
            C0IAC.LIZJ(DTraitLogLevel.ERROR, "[device]", "DTraitNativeManager", "getMMMapResult map result is null", null);
            return new byte[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.man.DTraitNativeManager", "getMMMapResult", "java/lang/Exception", ProfileManager.VERSION);
            DTraitLogLevel dTraitLogLevel = DTraitLogLevel.ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMMMapResult error");
            sb.append(e.getMessage());
            C0IAC.LIZJ(dTraitLogLevel, "[device]", "DTraitNativeManager", StringBuilderCache.release(sb), e);
            return new byte[0];
        }
    }
}
