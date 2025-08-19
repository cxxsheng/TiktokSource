package X;

import com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAdCommonApi;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.JsonObject;
import com.ss.android.ad.lynx.template.url.ITemplateDataFetcher;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.INetworkListenerV2;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import org.json.JSONObject;

/* renamed from: X.18nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21435118nq implements INetworkListenerCompat {
    public static IAdNetworkDepend LIZ() {
        return (IAdNetworkDepend) BDAServiceManager.getService(IAdNetworkDepend.class, null);
    }

    public static INetworkListener LIZIZ() {
        return (INetworkListener) BDAServiceManager.getService(INetworkListener.class, null);
    }

    @Override // com.ss.android.excitingvideo.INetworkListenerV2
    public final String getFetchApiUrlPrefix() {
        INetworkListenerV2 iNetworkListenerV2;
        IAdNetworkDepend iAdNetworkDependLIZ = LIZ();
        if (iAdNetworkDependLIZ != null) {
            return iAdNetworkDependLIZ.LIZJ();
        }
        INetworkListener iNetworkListenerLIZIZ = LIZIZ();
        if (!(iNetworkListenerLIZIZ instanceof INetworkListenerV2) || (iNetworkListenerV2 = (INetworkListenerV2) iNetworkListenerLIZIZ) == null) {
            return null;
        }
        return iNetworkListenerV2.getFetchApiUrlPrefix();
    }

    @Override // com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat
    public final byte[] downloadFile(String str) throws Throwable {
        boolean z;
        InputStream inputStreamIn;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Throwable th = null;
        if (z) {
            return null;
        }
        try {
            IAdNetworkDepend iAdNetworkDependLIZ = LIZ();
            if (iAdNetworkDependLIZ != null) {
                TypedInput typedInputBody = iAdNetworkDependLIZ.LIZ().downloadFile(str, null, null, false).execute().body();
                if (typedInputBody == null || (inputStreamIn = typedInputBody.in()) == null) {
                    return null;
                }
                try {
                    byte[] bytes = ByteStreamsKt.readBytes(inputStreamIn);
                    CloseableKt.closeFinally(inputStreamIn, null);
                    return bytes;
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.b.a.ad.rewarded.ru.NetworkListenerCompatImpl", "dowfi", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(inputStreamIn, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } else {
                ITemplateDataFetcher iTemplateDataFetcher = (ITemplateDataFetcher) BDAServiceManager.getService(ITemplateDataFetcher.class, null);
                if (iTemplateDataFetcher == null) {
                    return null;
                }
                return iTemplateDataFetcher.fetch(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.ru.NetworkListenerCompatImpl", "dowfi", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.error("downloadFile exception: ", e);
            return new byte[0];
        }
    }

    public static void LIZJ(String str, INetworkListener.NetworkCallback networkCallback) {
        Response.Builder builder = new Response.Builder();
        builder.errorCode(-1);
        builder.errorMessage(str);
        networkCallback.onResponse(builder.build());
    }

    @Override // com.ss.android.excitingvideo.INetworkListener
    public final void requestGet(String str, INetworkListener.NetworkCallback networkCallback) {
        if (networkCallback == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            IAdNetworkDepend iAdNetworkDependLIZ = LIZ();
            if (iAdNetworkDependLIZ != null) {
                iAdNetworkDependLIZ.LIZ().doGet(iAdNetworkDependLIZ.addCommonParams(str, true), null, null, false).enqueue(new C21435218nr(networkCallback, this));
                return;
            }
            if (LIZIZ() != null) {
                INetworkListener iNetworkListenerLIZIZ = LIZIZ();
                if (iNetworkListenerLIZIZ != null) {
                    iNetworkListenerLIZIZ.requestGet(str, networkCallback);
                    return;
                }
                return;
            }
            LIZJ("not implemented", networkCallback);
            return;
        }
        LIZJ("url is empty", networkCallback);
    }

    @Override // com.ss.android.excitingvideo.INetworkListenerV2
    public final void requestGet(String str, Map<String, String> map, INetworkListener.NetworkCallback networkCallback) {
        INetworkListenerV2 iNetworkListenerV2;
        List<Header> listLIZIZ;
        if (networkCallback == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            IAdNetworkDepend iAdNetworkDependLIZ = LIZ();
            if (iAdNetworkDependLIZ != null) {
                IAdCommonApi iAdCommonApiLIZ = iAdNetworkDependLIZ.LIZ();
                String strAddCommonParams = iAdNetworkDependLIZ.addCommonParams(str, true);
                if (map != null) {
                    listLIZIZ = C0E4M.LIZIZ(map);
                } else {
                    listLIZIZ = null;
                }
                iAdCommonApiLIZ.doGet(strAddCommonParams, null, listLIZIZ, false).enqueue(new C21435218nr(networkCallback, this));
                return;
            }
            if (LIZIZ() instanceof INetworkListenerV2) {
                INetworkListener iNetworkListenerLIZIZ = LIZIZ();
                if ((iNetworkListenerLIZIZ instanceof INetworkListenerV2) && (iNetworkListenerV2 = (INetworkListenerV2) iNetworkListenerLIZIZ) != null) {
                    iNetworkListenerV2.requestGet(str, map, networkCallback);
                    return;
                }
                return;
            }
            LIZJ("not implemented", networkCallback);
            return;
        }
        LIZJ("url is empty", networkCallback);
    }

    @Override // com.ss.android.excitingvideo.INetworkListenerV2
    public final void requestPostForm(String str, Map<String, String> map, Map<String, String> map2, INetworkListener.NetworkCallback networkCallback) {
        INetworkListenerV2 iNetworkListenerV2;
        if (networkCallback == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            IAdNetworkDepend iAdNetworkDependLIZ = LIZ();
            List<Header> listLIZIZ = null;
            if (iAdNetworkDependLIZ != null) {
                IAdCommonApi iAdCommonApiLIZ = iAdNetworkDependLIZ.LIZ();
                String strAddCommonParams = iAdNetworkDependLIZ.addCommonParams(str, true);
                if (map2 != null) {
                    listLIZIZ = C0E4M.LIZIZ(map2);
                }
                iAdCommonApiLIZ.doPostForm(strAddCommonParams, map, null, listLIZIZ, false).enqueue(new C21435218nr(networkCallback, this));
                return;
            }
            if (LIZIZ() instanceof INetworkListenerV2) {
                INetworkListener iNetworkListenerLIZIZ = LIZIZ();
                if ((iNetworkListenerLIZIZ instanceof INetworkListenerV2) && (iNetworkListenerV2 = (INetworkListenerV2) iNetworkListenerLIZIZ) != null) {
                    iNetworkListenerV2.requestPostForm(str, map, map2, networkCallback);
                    return;
                }
                return;
            }
            LIZJ("not implemented", networkCallback);
            return;
        }
        LIZJ("url is empty", networkCallback);
    }

    @Override // com.ss.android.excitingvideo.INetworkListenerV2
    public final void requestPostJson(String str, JSONObject jSONObject, Map<String, String> map, INetworkListener.NetworkCallback networkCallback) {
        INetworkListenerV2 iNetworkListenerV2;
        List<Header> listLIZIZ;
        if (networkCallback == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            IAdNetworkDepend iAdNetworkDependLIZ = LIZ();
            JsonObject jsonObjectLIZIZ = null;
            if (iAdNetworkDependLIZ != null) {
                IAdCommonApi iAdCommonApiLIZ = iAdNetworkDependLIZ.LIZ();
                String strAddCommonParams = iAdNetworkDependLIZ.addCommonParams(str, true);
                if (map != null) {
                    listLIZIZ = C0E4M.LIZIZ(map);
                } else {
                    listLIZIZ = null;
                }
                if (jSONObject != null) {
                    jsonObjectLIZIZ = GsonUtilKt.LIZIZ(jSONObject);
                }
                iAdCommonApiLIZ.doPostJson(strAddCommonParams, jsonObjectLIZIZ, null, listLIZIZ, false).enqueue(new C21435218nr(networkCallback, this));
                return;
            }
            if (LIZIZ() instanceof INetworkListenerV2) {
                INetworkListener iNetworkListenerLIZIZ = LIZIZ();
                if ((iNetworkListenerLIZIZ instanceof INetworkListenerV2) && (iNetworkListenerV2 = (INetworkListenerV2) iNetworkListenerLIZIZ) != null) {
                    iNetworkListenerV2.requestPostJson(str, jSONObject, map, networkCallback);
                    return;
                }
                return;
            }
            LIZJ("not implemented", networkCallback);
            return;
        }
        LIZJ("url is empty", networkCallback);
    }
}
