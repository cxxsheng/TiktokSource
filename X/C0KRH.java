package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.PermissionState;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0KRH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KRH extends C0KRI {
    public final void LIZLLL(Context context, final C0KRG c0krg, final CompletionBlock<C0KRE> completionBlock) throws Throwable {
        final LinkedHashMap linkedHashMapLinkedMapOf;
        if (c0krg.getFormDataBody() != null) {
            List<C0KRK> formDataBody = c0krg.getFormDataBody();
            Intrinsics.checkNotNull(formDataBody);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(formDataBody, 10));
            for (C0KRK c0krk : formDataBody) {
                File fileLIZJ = LIZJ(context, c0krk.getValue(), completionBlock, c0krk.getKey());
                if (fileLIZJ != null) {
                    arrayList.add(new Pair(c0krk.getKey(), fileLIZJ));
                } else {
                    return;
                }
            }
            linkedHashMapLinkedMapOf = new LinkedHashMap();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                linkedHashMapLinkedMapOf.put(pair.getFirst(), pair.getSecond());
            }
        } else if (c0krg.getFilePath().length() > 0) {
            File fileLIZJ2 = LIZJ(context, c0krg.getFilePath(), completionBlock, "filePath");
            if (fileLIZJ2 == null || (linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", fileLIZJ2))) == null) {
                return;
            }
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, "filePath or formDataBody can not be null.", null, 4, null);
            return;
        }
        provideContext(XBaseRuntime.class);
        XBaseRuntime.Companion.getINSTANCE();
        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
        Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
        normalExecutor.execute(new Runnable() { // from class: X.0KRF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                XBaseRuntime instance;
                IHostNetworkDepend c1525120pgJ;
                C0KYX c0kyx = C0KYX.LIZ;
                Map<String, Object> header = c0krg.getHeader();
                c0kyx.getClass();
                LinkedHashMap linkedHashMapLJII = C0KYX.LJII(header);
                Map mapLIZLLL = C0KYX.LIZLLL(c0krg.getParams());
                final CompletionBlock<C0KRE> completionBlock2 = completionBlock;
                C08DJ c08dj = new C08DJ() { // from class: X.0KRD
                    @Override // X.C08DJ
                    public final void LIZJ(int i, Integer num, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        CompletionBlock<C0KRE> completionBlock3 = completionBlock2;
                        String message = throwable.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, message, null, 4, null);
                    }

                    @Override // X.C08DJ
                    public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                        List<String> arrayList2;
                        String str;
                        String str2 = "";
                        Intrinsics.checkNotNullParameter(body, "body");
                        Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                        try {
                            Gson gson = C1146710fpy.LIZ;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                            C521670KRe c521670KReLIZ = ((C0KRC) C1146710fpy.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0KRC.class)).LIZ();
                            if (c521670KReLIZ == null || (arrayList2 = c521670KReLIZ.LIZ()) == null) {
                                arrayList2 = new ArrayList<>();
                            }
                            CompletionBlock<C0KRE> completionBlock3 = completionBlock2;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KRE.class));
                            C0KRE c0kre = (C0KRE) xBaseModelCreateXModel;
                            if (!(!arrayList2.isEmpty())) {
                                str = "";
                            } else {
                                str = arrayList2.get(0);
                            }
                            c0kre.setUrl(str);
                            c0kre.setUri(String.valueOf(c521670KReLIZ));
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<String> itKeys = body.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "body.keys()");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                Object obj = body.get(key);
                                Intrinsics.checkNotNullExpressionValue(obj, "body.get(key)");
                                linkedHashMap.put(key, obj);
                            }
                            c0kre.setResponse(linkedHashMap);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.xb.med.idl2.XUploadImageMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            CompletionBlock<C0KRE> completionBlock4 = completionBlock2;
                            String message = th.getMessage();
                            if (message != null) {
                                str2 = message;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock4, 0, str2, null, 4, null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("parse post response body failed ");
                            sb.append(th.getMessage());
                            C1499270p0c.LIZ(StringBuilderCache.release(sb));
                        }
                    }

                    @Override // X.C08DJ
                    public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap, String str, Throwable th, Integer num, int i) {
                        C0KRB.LIZ(jSONObject, linkedHashMap, str, th);
                        return null;
                    }
                };
                String url = c0krg.getUrl();
                LinkedHashMap<String, File> linkedHashMap = linkedHashMapLinkedMapOf;
                C0KRH c0krh = this;
                c0krh.getClass();
                XBaseRuntime xBaseRuntime = (XBaseRuntime) c0krh.provideContext(XBaseRuntime.class);
                if ((xBaseRuntime == null || (c1525120pgJ = xBaseRuntime.LJIIIIZZ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance.LJIIIIZZ) == null)) {
                    c1525120pgJ = new C1525120pgJ();
                }
                C0KYX.LJIILJJIL(c0kyx, url, linkedHashMapLJII, linkedHashMap, mapLIZLLL, c08dj, c1525120pgJ);
            }
        });
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) throws Throwable {
        String str;
        IHostPermissionDepend iHostPermissionDepend;
        XBaseRuntime instance;
        IHostPermissionDepend iHostPermissionDepend2;
        final C0KRG params = (C0KRG) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        final Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        XBridgeMethodHelper.INSTANCE.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
            return;
        }
        C531740KmX.LIZ.getClass();
        if (C531740KmX.LIZIZ(context)) {
            str = "android.permission.READ_MEDIA_IMAGES";
        } else {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if (xBaseRuntime == null || (iHostPermissionDepend = xBaseRuntime.LJIIJ) == null) {
            XBaseRuntime instance2 = XBaseRuntime.Companion.getINSTANCE();
            if (instance2 != null) {
                iHostPermissionDepend = instance2.LJIIJ;
            } else {
                iHostPermissionDepend = null;
            }
        }
        if (iHostPermissionDepend != null && iHostPermissionDepend.isPermissionAllGranted(activityLIZ, str)) {
            LIZLLL(context, params, callback);
            return;
        }
        XBaseRuntime xBaseRuntime2 = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime2 != null && (iHostPermissionDepend2 = xBaseRuntime2.LJIIJ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostPermissionDepend2 = instance.LJIIJ) != null)) {
            iHostPermissionDepend2.requestPermission(activityLIZ, new String[]{str}, new OnPermissionCallback() { // from class: X.0KRJ
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
                public final void onResult(boolean z, Map<String, ? extends PermissionState> result) throws Throwable {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        this.LIZ.LIZLLL(context, params, callback);
                    } else {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "request permission denied", null, 4, null);
                    }
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "uploadImageDepend is null", null, 4, null);
    }

    public final File LIZJ(Context context, String str, CompletionBlock<C0KRE> completionBlock, String str2) throws Throwable {
        boolean z;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The file path should not be empty.The key is ");
            sb.append(str2);
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, StringBuilderCache.release(sb), null, 4, null);
            return null;
        }
        C531740KmX.LIZ.getClass();
        String strLIZ = C531740KmX.LIZ(context, str);
        if (strLIZ == null || strLIZ.length() == 0) {
            z2 = true;
        }
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("File is not exist.The key is ");
            sb2.append(str2);
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb2), null, 4, null);
            return null;
        }
        File file = new File(strLIZ);
        if (file.exists() && file.length() != 0) {
            if (!file.isFile()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("File is not file.The key is ");
                sb3.append(str2);
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb3), null, 4, null);
                return null;
            }
            return file;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("File is not exist.The key is ");
        sb4.append(str2);
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb4), null, 4, null);
        return null;
    }
}
