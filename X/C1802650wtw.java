package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.PlatformHandlerThread;
import com.bytedance.minigame.merge.appbase.service.protocol.storage.StorageService;
import com.tt.miniapphost.AppBrandLogger;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONArray;

/* renamed from: X.0wtw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1802650wtw {
    public static final HashMap<String, AbstractC1802640wtv> LIZ = new HashMap<>();

    public static AbstractC1802640wtv LIZIZ(String str) {
        return LIZJ(str, StorageService.StorageType.Developer);
    }

    public static JSONArray LIZ(String str) {
        Set<String> setKeySet = LIZIZ(str).LIZLLL().getAll().keySet();
        JSONArray jSONArray = new JSONArray();
        if (setKeySet != null) {
            for (String str2 : setKeySet) {
                if (str2 == null) {
                    PlatformHandlerThread.getBackgroundHandler().post(new RunnableC1802610wts());
                    AppBrandLogger.eWithThrowable("AbsKVStorage", "Key is null", new Exception("Null Key"));
                } else if (!str2.endsWith("__type__")) {
                    jSONArray.put(str2);
                }
            }
        }
        return jSONArray;
    }

    public static AbstractC1802640wtv LIZJ(final String str, StorageService.StorageType storageType) {
        String strRelease;
        AbstractC1802640wtv abstractC1802640wtv;
        HashMap<String, AbstractC1802640wtv> map = LIZ;
        synchronized (map) {
            if (storageType.isGlobal()) {
                strRelease = storageType.name();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(storageType.name());
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            }
            abstractC1802640wtv = map.get(strRelease);
            if (abstractC1802640wtv == null) {
                int i = C1802630wtu.LIZ[storageType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            abstractC1802640wtv = new AbstractC1802640wtv(str) { // from class: X.0wtx
                                @Override // X.AbstractC1802640wtv
                                public final String LIZIZ(String str2) {
                                    Application hostApplication = HostAppInfoUtil.getHostApplication();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("mgl_i_permanent_storage");
                                    sb2.append(this.LIZ);
                                    SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(hostApplication, StringBuilderCache.release(sb2));
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(str2);
                                    sb3.append("__type__");
                                    String strRelease2 = StringBuilderCache.release(sb3);
                                    if (sharedPreferencesLIZIZ.contains(strRelease2)) {
                                        String string = sharedPreferencesLIZIZ.getString(strRelease2, null);
                                        if (string != null) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("sync dataType from error sp, key:");
                                            sb4.append(strRelease2);
                                            sb4.append(", value: ");
                                            sb4.append(string);
                                            sb4.append("appId: ");
                                            sb4.append(this.LIZ);
                                            BdpLogger.i("ExternalStorage", StringBuilderCache.release(sb4));
                                            Application hostApplication2 = HostAppInfoUtil.getHostApplication();
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("mgl_storage_");
                                            sb5.append(this.LIZ);
                                            C0JRY.LIZIZ(hostApplication2, StringBuilderCache.release(sb5)).edit().putString(strRelease2, string).commit();
                                        }
                                        sharedPreferencesLIZIZ.edit().remove(strRelease2).commit();
                                        return string;
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("get dataType from normal sp, key:");
                                    sb6.append(str2);
                                    sb6.append("appId: ");
                                    sb6.append(this.LIZ);
                                    BdpLogger.i("ExternalStorage", StringBuilderCache.release(sb6));
                                    return super.LJ(strRelease2);
                                }

                                @Override // X.AbstractC1802640wtv
                                public final String LJ(String str2) {
                                    Application hostApplication = HostAppInfoUtil.getHostApplication();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("mgl_i_permanent_storage");
                                    sb2.append(this.LIZ);
                                    SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(hostApplication, StringBuilderCache.release(sb2));
                                    if (sharedPreferencesLIZIZ.contains(str2)) {
                                        String string = sharedPreferencesLIZIZ.getString(str2, null);
                                        if (string != null) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("sync value from error sp, key:");
                                            sb3.append(str2);
                                            sb3.append(", value: ");
                                            sb3.append(string);
                                            sb3.append("appId: ");
                                            sb3.append(this.LIZ);
                                            BdpLogger.i("ExternalStorage", StringBuilderCache.release(sb3));
                                            Application hostApplication2 = HostAppInfoUtil.getHostApplication();
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("mgl_storage_");
                                            sb4.append(this.LIZ);
                                            C0JRY.LIZIZ(hostApplication2, StringBuilderCache.release(sb4)).edit().putString(str2, string).commit();
                                        }
                                        sharedPreferencesLIZIZ.edit().remove(str2).commit();
                                        return string;
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("get value from normal sp, key:");
                                    sb5.append(str2);
                                    sb5.append("appId: ");
                                    sb5.append(this.LIZ);
                                    BdpLogger.i("ExternalStorage", StringBuilderCache.release(sb5));
                                    return super.LJ(str2);
                                }
                            };
                        } else {
                            abstractC1802640wtv = new AbstractC1802640wtv() { // from class: X.0wtz
                            };
                        }
                    } else {
                        abstractC1802640wtv = new AbstractC1802640wtv() { // from class: X.0wu0
                        };
                    }
                } else {
                    abstractC1802640wtv = new AbstractC1802640wtv(str) { // from class: X.0wu1
                    };
                }
                map.put(strRelease, abstractC1802640wtv);
            }
        }
        return abstractC1802640wtv;
    }
}
