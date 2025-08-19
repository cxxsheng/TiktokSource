package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.JsonUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDependV2;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.18HC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18HC extends AbstractC21299518Gw implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        XBaseRuntime.INSTANCE.getClass();
        IHostMediaDependV2 iHostMediaDependV2 = XBaseRuntime.LIZJ;
        if (iHostMediaDependV2 != null) {
            iHostMediaDependV2.closeImageXUpload();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(final com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r23, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r24, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r25) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18HC.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.ArrayList] */
    public final void LIZ(final IBDXBridgeContext iBDXBridgeContext, Context context, final ArrayList<String> arrayList, C18H6 c18h6, final CompletionBlock<InterfaceC21299218Gt> completionBlock) {
        final String strRelease;
        C18H7 uploadConfig = c18h6.getUploadConfig();
        if (uploadConfig == null || (strRelease = uploadConfig.getTraceId()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bridge_");
            sb.append(UUID.randomUUID());
            strRelease = StringBuilderCache.release(sb);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        C18M8 c18m8 = new C18M8() { // from class: X.18Gs
            @Override // X.C18M8
            public final void onComplete() {
                CompletionBlock<InterfaceC21299218Gt> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299218Gt.class));
                String str = strRelease;
                Ref.ObjectRef<ArrayList<InterfaceC21298918Gq>> objectRef2 = objectRef;
                InterfaceC21299218Gt interfaceC21299218Gt = (InterfaceC21299218Gt) xBaseModelCreateXModel;
                interfaceC21299218Gt.setTraceId(str);
                interfaceC21299218Gt.setImageInfos(objectRef2.element);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }

            @Override // X.C18M8
            public final void LIZLLL(C21299418Gv c21299418Gv) {
                String str;
                ArrayList arrayList2 = objectRef.element;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21298918Gq.class));
                InterfaceC21298918Gq interfaceC21298918Gq = (InterfaceC21298918Gq) xBaseModelCreateXModel;
                interfaceC21298918Gq.setUri(c21299418Gv.LIZ);
                JsonUtils jsonUtils = JsonUtils.INSTANCE;
                Map<String, ? extends Object> mapJsonToMap = jsonUtils.jsonToMap(new JSONObject(c21299418Gv.LIZJ));
                Intrinsics.checkNotNull(mapJsonToMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                interfaceC21298918Gq.setMetaInfo(mapJsonToMap);
                C531010KlM c531010KlM = c21299418Gv.LIZLLL;
                if (c531010KlM != null && (str = c531010KlM.LIZ) != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("aesKey", str);
                    interfaceC21298918Gq.setEncryptionInfo(linkedHashMap);
                }
                arrayList2.add(xBaseModelCreateXModel);
                IBDXBridgeContext iBDXBridgeContext2 = iBDXBridgeContext;
                Map<String, Object> mapJsonToMap2 = jsonUtils.jsonToMap(new JSONObject(c21299418Gv.LIZJ));
                Intrinsics.checkNotNull(mapJsonToMap2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                iBDXBridgeContext2.sendEvent("uploadImagesToImageXSingleImageComplete", MapsKt__MapsKt.mapOf(TuplesKt.to("traceID", strRelease), TuplesKt.to("traceId", strRelease), TuplesKt.to("fileIndex", c21299418Gv.LIZIZ), TuplesKt.to("uri", c21299418Gv.LIZ), TuplesKt.to("metaInfo", mapJsonToMap2)));
            }

            @Override // X.C18M8
            public final void LIZ(Long l, String str) {
                CompletionBlock<InterfaceC21299218Gt> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299218Gt.class));
                InterfaceC21299218Gt interfaceC21299218Gt = (InterfaceC21299218Gt) xBaseModelCreateXModel;
                interfaceC21299218Gt.setTraceId(strRelease);
                InterfaceC21299318Gu interfaceC21299318Gu = (InterfaceC21299318Gu) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21299318Gu.class));
                interfaceC21299318Gu.setErrorCode(l);
                interfaceC21299318Gu.setErrorMessage(str);
                interfaceC21299218Gt.setErrorInfo(interfaceC21299318Gu);
                completionBlock2.onFailure(-7, "upload cancelled", (XBaseResultModel) xBaseModelCreateXModel);
            }

            @Override // X.C18M8
            public final void LIZIZ(long j, Integer num) {
                iBDXBridgeContext.sendEvent("uploadImagesToImageXProgress", MapsKt__MapsKt.mapOf(TuplesKt.to("traceID", strRelease), TuplesKt.to("traceId", strRelease), TuplesKt.to("fileIndex", num), TuplesKt.to("progress", Float.valueOf(j / 100))));
            }

            @Override // X.C18M8
            public final void LJ(Long l, String str) {
                CompletionBlock<InterfaceC21299218Gt> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299218Gt.class));
                InterfaceC21299218Gt interfaceC21299218Gt = (InterfaceC21299218Gt) xBaseModelCreateXModel;
                interfaceC21299218Gt.setTraceId(strRelease);
                InterfaceC21299318Gu interfaceC21299318Gu = (InterfaceC21299318Gu) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21299318Gu.class));
                interfaceC21299318Gu.setErrorCode(l);
                interfaceC21299318Gu.setErrorMessage(str);
                interfaceC21299218Gt.setErrorInfo(interfaceC21299318Gu);
                completionBlock2.onFailure(0, "upload failed", (XBaseResultModel) xBaseModelCreateXModel);
            }

            @Override // X.C18M8
            public final void LIZJ(Exception e, Long l, String str) {
                Intrinsics.checkNotNullParameter(e, "e");
                CompletionBlock<InterfaceC21299218Gt> completionBlock2 = completionBlock;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("some exception happened: ");
                sb2.append(e.getMessage());
                sb2.append("; metaInfo : ");
                sb2.append(str);
                String strRelease2 = StringBuilderCache.release(sb2);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299218Gt.class));
                InterfaceC21299218Gt interfaceC21299218Gt = (InterfaceC21299218Gt) xBaseModelCreateXModel;
                interfaceC21299218Gt.setTraceId(strRelease);
                InterfaceC21299318Gu interfaceC21299318Gu = (InterfaceC21299318Gu) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21299318Gu.class));
                interfaceC21299318Gu.setErrorCode(l);
                interfaceC21299318Gu.setErrorMessage(str);
                interfaceC21299218Gt.setErrorInfo(interfaceC21299318Gu);
                completionBlock2.onFailure(0, strRelease2, (XBaseResultModel) xBaseModelCreateXModel);
            }
        };
        C18HH c18hh = new C18HH(strRelease, arrayList, this) { // from class: X.18HF
            public final String LIZ;
            public final ArrayList<String> LIZIZ;
            public final Boolean LIZJ;

            @Override // X.C18HH
            public final String LIZ() {
                return this.LIZ;
            }

            @Override // X.C18HH
            public final ArrayList<String> LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.C18HH
            public final Boolean isBoeEnable() {
                return this.LIZJ;
            }

            {
                Boolean boolValueOf;
                this.LIZ = strRelease;
                this.LIZIZ = arrayList;
                this.getClass();
                IHostContextDepend hostContextDepend = XBaseRuntime.INSTANCE.getHostContextDepend();
                if (hostContextDepend != null) {
                    boolValueOf = Boolean.valueOf(hostContextDepend.isBoeEnable());
                } else {
                    boolValueOf = null;
                }
                this.LIZJ = boolValueOf;
            }
        };
        XBaseRuntime.INSTANCE.getClass();
        IHostMediaDependV2 iHostMediaDependV2 = XBaseRuntime.LIZJ;
        if (iHostMediaDependV2 != null) {
            iHostMediaDependV2.startImageXUpload(context, c18h6, c18hh, c18m8);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "hostMediaDepend is null", null, 4, null);
    }
}
