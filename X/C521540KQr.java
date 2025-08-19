package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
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
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0KQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521540KQr extends C0KM1 {
    public final void LIZJ(Context context, final InterfaceC520700KNl interfaceC520700KNl, final CompletionBlock<C0KM3> completionBlock) throws Throwable {
        boolean z;
        boolean z2;
        boolean z3;
        if (interfaceC520700KNl.getFilePath().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String filePath = interfaceC520700KNl.getFilePath();
            if (filePath != null && filePath.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The file path should not be empty.The key is ");
                sb.append("filePath");
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, StringBuilderCache.release(sb), null, 4, null);
                return;
            }
            C531740KmX.LIZ.getClass();
            String strLIZ = C531740KmX.LIZ(context, filePath);
            if (strLIZ != null && strLIZ.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("File is not exist.The key is ");
                sb2.append("filePath");
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb2), null, 4, null);
                return;
            }
            File file = new File(strLIZ);
            if (file.exists() && file.length() != 0) {
                if (!file.isFile()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("File is not file.The key is ");
                    sb3.append("filePath");
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb3), null, 4, null);
                    return;
                }
                final LinkedHashMap linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", file));
                if (linkedHashMapLinkedMapOf == null) {
                    return;
                }
                provideContext(XBaseRuntime.class);
                XBaseRuntime.Companion.getINSTANCE();
                ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
                normalExecutor.execute(new Runnable() { // from class: X.0KQp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XBaseRuntime instance;
                        IHostNetworkDepend c1525120pgJ;
                        XBaseRuntime instance2;
                        C0KYX c0kyx = C0KYX.LIZ;
                        Map<String, Object> header = interfaceC520700KNl.getHeader();
                        c0kyx.getClass();
                        LinkedHashMap linkedHashMapLJII = C0KYX.LJII(header);
                        Map mapLIZLLL = C0KYX.LIZLLL(interfaceC520700KNl.getParams());
                        final CompletionBlock<C0KM3> completionBlock2 = completionBlock;
                        C08DJ c08dj = new C08DJ() { // from class: X.0KRA
                            @Override // X.C08DJ
                            public final void LIZJ(int i, Integer num, Throwable throwable) {
                                int i2;
                                Integer num2;
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                if (throwable instanceof NetworkNotAvailabeException) {
                                    i2 = -1001;
                                } else {
                                    i2 = 0;
                                }
                                CompletionBlock<C0KM3> completionBlock3 = completionBlock2;
                                String message = throwable.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KM3.class));
                                C0KM3 c0km3 = (C0KM3) xBaseModelCreateXModel;
                                int iIntValue = -408;
                                if (num != null) {
                                    num2 = num;
                                } else {
                                    num2 = -408;
                                }
                                c0km3.setHttpCode(num2);
                                c0km3.setClientCode(Integer.valueOf(i));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (num != null) {
                                    iIntValue = num.intValue();
                                }
                                linkedHashMap.put("errCode", Integer.valueOf(iIntValue));
                                String message2 = throwable.getMessage();
                                if (message2 == null) {
                                    message2 = "";
                                }
                                linkedHashMap.put("message", message2);
                                linkedHashMap.put("prompts", "");
                                c0km3.setResponse(linkedHashMap);
                                completionBlock3.onFailure(i2, message, (XBaseResultModel) xBaseModelCreateXModel);
                            }

                            @Override // X.C08DJ
                            public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                                int iIntValue;
                                List<String> arrayList;
                                String str;
                                Intrinsics.checkNotNullParameter(body, "body");
                                Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                                String str2 = "";
                                if (num == null) {
                                    iIntValue = -1;
                                } else {
                                    try {
                                        iIntValue = num.intValue();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ie.xb.med.idl2.XUploadFileMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                        CompletionBlock<C0KM3> completionBlock3 = completionBlock2;
                                        String message = th.getMessage();
                                        if (message != null) {
                                            str2 = message;
                                        }
                                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, str2, null, 4, null);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("parse post response body failed ");
                                        sb4.append(th.getMessage());
                                        C1499270p0c.LIZ(StringBuilderCache.release(sb4));
                                        return;
                                    }
                                }
                                Gson gson = C1146710fpy.LIZ;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                                C521670KRe c521670KReLIZ = ((C0KRC) C1146710fpy.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0KRC.class)).LIZ();
                                if (c521670KReLIZ == null || (arrayList = c521670KReLIZ.LIZ()) == null) {
                                    arrayList = new ArrayList<>();
                                }
                                CompletionBlock<C0KM3> completionBlock4 = completionBlock2;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KM3.class));
                                C0KM3 c0km3 = (C0KM3) xBaseModelCreateXModel;
                                if (!(!arrayList.isEmpty())) {
                                    str = "";
                                } else {
                                    str = arrayList.get(0);
                                }
                                c0km3.setUrl(str);
                                c0km3.setHttpCode(Integer.valueOf(iIntValue));
                                c0km3.setClientCode(Integer.valueOf(i));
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
                                c0km3.setResponse(linkedHashMap);
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            }

                            @Override // X.C08DJ
                            public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap, String str, Throwable th, Integer num, int i) {
                                C0KRB.LIZ(jSONObject, linkedHashMap, str, th);
                                return null;
                            }
                        };
                        String url = interfaceC520700KNl.getUrl();
                        LinkedHashMap<String, File> linkedHashMap = linkedHashMapLinkedMapOf;
                        C521540KQr c521540KQr = this;
                        boolean z4 = !interfaceC520700KNl.getAddCommonParams();
                        c521540KQr.getClass();
                        if (z4) {
                            XBaseRuntime xBaseRuntime = (XBaseRuntime) c521540KQr.provideContext(XBaseRuntime.class);
                            if ((xBaseRuntime == null || (c1525120pgJ = xBaseRuntime.LJIIIZ) == null) && ((instance2 = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance2.LJIIIZ) == null)) {
                                c1525120pgJ = new C1525120pgJ();
                            }
                        } else {
                            XBaseRuntime xBaseRuntime2 = (XBaseRuntime) c521540KQr.provideContext(XBaseRuntime.class);
                            if ((xBaseRuntime2 == null || (c1525120pgJ = xBaseRuntime2.LJIIIIZZ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance.LJIIIIZZ) == null)) {
                                c1525120pgJ = new C1525120pgJ();
                            }
                        }
                        C0KYX.LJIILJJIL(c0kyx, url, linkedHashMapLJII, linkedHashMap, mapLIZLLL, c08dj, c1525120pgJ);
                    }
                });
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("File is not exist.The key is ");
            sb4.append("filePath");
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb4), null, 4, null);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, "filePath or formDataBody can not be null.", null, 4, null);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) throws Throwable {
        List listListOf;
        IHostPermissionDepend iHostPermissionDepend;
        XBaseRuntime instance;
        IHostPermissionDepend iHostPermissionDepend2;
        final InterfaceC520700KNl params = (InterfaceC520700KNl) xBaseParamModel;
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
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO"});
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE");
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
        if (iHostPermissionDepend != null) {
            String[] strArr = (String[]) listListOf.toArray(new String[0]);
            if (iHostPermissionDepend.isPermissionAllGranted(activityLIZ, (String[]) Arrays.copyOf(strArr, strArr.length))) {
                LIZJ(context, params, callback);
                return;
            }
        }
        XBaseRuntime xBaseRuntime2 = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime2 != null && (iHostPermissionDepend2 = xBaseRuntime2.LJIIJ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostPermissionDepend2 = instance.LJIIJ) != null)) {
            String[] strArr2 = (String[]) listListOf.toArray(new String[0]);
            iHostPermissionDepend2.requestPermission(activityLIZ, (String[]) Arrays.copyOf(strArr2, strArr2.length), new OnPermissionCallback() { // from class: X.0KOF
                @Override // com.bytedance.ies.xbridge.base.runtime.depend.OnPermissionCallback
                public final void onResult(boolean z, Map<String, ? extends PermissionState> result) throws Throwable {
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (z) {
                        this.LIZ.LIZJ(context, params, callback);
                    } else {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "request permission denied", null, 4, null);
                    }
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "uploadFileDepend is null", null, 4, null);
    }
}
