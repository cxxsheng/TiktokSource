package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PermissionState;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0KRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C521850KRw extends AbstractC518880KGl {
    public final String[] d = {"xml", "db"};
    public boolean e;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        boolean zIsPermissionAllGranted;
        final InterfaceC518850KGi params = (InterfaceC518850KGi) xBaseParamModel;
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
            String[] strArrLIZJ = C1518080pUx.LIZJ();
            zIsPermissionAllGranted = iHostPermissionDependLJ.isPermissionAllGranted(activity, (String[]) Arrays.copyOf(strArrLIZJ, strArrLIZJ.length));
        } else {
            zIsPermissionAllGranted = false;
        }
        this.e = zIsPermissionAllGranted;
        if (!zIsPermissionAllGranted && !C0KWB.LJ(ownerActivity, params.getFilePath())) {
            IHostPermissionDepend iHostPermissionDependLJ2 = C0KVJ.LJ(bridgeContext);
            if (iHostPermissionDependLJ2 != null) {
                String str = this.a;
                String[] strArrLIZJ2 = C1518080pUx.LIZJ();
                iHostPermissionDependLJ2.requestPermission(activity, bridgeContext, str, (String[]) Arrays.copyOf(strArrLIZJ2, strArrLIZJ2.length), new OnPermissionCallback() { // from class: X.0KRu
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                    public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (z) {
                            this.LIZ.LIZ(bridgeContext, ownerActivity, params, callback);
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
            return;
        }
        LIZ(bridgeContext, ownerActivity, params, callback);
    }

    public final void LIZ(final IBDXBridgeContext iBDXBridgeContext, Context context, final InterfaceC518850KGi interfaceC518850KGi, final CompletionBlock<InterfaceC518860KGj> completionBlock) {
        boolean z;
        boolean z2;
        boolean z3;
        BulletSettings bulletSettingsProvideBulletSettings;
        if (interfaceC518850KGi.getFilePath().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String filePath = interfaceC518850KGi.getFilePath();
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
            C0KWB.LIZ.getClass();
            String strLIZIZ = C0KWB.LIZIZ(context, filePath);
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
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
            File file = new File(strLIZIZ);
            if (file.exists() && file.length() != 0) {
                if (!file.isFile()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("File is not file.The key is ");
                    sb3.append("filePath");
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -9, StringBuilderCache.release(sb3), null, 4, null);
                    return;
                }
                ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
                if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null && bulletSettingsProvideBulletSettings.getEnableUploadFileTypeLimit()) {
                    String[] strArr = this.d;
                    String extension = FilesKt__UtilsKt.getExtension(file);
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                    String lowerCase = extension.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (ArraysKt___ArraysKt.contains(strArr, lowerCase)) {
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, -3, "file type cannot be .db or .xml", null, 4, null);
                        return;
                    }
                }
                final LinkedHashMap linkedHashMapLinkedMapOf = MapsKt__MapsKt.linkedMapOf(TuplesKt.to("file", file));
                if (linkedHashMapLinkedMapOf == null) {
                    return;
                }
                C0KVJ.LIZ().execute(new Runnable() { // from class: X.0KRs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IHostNetworkDepend iHostNetworkDependLIZJ;
                        C0KYS c0kys = C0KYS.LIZ;
                        Map<String, Object> header = interfaceC518850KGi.getHeader();
                        c0kys.getClass();
                        LinkedHashMap linkedHashMapLJFF = C0KYS.LJFF(header);
                        C0KYS.LIZIZ(linkedHashMapLJFF, iBDXBridgeContext);
                        Map mapLIZJ = C0KYS.LIZJ(interfaceC518850KGi.getParams());
                        final CompletionBlock<InterfaceC518860KGj> completionBlock2 = completionBlock;
                        InterfaceC395501Yw interfaceC395501Yw = new InterfaceC395501Yw() { // from class: X.0KRg
                            @Override // X.InterfaceC395501Yw
                            public final void LIZJ(Integer num, LinkedHashMap<String, String> linkedHashMap, Throwable throwable, int i) {
                                int i2;
                                Integer num2;
                                Intrinsics.checkNotNullParameter(throwable, "throwable");
                                if (throwable instanceof NetworkNotAvailabeException) {
                                    i2 = -1001;
                                } else {
                                    i2 = 0;
                                }
                                CompletionBlock<InterfaceC518860KGj> completionBlock3 = completionBlock2;
                                String message = throwable.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC518860KGj.class));
                                InterfaceC518860KGj interfaceC518860KGj = (InterfaceC518860KGj) xBaseModelCreateXModel;
                                int iIntValue = -408;
                                if (num != null) {
                                    num2 = num;
                                } else {
                                    num2 = -408;
                                }
                                interfaceC518860KGj.setHttpCode(num2);
                                interfaceC518860KGj.setClientCode(Integer.valueOf(i));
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
                                interfaceC518860KGj.setResponse(linkedHashMap2);
                                completionBlock3.onFailure(i2, message, (XBaseResultModel) xBaseModelCreateXModel);
                            }

                            @Override // X.InterfaceC395501Yw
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
                                        CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.med.idl2.XUploadFileMethod$handleUploadFile$1$responseCallback$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                        CompletionBlock<InterfaceC518860KGj> completionBlock3 = completionBlock2;
                                        String message = th.getMessage();
                                        if (message != null) {
                                            str2 = message;
                                        }
                                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, str2, null, 4, null);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("parse post response body failed ");
                                        sb4.append(th.getMessage());
                                        XBridge.LIZ(StringBuilderCache.release(sb4));
                                        return;
                                    }
                                }
                                Gson gson = C1146850fqC.LIZ;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(body);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                                C521710KRi c521710KRiLIZ = ((C521720KRj) C1146850fqC.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C521720KRj.class)).LIZ();
                                if (c521710KRiLIZ == null || (arrayList = c521710KRiLIZ.LIZIZ()) == null) {
                                    arrayList = new ArrayList<>();
                                }
                                CompletionBlock<InterfaceC518860KGj> completionBlock4 = completionBlock2;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC518860KGj.class));
                                InterfaceC518860KGj interfaceC518860KGj = (InterfaceC518860KGj) xBaseModelCreateXModel;
                                if (!(!arrayList.isEmpty())) {
                                    str = "";
                                } else {
                                    str = arrayList.get(0);
                                }
                                interfaceC518860KGj.setUrl(str);
                                interfaceC518860KGj.setHttpCode(Integer.valueOf(iIntValue));
                                interfaceC518860KGj.setClientCode(Integer.valueOf(i));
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
                                interfaceC518860KGj.setResponse(linkedHashMap);
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock4, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            }

                            @Override // X.InterfaceC395501Yw
                            public final Unit LIZIZ(JSONObject jSONObject, LinkedHashMap<String, String> linkedHashMap, String str, Throwable th, Integer num, int i) {
                                C521700KRh.LIZ(jSONObject, linkedHashMap, str, th);
                                return null;
                            }
                        };
                        String url = interfaceC518850KGi.getUrl();
                        LinkedHashMap<String, File> linkedHashMap = linkedHashMapLinkedMapOf;
                        C521850KRw c521850KRw = this;
                        boolean z4 = !interfaceC518850KGi.getAddCommonParams();
                        c521850KRw.getClass();
                        if (z4) {
                            iHostNetworkDependLIZJ = C0KVJ.LJFF();
                        } else {
                            iHostNetworkDependLIZJ = C0KVJ.LIZJ();
                        }
                        C0KYS.LJIILJJIL(c0kys, url, linkedHashMapLJFF, linkedHashMap, mapLIZJ, interfaceC395501Yw, iHostNetworkDependLIZJ, interfaceC518850KGi.getAddCommonParams(), 128);
                    }
                });
                return;
            }
            if (file.exists() && file.length() == 0 && !this.e) {
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "permission denied", null, 4, null);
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
}
