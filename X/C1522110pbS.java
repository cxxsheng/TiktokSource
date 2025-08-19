package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.auth.ILocalStorage;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522110pbS extends AbstractC1522160pbX {
    public final String LIZIZ = "RemotePermissionConfigLoader";

    @Override // X.AbstractC1522160pbX
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1522160pbX
    public final JSONObject LIZIZ() throws JSONException {
        String strProvideRemoteConfigUrl;
        String strDoPost;
        JSONObject jSONObjectOptJSONObject;
        IPermissionConfigProvider iPermissionConfigProvider = this.LIZ;
        if (iPermissionConfigProvider != null && (strProvideRemoteConfigUrl = iPermissionConfigProvider.provideRemoteConfigUrl()) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                IPermissionConfigProvider iPermissionConfigProvider2 = this.LIZ;
                if (iPermissionConfigProvider2 != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("aid", iPermissionConfigProvider2.provideAppId());
                    jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, iPermissionConfigProvider2.provideAppVersion());
                    jSONObject2.put("os", 0);
                    jSONObject2.put("device_id", iPermissionConfigProvider2.provideDeviceId());
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("channel", "_jsb_auth");
                    jSONObject3.put("local_version", 0);
                    jSONArray.put(jSONObject3);
                    for (String str : iPermissionConfigProvider2.provideNamespaces()) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("channel", "_jsb_auth." + str);
                        jSONObject4.put("local_version", 0);
                        jSONArray.put(jSONObject4);
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put(iPermissionConfigProvider2.provideGeckoAccessKey(), jSONArray);
                    jSONObject.put("common", jSONObject2);
                    jSONObject.put("deployment", jSONObject5);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.aut.loa.rem17", "cfetpbo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "createFetchParamsBody().toString()");
            IPermissionConfigProvider iPermissionConfigProvider3 = this.LIZ;
            if (iPermissionConfigProvider3 != null) {
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                strDoPost = iPermissionConfigProvider3.doPost(strProvideRemoteConfigUrl, null, "application/json", bytes);
            } else {
                strDoPost = null;
            }
            if (strDoPost != null) {
                try {
                    JSONObject jSONObject6 = new JSONObject(strDoPost);
                    int iOptInt = jSONObject6.optInt("status");
                    if (iOptInt == 0) {
                        jSONObjectOptJSONObject = jSONObject6.optJSONObject("data");
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.LIZIZ);
                        sb.append(": load failed, status=");
                        sb.append(iOptInt);
                        XBridge.LIZ(StringBuilderCache.release(sb));
                        jSONObjectOptJSONObject = null;
                    }
                    if (C598802Fb.LIZ) {
                        LJ(jSONObjectOptJSONObject);
                        return jSONObject6;
                    }
                    LIZLLL(jSONObjectOptJSONObject);
                    return jSONObject6;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.aut.loa.rem17", "lo", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.LIZIZ);
                    sb2.append(": load failed, e=");
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    sb2.append(message);
                    XBridge.LIZ(StringBuilderCache.release(sb2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public final void LIZLLL(JSONObject jSONObject) throws JSONException {
        ILocalStorage iLocalStorageProvideLocalStorage;
        ILocalStorage iLocalStorageProvideLocalStorage2;
        Iterator<String> itKeys;
        ILocalStorage iLocalStorageProvideLocalStorage3;
        if (jSONObject != null) {
            IPermissionConfigProvider iPermissionConfigProvider = this.LIZ;
            Object objLIZJ = null;
            if (iPermissionConfigProvider != null && (iLocalStorageProvideLocalStorage3 = iPermissionConfigProvider.provideLocalStorage()) != null) {
                objLIZJ = C1522140pbV.LIZJ(iLocalStorageProvideLocalStorage3);
            }
            if (!C1522140pbV.LIZ(objLIZJ)) {
                Intrinsics.checkNotNull(objLIZJ);
                JSONObject jSONObjectLIZIZ = C1522140pbV.LIZIZ(objLIZJ);
                JSONObject jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("packages");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("packages");
                    if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObjectOptJSONObject.put(next, JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject2, next));
                        }
                    }
                    jSONObject = jSONObjectLIZIZ;
                }
            }
            if (C1522140pbV.LIZ) {
                IPermissionConfigProvider iPermissionConfigProvider2 = this.LIZ;
                if (iPermissionConfigProvider2 != null && (iLocalStorageProvideLocalStorage2 = iPermissionConfigProvider2.provideLocalStorage()) != null) {
                    iLocalStorageProvideLocalStorage2.writeObject("com.bytedance.sdk.xbridge.cn.protocol.permission.permission_config_response", jSONObject);
                    return;
                }
                return;
            }
            IPermissionConfigProvider iPermissionConfigProvider3 = this.LIZ;
            if (iPermissionConfigProvider3 == null || (iLocalStorageProvideLocalStorage = iPermissionConfigProvider3.provideLocalStorage()) == null) {
                return;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "needSaveConfig.toString()");
            iLocalStorageProvideLocalStorage.write("com.bytedance.sdk.xbridge.cn.protocol.permission.permission_config_response", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public final void LJ(JSONObject jSONObject) throws JSONException {
        ILocalStorage iLocalStorageProvideLocalStorage;
        ILocalStorage iLocalStorageProvideLocalStorage2;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Object objLIZJ;
        ILocalStorage iLocalStorageProvideLocalStorage3;
        if (jSONObject != null) {
            JSONObject jSONObjectLIZIZ = C598802Fb.LIZIZ;
            if (jSONObjectLIZIZ == null) {
                IPermissionConfigProvider iPermissionConfigProvider = this.LIZ;
                if (iPermissionConfigProvider != null && (iLocalStorageProvideLocalStorage3 = iPermissionConfigProvider.provideLocalStorage()) != null) {
                    objLIZJ = C1522140pbV.LIZJ(iLocalStorageProvideLocalStorage3);
                } else {
                    objLIZJ = null;
                }
                if (!C1522140pbV.LIZ(objLIZJ)) {
                    Intrinsics.checkNotNull(objLIZJ);
                    jSONObjectLIZIZ = C1522140pbV.LIZIZ(objLIZJ);
                }
            }
            if (!C1522140pbV.LIZ(jSONObjectLIZIZ)) {
                if (jSONObjectLIZIZ != null) {
                    jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("packages");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("packages");
                if (jSONObjectOptJSONObject2 != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                    boolean z = false;
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject2, next);
                            if (jSONObjectOptJSONObject != null) {
                                jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(next);
                            } else {
                                jSONArrayOptJSONArray = null;
                            }
                            if (z || !C598802Fb.LIZ(jSONArray, jSONArrayOptJSONArray)) {
                                if (jSONObjectOptJSONObject != null) {
                                    jSONObjectOptJSONObject.put(next, jSONArray);
                                }
                                z = true;
                            }
                        }
                    }
                    jSONObject = jSONObjectLIZIZ;
                    if (!z) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (C1522140pbV.LIZ) {
                IPermissionConfigProvider iPermissionConfigProvider2 = this.LIZ;
                if (iPermissionConfigProvider2 != null && (iLocalStorageProvideLocalStorage2 = iPermissionConfigProvider2.provideLocalStorage()) != null) {
                    Intrinsics.checkNotNull(jSONObject);
                    iLocalStorageProvideLocalStorage2.writeObject("com.bytedance.sdk.xbridge.cn.protocol.permission.permission_config_response", jSONObject);
                    return;
                }
                return;
            }
            IPermissionConfigProvider iPermissionConfigProvider3 = this.LIZ;
            if (iPermissionConfigProvider3 == null || (iLocalStorageProvideLocalStorage = iPermissionConfigProvider3.provideLocalStorage()) == null) {
                return;
            }
            iLocalStorageProvideLocalStorage.write("com.bytedance.sdk.xbridge.cn.protocol.permission.permission_config_response", String.valueOf(jSONObject));
        }
    }
}
