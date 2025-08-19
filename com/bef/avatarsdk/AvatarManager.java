package com.bef.avatarsdk;

import X.C1766450vxY;
import android.content.Context;
import com.GlobalProxyLancet;
import java.util.Collections;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AvatarManager {
    public static final AvatarManager LJ = new AvatarManager();
    public Context LIZIZ;
    public Driver LIZLLL;
    public final ReentrantLock LIZ = new ReentrantLock();
    public long LIZJ = 0;

    private native long nativeCreateAvatarApp(Context context, String str);

    private native long nativeCreateBuiltInDriver(long j, int i, String str);

    private native int nativeDestroyAvatarApp(long j);

    public static native String nativeGetAvatarCoreVersion();

    public static native long nativeGetSDKCaps();

    private native int nativeInitResourceFinder(long j, long j2);

    private native long nativeLoadBuiltInCVAvatar(long j, String str, String str2, int i, String str3);

    static {
        C1766450vxY.LIZ(Collections.singletonList("effect"));
    }

    public final void LJFF() {
        try {
            try {
                this.LIZ.lock();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.LIZ.unlock();
        }
    }

    public final void LIZIZ() {
        try {
            try {
                this.LIZ.lock();
                Driver driver = this.LIZLLL;
                if (driver != null) {
                    driver.LIZ();
                    this.LIZLLL = null;
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.LIZ.unlock();
        }
    }

    public final void LJ() {
        try {
            try {
                this.LIZ.lock();
                if (this.LIZJ != 0) {
                    LJFF();
                    LIZIZ();
                    nativeDestroyAvatarApp(this.LIZJ);
                    this.LIZJ = 0L;
                    this.LIZIZ = null;
                }
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            this.LIZ.unlock();
        }
    }

    public final void LIZ() {
        Driver driver;
        if (this.LIZLLL == null) {
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("driverType", 2);
                    jSONObject.put("modelPathName", "lip_sync");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    try {
                        this.LIZ.lock();
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        this.LIZ.unlock();
                        driver = null;
                    }
                    if (this.LIZIZ != null) {
                        long j = this.LIZJ;
                        if (j != 0) {
                            long jNativeCreateBuiltInDriver = nativeCreateBuiltInDriver(j, 2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            if (jNativeCreateBuiltInDriver != 0) {
                                driver = new Driver(jNativeCreateBuiltInDriver);
                                this.LIZLLL = driver;
                                return;
                            }
                            throw new RuntimeException("Failed to create built-in driver!");
                        }
                    }
                    throw new RuntimeException("createBuiltinDriver fail! create avatar app first.");
                } catch (JSONException unused) {
                    throw new RuntimeException("createBuiltinLipSyncDriver failed to construct driver spec json text. internal error!");
                }
            } finally {
                this.LIZ.unlock();
            }
        }
        throw new RuntimeException("createBuiltinLipSyncDriver need destroy last driver.");
    }

    public final void LIZLLL(long j) {
        nativeInitResourceFinder(0L, j);
    }

    public final void LIZJ(Context context, String str, String str2, String str3) {
        try {
            this.LIZ.lock();
            AvatarEnv.LIZ();
        } catch (JSONException unused) {
        } catch (Throwable th) {
            this.LIZ.unlock();
            throw th;
        }
        if (this.LIZJ == 0) {
            if (context != null && str != null && str2 != null) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("defaultAIModelPath", str);
                jSONObject2.put("desiredAvatarCacheDirectory", str2);
                jSONObject2.put("cvAvatarWorkMode", 3);
                jSONObject2.put("cgAvatarWorkMode", 0);
                jSONObject2.put("appAssetPath", str3);
                jSONObject.put("appSettings", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("debugLogMasks", 1);
                jSONObject.put("logSettings", jSONObject3);
                this.LIZJ = nativeCreateAvatarApp(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                this.LIZIZ = context;
                this.LIZ.unlock();
                return;
            }
            throw new RuntimeException("invalid parameter!");
        }
        throw new RuntimeException("AvatarManager need be uninit to init again!");
    }
}
