package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostThreadPoolExecutorDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaResults;
import com.bytedance.sdk.xbridge.cn.runtime.utils.XDefaultHostNetworkDependImpl;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.0KT4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KT4 extends AbstractC522100KSv {
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd A[PHI: r1
      0x00dd: PHI (r1v29 X.0KT5) = (r1v27 X.0KT5), (r1v31 X.0KT5) binds: [B:38:0x00db, B:36:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010a A[PHI: r1
      0x010a: PHI (r1v21 com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDepend) = 
      (r1v19 com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDepend)
      (r1v23 com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDepend)
     binds: [B:49:0x0108, B:47:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(final com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r23, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r24, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r25) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0KT4.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    public final void LIZ(final IBDXBridgeContext iBDXBridgeContext, Context context, final List<XChooseMediaResults.FileInfo> list, final C0KT3 c0kt3, final CompletionBlock<C0KS2> completionBlock) {
        IHostThreadPoolExecutorDepend iHostThreadPoolExecutorDependLIZIZ;
        boolean z;
        boolean z2;
        if (!list.isEmpty()) {
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = ((XChooseMediaResults.FileInfo) obj).LIZ;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("The file path should not be empty.The key is ");
                    sb.append("filePath");
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, StringBuilderCache.release(sb), null, 4, null);
                    return;
                }
                C0KWB.LIZ.getClass();
                String strLIZIZ = C0KWB.LIZIZ(context, str);
                if (strLIZIZ != null && strLIZIZ.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("File is not exist.The key is ");
                    sb2.append("filePath");
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb2), null, 4, null);
                    return;
                }
                File file = new File(strLIZIZ);
                if (!file.exists()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("File is not exist.The key is ");
                    sb3.append("filePath");
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb3), null, 4, null);
                    return;
                }
                if (!file.isFile()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("File is not file.The key is ");
                    sb4.append("filePath");
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb4), null, 4, null);
                    return;
                }
                linkedHashMap.put("file", file);
                i = i2;
            }
            if (iBDXBridgeContext.getService(XBaseRuntime.class) != null) {
                iHostThreadPoolExecutorDependLIZIZ = XBaseRuntime.LIZIZ();
            } else {
                XBaseRuntime.INSTANCE.getClass();
                iHostThreadPoolExecutorDependLIZIZ = XBaseRuntime.LIZIZ();
            }
            ExecutorService normalThreadExecutor = iHostThreadPoolExecutorDependLIZIZ.getNormalThreadExecutor();
            if (normalThreadExecutor == null) {
                normalThreadExecutor = TTExecutors.getNormalExecutor();
                Intrinsics.checkNotNullExpressionValue(normalThreadExecutor, "getNormalExecutor()");
            }
            normalThreadExecutor.execute(new Runnable() { // from class: X.0KT2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IHostNetworkDepend xDefaultHostNetworkDependImpl;
                    C0KYS c0kys = C0KYS.LIZ;
                    Map<String, Object> header = c0kt3.getHeader();
                    c0kys.getClass();
                    LinkedHashMap linkedHashMapLJFF = C0KYS.LJFF(header);
                    Map mapLIZJ = C0KYS.LIZJ(c0kt3.getParams());
                    C0KYS.LIZIZ(linkedHashMapLJFF, iBDXBridgeContext);
                    final CompletionBlock<C0KS2> completionBlock2 = completionBlock;
                    final List<XChooseMediaResults.FileInfo> list2 = list;
                    InterfaceC395501Yw interfaceC395501Yw = new InterfaceC395501Yw() { // from class: X.0KS1
                        @Override // X.InterfaceC395501Yw
                        public final void LIZJ(Integer num, LinkedHashMap<String, String> linkedHashMap2, Throwable throwable, int i3) {
                            int i4;
                            Integer num2;
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            if (throwable instanceof NetworkNotAvailabeException) {
                                i4 = -1001;
                            } else {
                                i4 = 0;
                            }
                            CompletionBlock<C0KS2> completionBlock3 = completionBlock2;
                            String message = throwable.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KS2.class);
                            C0KS2 c0ks2 = (C0KS2) xBaseModelCreateXModel;
                            int iIntValue = -408;
                            if (num != null) {
                                num2 = num;
                            } else {
                                num2 = -408;
                            }
                            c0ks2.setHttpCode(num2);
                            c0ks2.setClientCode(Integer.valueOf(i3));
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            linkedHashMap3.put("errCode", Integer.valueOf(iIntValue));
                            String message2 = throwable.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap3.put("message", message2);
                            linkedHashMap3.put("prompts", "");
                            c0ks2.setResponse(linkedHashMap3);
                            completionBlock3.onFailure(i4, message, (XBaseResultModel) xBaseModelCreateXModel);
                        }

                        @Override // X.InterfaceC395501Yw
                        public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i3) {
                            int iIntValue;
                            List<String> listLIZIZ;
                            Intrinsics.checkNotNullParameter(body, "body");
                            Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                            if (num == null) {
                                iIntValue = -1;
                            } else {
                                try {
                                    iIntValue = num.intValue();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.med.idl2.XChooseAndUploadMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                    CompletionBlock<C0KS2> completionBlock3 = completionBlock2;
                                    String message = th.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, message, null, 4, null);
                                    return;
                                }
                            }
                            Gson gson = C1146850fqC.LIZ;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                            C521710KRi c521710KRiLIZ = ((C521720KRj) C1146850fqC.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C521720KRj.class)).LIZ();
                            if (c521710KRiLIZ != null) {
                                listLIZIZ = c521710KRiLIZ.LIZIZ();
                            } else {
                                listLIZIZ = null;
                            }
                            CompletionBlock<C0KS2> completionBlock4 = completionBlock2;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KS2.class);
                            List<XChooseMediaResults.FileInfo> list3 = list2;
                            C0KS2 c0ks2 = (C0KS2) xBaseModelCreateXModel;
                            c0ks2.setClientCode(1);
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                            for (XChooseMediaResults.FileInfo fileInfo : list3) {
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KS3.class);
                                C0KS3 c0ks3 = (C0KS3) xBaseModelCreateXModel2;
                                c0ks3.setPath(fileInfo.LIZ);
                                c0ks3.setSize(Long.valueOf(fileInfo.LIZIZ));
                                c0ks3.setMimeType("image/png");
                                c0ks3.setMediaType(fileInfo.LIZJ);
                                c0ks3.setBase64Data(fileInfo.LIZ());
                                arrayList.add((C0KS3) xBaseModelCreateXModel2);
                            }
                            if (listLIZIZ != null) {
                                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(arrayList.size(), listLIZIZ.size());
                                for (int i4 = 0; i4 < iCoerceAtMost; i4++) {
                                    ((C0KS3) arrayList.get(i4)).setUrl(listLIZIZ.get(i4));
                                }
                            }
                            c0ks2.setHttpCode(Integer.valueOf(iIntValue));
                            c0ks2.setClientCode(Integer.valueOf(i3));
                            c0ks2.setTempFiles(arrayList);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Iterator<String> itKeys = body.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "body.keys()");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkNotNullExpressionValue(key, "key");
                                Object obj2 = body.get(key);
                                Intrinsics.checkNotNullExpressionValue(obj2, "body.get(key)");
                                linkedHashMap2.put(key, obj2);
                            }
                            c0ks2.setResponse(linkedHashMap2);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.InterfaceC395501Yw
                        public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap2, String str2, Throwable th, Integer num, int i3) {
                            C521700KRh.LIZ(jSONObject, linkedHashMap2, str2, th);
                            return null;
                        }
                    };
                    String url = c0kt3.getUrl();
                    LinkedHashMap<String, File> linkedHashMap2 = linkedHashMap;
                    C0KT4 c0kt4 = this;
                    IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                    c0kt4.getClass();
                    if (iBDXBridgeContext2.getService(XBaseRuntime.class) == null || (xDefaultHostNetworkDependImpl = XBaseRuntime.LJIIIZ) == null) {
                        XBaseRuntime.INSTANCE.getClass();
                        xDefaultHostNetworkDependImpl = XBaseRuntime.LJIIIZ;
                        if (xDefaultHostNetworkDependImpl == null) {
                            xDefaultHostNetworkDependImpl = new XDefaultHostNetworkDependImpl();
                        }
                    }
                    C0KYS.LJIILJJIL(c0kys, url, linkedHashMapLJFF, linkedHashMap2, mapLIZJ, interfaceC395501Yw, xDefaultHostNetworkDependImpl, c0kt3.getNeedCommonParams(), 128);
                }
            });
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, "filePath or formDataBody can not be null.", null, 4, null);
    }
}
