package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostMediaDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.0KSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522030KSo extends AbstractC522050KSq {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        Integer numValueOf;
        Integer numValueOf2;
        XBaseRuntime instance;
        IHostMediaDepend iHostMediaDepend;
        Number durationLimit;
        Number compressMaxSize;
        final InterfaceC522040KSp params = (InterfaceC522040KSp) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Context context = (Context) provideContext(Context.class);
        if (context == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        int iIntValue = params.getMaxCount().intValue();
        if (iIntValue == 0) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "maxCount can not be 0", null, 4, null);
            return;
        }
        List<String> mediaType = params.getMediaType();
        String sourceType = params.getSourceType();
        Boolean boolValueOf = Boolean.valueOf(params.getSaveToPhotoAlbum());
        String cameraType = params.getCameraType();
        if (cameraType == null) {
            cameraType = "back";
        }
        InterfaceC522060KSr imageParams = params.getImageParams();
        if (imageParams != null) {
            imageParams.getCropWidth();
        }
        InterfaceC522060KSr imageParams2 = params.getImageParams();
        if (imageParams2 != null) {
            imageParams2.getCropWidth();
        }
        InterfaceC522060KSr imageParams3 = params.getImageParams();
        if (imageParams3 != null && (compressMaxSize = imageParams3.getCompressMaxSize()) != null) {
            numValueOf = Integer.valueOf(compressMaxSize.intValue());
        } else {
            numValueOf = null;
        }
        C522080KSt c522080KSt = new C522080KSt(numValueOf);
        InterfaceC522070KSs videoParams = params.getVideoParams();
        if (videoParams != null && (durationLimit = videoParams.getDurationLimit()) != null) {
            numValueOf2 = Integer.valueOf(durationLimit.intValue());
        } else {
            numValueOf2 = null;
        }
        C0KWH c0kwh = new C0KWH(mediaType, sourceType, iIntValue, null, boolValueOf, cameraType, false, 0, 0, c522080KSt, new C522140KSz(numValueOf2), 456);
        c0kwh.LJIIJJI = params.getNeedBase64Data();
        IChooseMediaResultCallback iChooseMediaResultCallback = new IChooseMediaResultCallback() { // from class: X.0KSP
            @Override // com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback
            public final void onFailure(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                CompletionBlock.DefaultImpls.onFailure$default(callback, i, msg, null, 4, null);
            }

            /* JADX WARN: Removed duplicated region for block: B:39:0x00b3  */
            @Override // com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(X.C502210Jg0 r14, java.lang.String r15) throws java.lang.Throwable {
                /*
                    r13 = this;
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "msg"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    X.0KSo r8 = r13.LIZ
                    X.0KSp r11 = r2
                    java.util.List<X.0KSM> r10 = r14.LIZ
                    if (r10 != 0) goto L16
                    java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
                L16:
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.0KSK> r6 = r3
                    r8.getClass()
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.Object r9 = r8.provideContext(r0)
                    android.content.Context r9 = (android.content.Context) r9
                    if (r9 != 0) goto L2f
                    r7 = 0
                    java.lang.String r8 = "Context not provided in host"
                    r9 = 0
                    r10 = 4
                    r11 = r9
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r6, r7, r8, r9, r10, r11)
                L2e:
                    return
                L2f:
                    com.bytedance.ies.xbridge.utils.XBridgeMethodHelper r0 = com.bytedance.ies.xbridge.utils.XBridgeMethodHelper.INSTANCE
                    r0.getClass()
                    android.app.Activity r3 = com.bytedance.ies.xbridge.utils.XBridgeMethodHelper.LIZ(r9)
                    if (r3 != 0) goto L44
                    r7 = 0
                    java.lang.String r8 = "context can not convert to activity"
                    r9 = 0
                    r10 = 4
                    r11 = r9
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r6, r7, r8, r9, r10, r11)
                    return
                L44:
                    X.0KmX r0 = X.C531740KmX.LIZ
                    r0.getClass()
                    boolean r0 = X.C531740KmX.LIZIZ(r9)
                    if (r0 == 0) goto L92
                    java.lang.String r1 = "android.permission.READ_MEDIA_IMAGES"
                    java.lang.String r0 = "android.permission.READ_MEDIA_VIDEO"
                    java.lang.String[] r0 = new java.lang.String[]{r1, r0}
                    java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
                L5b:
                    java.lang.Class<com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime> r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.class
                    java.lang.Object r0 = r8.provideContext(r0)
                    com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = (com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime) r0
                    r2 = 0
                    if (r0 == 0) goto L6a
                    com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r5 = r0.LJIIJ
                    if (r5 != 0) goto L74
                L6a:
                    com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime$Companion r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.Companion
                    com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = r0.getINSTANCE()
                    if (r0 == 0) goto L90
                    com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r5 = r0.LJIIJ
                L74:
                    r4 = 0
                    if (r5 == 0) goto L99
                    java.lang.String[] r0 = new java.lang.String[r4]
                    java.lang.Object[] r2 = r1.toArray(r0)
                    java.lang.String[] r2 = (java.lang.String[]) r2
                    int r0 = r2.length
                    java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
                    java.lang.String[] r0 = (java.lang.String[]) r0
                    boolean r0 = r5.isPermissionAllGranted(r3, r0)
                    if (r0 == 0) goto L99
                    r8.LIZJ(r9, r10, r11, r6)
                    return
                L90:
                    r5 = r2
                    goto L74
                L92:
                    java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
                    java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
                    goto L5b
                L99:
                    java.lang.Class<com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime> r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.class
                    java.lang.Object r0 = r8.provideContext(r0)
                    com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = (com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime) r0
                    if (r0 == 0) goto La7
                    com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r2 = r0.LJIIJ
                    if (r2 != 0) goto Lb1
                La7:
                    com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime$Companion r0 = com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime.Companion
                    com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime r0 = r0.getINSTANCE()
                    if (r0 == 0) goto Lcf
                    com.bytedance.ies.xbridge.base.runtime.depend.IHostPermissionDepend r2 = r0.LJIIJ
                Lb1:
                    if (r2 == 0) goto Lcf
                    java.lang.String[] r0 = new java.lang.String[r4]
                    java.lang.Object[] r1 = r1.toArray(r0)
                    java.lang.String[] r1 = (java.lang.String[]) r1
                    int r0 = r1.length
                    java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
                    java.lang.String[] r0 = (java.lang.String[]) r0
                    X.0KSO r7 = new X.0KSO
                    r12 = r6
                    r7.<init>()
                    r2.requestPermission(r3, r0, r7)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    if (r0 != 0) goto L2e
                Lcf:
                    r7 = 0
                    java.lang.String r8 = "uploadFileDepend is null"
                    r9 = 0
                    r10 = 4
                    r11 = r9
                    com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r6, r7, r8, r9, r10, r11)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0KSP.onSuccess(X.0Jg0, java.lang.String):void");
            }
        };
        XBaseRuntime xBaseRuntime = (XBaseRuntime) provideContext(XBaseRuntime.class);
        if ((xBaseRuntime != null && (iHostMediaDepend = xBaseRuntime.LIZJ) != null) || ((instance = XBaseRuntime.Companion.getINSTANCE()) != null && (iHostMediaDepend = instance.LIZJ) != null)) {
            iHostMediaDepend.handleJsInvoke(context, c0kwh, iChooseMediaResultCallback);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostMediaDepend is null", null, 4, null);
    }

    public final void LIZJ(Context context, final List<C0KSM> list, final InterfaceC522040KSp interfaceC522040KSp, final CompletionBlock<C0KSK> completionBlock) throws Throwable {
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
                String str = ((C0KSM) obj).LIZ;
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
                C531740KmX.LIZ.getClass();
                String strLIZ = C531740KmX.LIZ(context, str);
                if (strLIZ != null && strLIZ.length() != 0) {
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
                File file = new File(strLIZ);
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
            provideContext(XBaseRuntime.class);
            XBaseRuntime.Companion.getINSTANCE();
            ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
            Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
            normalExecutor.execute(new Runnable() { // from class: X.0KSN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    XBaseRuntime instance;
                    IHostNetworkDepend c1525120pgJ;
                    C0KYX c0kyx = C0KYX.LIZ;
                    Map<String, Object> header = interfaceC522040KSp.getHeader();
                    c0kyx.getClass();
                    LinkedHashMap linkedHashMapLJII = C0KYX.LJII(header);
                    Map mapLIZLLL = C0KYX.LIZLLL(interfaceC522040KSp.getParams());
                    final CompletionBlock<C0KSK> completionBlock2 = completionBlock;
                    final List<C0KSM> list2 = list;
                    C08DJ c08dj = new C08DJ() { // from class: X.0KSJ
                        @Override // X.C08DJ
                        public final void LIZJ(int i3, Integer num, Throwable throwable) {
                            int i4;
                            Integer num2;
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            if (throwable instanceof NetworkNotAvailabeException) {
                                i4 = -1001;
                            } else {
                                i4 = 0;
                            }
                            CompletionBlock<C0KSK> completionBlock3 = completionBlock2;
                            String message = throwable.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KSK.class);
                            C0KSK c0ksk = (C0KSK) xBaseModelCreateXModel;
                            int iIntValue = -408;
                            if (num != null) {
                                num2 = num;
                            } else {
                                num2 = -408;
                            }
                            c0ksk.setHttpCode(num2);
                            c0ksk.setClientCode(Integer.valueOf(i3));
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            if (num != null) {
                                iIntValue = num.intValue();
                            }
                            linkedHashMap2.put("errCode", Integer.valueOf(iIntValue));
                            String message2 = throwable.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            linkedHashMap2.put("message", message2);
                            linkedHashMap2.put("prompts", "");
                            c0ksk.setResponse(linkedHashMap2);
                            completionBlock3.onFailure(i4, message, (XBaseResultModel) xBaseModelCreateXModel);
                        }

                        @Override // X.C08DJ
                        public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i3) {
                            int iIntValue;
                            List<String> listLIZ;
                            Intrinsics.checkNotNullParameter(body, "body");
                            Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                            if (num == null) {
                                iIntValue = -1;
                            } else {
                                try {
                                    iIntValue = num.intValue();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ie.xb.med.idl2.XChooseAndUploadMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                    CompletionBlock<C0KSK> completionBlock3 = completionBlock2;
                                    String message = th.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, message, null, 4, null);
                                    return;
                                }
                            }
                            Gson gson = C1146710fpy.LIZ;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                            C521670KRe c521670KReLIZ = ((C0KRC) C1146710fpy.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C0KRC.class)).LIZ();
                            if (c521670KReLIZ != null) {
                                listLIZ = c521670KReLIZ.LIZ();
                            } else {
                                listLIZ = null;
                            }
                            CompletionBlock<C0KSK> completionBlock4 = completionBlock2;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KSK.class);
                            List<C0KSM> list3 = list2;
                            C0KSK c0ksk = (C0KSK) xBaseModelCreateXModel;
                            c0ksk.setClientCode(1);
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                            for (C0KSM c0ksm : list3) {
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0KSL.class);
                                C0KSL c0ksl = (C0KSL) xBaseModelCreateXModel2;
                                c0ksl.setPath(c0ksm.LIZ);
                                c0ksl.setSize(Long.valueOf(c0ksm.LIZIZ));
                                c0ksl.setMimeType("image/png");
                                c0ksl.setMediaType(c0ksm.LIZJ);
                                c0ksl.setBase64Data(c0ksm.LJ);
                                arrayList.add((C0KSL) xBaseModelCreateXModel2);
                            }
                            if (listLIZ != null) {
                                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(arrayList.size(), listLIZ.size());
                                for (int i4 = 0; i4 < iCoerceAtMost; i4++) {
                                    ((C0KSL) arrayList.get(i4)).setUrl(listLIZ.get(i4));
                                }
                            }
                            c0ksk.setHttpCode(Integer.valueOf(iIntValue));
                            c0ksk.setClientCode(Integer.valueOf(i3));
                            c0ksk.setTempFiles(arrayList);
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
                            c0ksk.setResponse(linkedHashMap2);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }

                        @Override // X.C08DJ
                        public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap2, String str2, Throwable th, Integer num, int i3) {
                            C0KRB.LIZ(jSONObject, linkedHashMap2, str2, th);
                            return null;
                        }
                    };
                    String url = interfaceC522040KSp.getUrl();
                    LinkedHashMap<String, File> linkedHashMap2 = linkedHashMap;
                    C522030KSo c522030KSo = this;
                    c522030KSo.getClass();
                    XBaseRuntime xBaseRuntime = (XBaseRuntime) c522030KSo.provideContext(XBaseRuntime.class);
                    if ((xBaseRuntime == null || (c1525120pgJ = xBaseRuntime.LJIIIIZZ) == null) && ((instance = XBaseRuntime.Companion.getINSTANCE()) == null || (c1525120pgJ = instance.LJIIIIZZ) == null)) {
                        c1525120pgJ = new C1525120pgJ();
                    }
                    C0KYX.LJIILJJIL(c0kyx, url, linkedHashMapLJII, linkedHashMap2, mapLIZLLL, c08dj, c1525120pgJ);
                }
            });
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, "filePath or formDataBody can not be null.", null, 4, null);
    }
}
