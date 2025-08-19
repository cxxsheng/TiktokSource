package com.bytedance.android.blender.base.core.util;

import X.InterfaceC631502Rq;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BlenderPreloadUtil {
    public static final BlenderPreloadUtil LIZ = new BlenderPreloadUtil();
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(".bytegecko.com");

    public static JSONObject LIZIZ(String str) {
        try {
            return new JSONObject(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.ble11", "gres1conjson", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine][preload] getResponseConfigJSON error", th);
            return null;
        }
    }

    public static String LIZJ(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        byte[] bArrProvideBytes = response.provideBytes();
        if (bArrProvideBytes != null) {
            Charset charsetForName = Charset.forName("utf-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            return new String(bArrProvideBytes, charsetForName);
        }
        return null;
    }

    public static boolean LJ(String sourceUrl, ArrayList allowedSuffixList) {
        String host;
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(allowedSuffixList, "allowedSuffixList");
        try {
            if (allowedSuffixList.size() == 0) {
                String str = Logger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[blender][preload] do not get ");
                sb.append(sourceUrl);
                sb.append(" allowed suffix list");
                Logger.LJ(StringBuilderCache.release(sb), "DoNotGetAllowedSuffix");
                return true;
            }
            Uri uri = Uri.parse(sourceUrl);
            Iterator it = allowedSuffixList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!Intrinsics.areEqual(uri.getHost(), "") && (host = uri.getHost()) != null && StringsKt__StringsJVMKt.endsWith$default(host, str2, false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.ble11", "securityDomainCheck", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[blender][preload] security domain check error", th);
            return true;
        }
    }

    public static void LIZ(String url, RequestParams requestParams, final InterfaceC631502Rq callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (requestParams == null) {
            requestParams = new RequestParams(null, 1, null);
            requestParams.LJIILLIIL = NetWorker.TTNet;
            requestParams.setBundle("template.js");
            requestParams.setChannel("ecommerce_instant_store_aweme");
            requestParams.LJIJI = true;
        }
        LIZLLL(url, requestParams, new InterfaceC631502Rq() { // from class: X.02Rp
            @Override // X.InterfaceC631502Rq
            public final void LIZ(Response res) {
                Intrinsics.checkNotNullParameter(res, "res");
                callback.LIZ(res);
            }

            @Override // X.InterfaceC631502Rq
            public final boolean LIZIZ(String sourceUrl, RequestParams params) {
                Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
                Intrinsics.checkNotNullParameter(params, "params");
                return callback.LIZIZ(sourceUrl, params);
            }
        });
    }

    public static void LIZLLL(String str, RequestParams requestParams, final InterfaceC631502Rq interfaceC631502Rq) {
        boolean zLIZIZ = interfaceC631502Rq.LIZIZ(str, requestParams);
        if (LJ(str, LIZIZ)) {
            if (zLIZIZ) {
                Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
                if (liveForest != null) {
                    liveForest.fetchResourceAsync(str, requestParams, new Function1<Response, Unit>() { // from class: com.bytedance.android.blender.base.core.util.BlenderPreloadUtil$innerLoader$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                            Response res = response;
                            Intrinsics.checkNotNullParameter(res, "res");
                            interfaceC631502Rq.LIZ(res);
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                return;
            }
        } else if (zLIZIZ) {
            String str2 = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[blender][forest] before load inner check failed, sourceUrl: ");
            sb.append(str);
            Logger.LJ(StringBuilderCache.release(sb), "BlenderForestLoadInnerCheckFail");
            return;
        }
        String str3 = Logger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[blender][forest] before load check failed, sourceUrl: ");
        sb2.append(str);
        Logger.LJ(StringBuilderCache.release(sb2), "BlenderForestLoadCheckFail");
    }
}
