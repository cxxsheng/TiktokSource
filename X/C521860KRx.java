package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PermissionState;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0KRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521860KRx extends AbstractC521760KRn {
    public final String[] d = {"jpg", "jpeg", "png", "gif", "bmp", LiveAudienceAvatarConfig.V2};
    public boolean e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        boolean zIsPermissionAllGranted;
        final InterfaceC521790KRq params = (InterfaceC521790KRq) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Context not provided in host", null, 4, null);
            return;
        }
        Activity activity = XBridgeMethodHelper.INSTANCE.getActivity(ownerActivity);
        if (activity == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
            return;
        }
        C0KWB c0kwb = C0KWB.LIZ;
        String filePath = params.getFilePath();
        c0kwb.getClass();
        if (!C0KWB.LJI(ownerActivity, filePath)) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "file does not exist", null, 4, null);
            return;
        }
        IHostPermissionDepend iHostPermissionDependLJ = C0KVJ.LJ(bridgeContext);
        if (iHostPermissionDependLJ != null) {
            String[] strArrLJ = C1518080pUx.LJ();
            zIsPermissionAllGranted = iHostPermissionDependLJ.isPermissionAllGranted(activity, (String[]) Arrays.copyOf(strArrLJ, strArrLJ.length));
        } else {
            zIsPermissionAllGranted = false;
        }
        this.e = zIsPermissionAllGranted;
        if (!zIsPermissionAllGranted && !C0KWB.LJ(ownerActivity, params.getFilePath())) {
            IHostPermissionDepend iHostPermissionDependLJ2 = C0KVJ.LJ(bridgeContext);
            if (iHostPermissionDependLJ2 != null) {
                String str = this.a;
                String[] strArrLJ2 = C1518080pUx.LJ();
                iHostPermissionDependLJ2.requestPermission(activity, bridgeContext, str, (String[]) Arrays.copyOf(strArrLJ2, strArrLJ2.length), new OnPermissionCallback() { // from class: X.0KRz
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                    public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (z) {
                            this.LIZ.LIZIZ(bridgeContext, ownerActivity, params, callback);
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
            return;
        }
        LIZIZ(bridgeContext, ownerActivity, params, callback);
    }

    public final void LIZIZ(final IBDXBridgeContext iBDXBridgeContext, Context context, final InterfaceC521790KRq interfaceC521790KRq, final CompletionBlock<InterfaceC521740KRl> completionBlock) {
        final LinkedHashMap linkedHashMapLinkedMapOf;
        if (interfaceC521790KRq.getFormDataBody() != null) {
            List<InterfaceC521780KRp> formDataBody = interfaceC521790KRq.getFormDataBody();
            Intrinsics.checkNotNull(formDataBody);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(formDataBody, 10));
            for (InterfaceC521780KRp interfaceC521780KRp : formDataBody) {
                File fileLIZ = LIZ(context, interfaceC521780KRp.getValue(), completionBlock, interfaceC521780KRp.getKey());
                if (fileLIZ != null) {
                    arrayList.add(new Pair(interfaceC521780KRp.getKey(), fileLIZ));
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
        } else if (interfaceC521790KRq.getFilePath().length() > 0) {
            File fileLIZ2 = LIZ(context, interfaceC521790KRq.getFilePath(), completionBlock, "filePath");
            if (fileLIZ2 == null || (linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", fileLIZ2))) == null) {
                return;
            }
        } else {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, "filePath or formDataBody can not be null.", null, 4, null);
            return;
        }
        C0KVJ.LIZ().execute(new Runnable() { // from class: X.0KRr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0KYS c0kys = C0KYS.LIZ;
                Map<String, Object> header = interfaceC521790KRq.getHeader();
                c0kys.getClass();
                LinkedHashMap linkedHashMapLJFF = C0KYS.LJFF(header);
                Map mapLIZJ = C0KYS.LIZJ(interfaceC521790KRq.getParams());
                C0KYS.LIZIZ(linkedHashMapLJFF, iBDXBridgeContext);
                final CompletionBlock<InterfaceC521740KRl> completionBlock2 = completionBlock;
                C0KYS.LJIILJJIL(c0kys, interfaceC521790KRq.getUrl(), linkedHashMapLJFF, linkedHashMapLinkedMapOf, mapLIZJ, new InterfaceC395501Yw() { // from class: X.0KRk
                    @Override // X.InterfaceC395501Yw
                    public final void LIZJ(Integer num, LinkedHashMap<String, String> linkedHashMap, Throwable throwable, int i) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        CompletionBlock<InterfaceC521740KRl> completionBlock3 = completionBlock2;
                        String message = throwable.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, message, null, 4, null);
                    }

                    @Override // X.InterfaceC395501Yw
                    public final void LIZ(JSONObject body, LinkedHashMap<String, String> responseHeader, Integer num, int i) {
                        List<String> arrayList2;
                        String str;
                        String strValueOf;
                        String strLIZ;
                        String str2 = "";
                        Intrinsics.checkNotNullParameter(body, "body");
                        Intrinsics.checkNotNullParameter(responseHeader, "responseHeader");
                        try {
                            Gson gson = C1146850fqC.LIZ;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                            C521710KRi c521710KRiLIZ = ((C521720KRj) C1146850fqC.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C521720KRj.class)).LIZ();
                            if (c521710KRiLIZ == null || (arrayList2 = c521710KRiLIZ.LIZIZ()) == null) {
                                arrayList2 = new ArrayList<>();
                            }
                            CompletionBlock<InterfaceC521740KRl> completionBlock3 = completionBlock2;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC521740KRl.class));
                            InterfaceC521740KRl interfaceC521740KRl = (InterfaceC521740KRl) xBaseModelCreateXModel;
                            if (!(!arrayList2.isEmpty())) {
                                str = "";
                            } else {
                                str = arrayList2.get(0);
                            }
                            interfaceC521740KRl.setUrl(str);
                            if (IConditionCallKt.enableXUploadImageUriFix()) {
                                if (c521710KRiLIZ == null) {
                                    strLIZ = null;
                                } else {
                                    strLIZ = c521710KRiLIZ.LIZ();
                                }
                                strValueOf = String.valueOf(strLIZ);
                            } else {
                                strValueOf = String.valueOf(c521710KRiLIZ);
                            }
                            interfaceC521740KRl.setUri(strValueOf);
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
                            interfaceC521740KRl.setResponse(linkedHashMap);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.med.idl2.XUploadImageMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                            CompletionBlock<InterfaceC521740KRl> completionBlock4 = completionBlock2;
                            String message = th.getMessage();
                            if (message != null) {
                                str2 = message;
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock4, 0, str2, null, 4, null);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("parse post response body failed ");
                            sb.append(th.getMessage());
                            XBridge.LIZ(StringBuilderCache.release(sb));
                        }
                    }

                    @Override // X.InterfaceC395501Yw
                    public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap, String str, Throwable th, Integer num, int i) {
                        C521700KRh.LIZ(jSONObject, linkedHashMap, str, th);
                        return null;
                    }
                }, C0KVJ.LIZJ(), false, 192);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
    
        if (r0 == false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.File LIZ(android.content.Context r15, java.lang.String r16, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.InterfaceC521740KRl> r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C521860KRx.LIZ(android.content.Context, java.lang.String, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock, java.lang.String):java.io.File");
    }
}
