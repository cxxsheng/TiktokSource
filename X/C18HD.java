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
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.18HD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18HD extends C18H1 implements StatefulMethod {
    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        XBaseRuntime.INSTANCE.getClass();
        IHostMediaDependV2 iHostMediaDependV2 = XBaseRuntime.LIZJ;
        if (iHostMediaDependV2 != null) {
            iHostMediaDependV2.closeVideoUpload();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(final com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r23, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r24, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r25) {
        /*
            r22 = this;
            r9 = r24
            X.18H3 r9 = (X.C18H3) r9
            java.lang.String r0 = "bridgeContext"
            r6 = r23
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "callback"
            r4 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.app.Activity r7 = r6.getOwnerActivity()
            if (r7 != 0) goto L27
            r5 = 0
            java.lang.String r6 = "Context not provided in host"
            r7 = 0
            r8 = 4
            r9 = r7
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
        L26:
            return
        L27:
            com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper r0 = com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper.INSTANCE
            android.app.Activity r3 = r0.getActivity(r7)
            if (r3 != 0) goto L39
            r5 = 0
            java.lang.String r6 = "context can not convert to activity"
            r7 = 0
            r8 = 4
            r9 = r7
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
            return
        L39:
            X.0KWB r1 = X.C0KWB.LIZ
            java.lang.String r0 = r9.getFilePath()
            r1.getClass()
            boolean r0 = X.C0KWB.LJI(r7, r0)
            if (r0 != 0) goto L52
            r5 = 0
            java.lang.String r6 = "file does not exist"
            r7 = 0
            r8 = 4
            r9 = r7
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
            return
        L52:
            com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend r2 = X.C0KVJ.LJ(r6)
            r5 = r22
            if (r2 == 0) goto L6b
            java.lang.String[] r1 = X.C1518080pUx.LJFF()
            int r0 = r1.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            boolean r0 = r2.isPermissionAllGranted(r3, r0)
            if (r0 != 0) goto Lae
        L6b:
            java.lang.String r0 = r9.getFilePath()
            boolean r0 = X.C0KWB.LJ(r7, r0)
            if (r0 != 0) goto Lae
            com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend r16 = X.C0KVJ.LJ(r6)
            if (r16 == 0) goto La3
            java.lang.String r2 = r5.a
            java.lang.String[] r1 = X.C1518080pUx.LJFF()
            int r0 = r1.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            X.18HE r10 = new X.18HE
            r11 = r7
            r12 = r9
            r13 = r4
            r14 = r5
            r15 = r6
            r10.<init>()
            r18 = r6
            r19 = r2
            r20 = r0
            r21 = r10
            r17 = r3
            r16.requestPermission(r17, r18, r19, r20, r21)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L26
        La3:
            r5 = 0
            java.lang.String r6 = "uploadFileDepend is null"
            r7 = 0
            r8 = 4
            r4 = r4
            r9 = r7
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
            return
        Lae:
            java.lang.String r0 = r9.getFilePath()
            java.lang.String r8 = X.C0KWB.LIZIZ(r7, r0)
            if (r8 != 0) goto Lc2
            r5 = 0
            java.lang.String r6 = "get file absolute path failed, please check it"
            r7 = 0
            r8 = 4
            r9 = r7
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r4, r5, r6, r7, r8, r9)
            return
        Lc2:
            r10 = r4
            r5.LIZ(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18HD.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    public final void LIZ(final IBDXBridgeContext iBDXBridgeContext, Context context, final String str, C18H3 c18h3, final CompletionBlock<InterfaceC21299818Gz> completionBlock) {
        final String strRelease;
        C18H8 uploadConfig = c18h3.getUploadConfig();
        if (uploadConfig == null || (strRelease = uploadConfig.getTraceId()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bridge_");
            sb.append(UUID.randomUUID());
            strRelease = StringBuilderCache.release(sb);
        }
        C18M9 c18m9 = new C18M9() { // from class: X.18Gx
            @Override // X.C18M9
            public final void LIZ(long j) {
                iBDXBridgeContext.sendEvent("uploadVideoToVODProgress", MapsKt__MapsKt.mapOf(TuplesKt.to("traceID", strRelease), TuplesKt.to("traceId", strRelease), TuplesKt.to("progress", Float.valueOf(j / 100))));
            }

            @Override // X.C18M9
            public final void LIZIZ(C18H4 c18h4) {
                CompletionBlock<InterfaceC21299818Gz> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299818Gz.class));
                InterfaceC21299818Gz interfaceC21299818Gz = (InterfaceC21299818Gz) xBaseModelCreateXModel;
                interfaceC21299818Gz.setTraceId(strRelease);
                C18H0 c18h0 = (C18H0) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18H0.class));
                c18h0.setErrorCode(c18h4.LIZJ);
                c18h0.setErrorMessage(c18h4.LIZLLL);
                interfaceC21299818Gz.setErrorInfo(c18h0);
                completionBlock2.onFailure(0, "upload failed", (XBaseResultModel) xBaseModelCreateXModel);
            }

            @Override // X.C18M9
            public final void LIZLLL(C18H4 c18h4) {
                CompletionBlock<InterfaceC21299818Gz> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299818Gz.class));
                InterfaceC21299818Gz interfaceC21299818Gz = (InterfaceC21299818Gz) xBaseModelCreateXModel;
                interfaceC21299818Gz.setTraceId(strRelease);
                C18H0 c18h0 = (C18H0) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18H0.class));
                c18h0.setErrorCode(c18h4.LIZJ);
                c18h0.setErrorMessage(c18h4.LIZLLL);
                interfaceC21299818Gz.setErrorInfo(c18h0);
                completionBlock2.onFailure(-7, "upload cancel", (XBaseResultModel) xBaseModelCreateXModel);
            }

            @Override // X.C18M9
            public final void LJ(C18H4 c18h4) {
                CompletionBlock<InterfaceC21299818Gz> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299818Gz.class));
                InterfaceC21299818Gz interfaceC21299818Gz = (InterfaceC21299818Gz) xBaseModelCreateXModel;
                interfaceC21299818Gz.setTraceId(strRelease);
                InterfaceC21299718Gy interfaceC21299718Gy = (InterfaceC21299718Gy) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21299718Gy.class));
                interfaceC21299718Gy.setVid(c18h4.LIZ);
                interfaceC21299718Gy.setCoverUri(c18h4.LIZIZ);
                Map<String, Object> mapJsonToMap = JsonUtils.INSTANCE.jsonToMap(new JSONObject(c18h4.LJ));
                Intrinsics.checkNotNull(mapJsonToMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                interfaceC21299718Gy.setMetaInfo(mapJsonToMap);
                interfaceC21299818Gz.setVideoInfo(interfaceC21299718Gy);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }

            @Override // X.C18M9
            public final void LIZJ(Exception e, C18H4 c18h4) {
                Intrinsics.checkNotNullParameter(e, "e");
                CompletionBlock<InterfaceC21299818Gz> completionBlock2 = completionBlock;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("some exception happened : ");
                sb2.append(e.getMessage());
                sb2.append("; metaInfo = ");
                sb2.append(c18h4.LJ);
                String strRelease2 = StringBuilderCache.release(sb2);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21299818Gz.class));
                InterfaceC21299818Gz interfaceC21299818Gz = (InterfaceC21299818Gz) xBaseModelCreateXModel;
                interfaceC21299818Gz.setTraceId(strRelease);
                InterfaceC21299718Gy interfaceC21299718Gy = (InterfaceC21299718Gy) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21299718Gy.class));
                interfaceC21299718Gy.setVid(c18h4.LIZ);
                interfaceC21299718Gy.setCoverUri(c18h4.LIZIZ);
                interfaceC21299818Gz.setVideoInfo(interfaceC21299718Gy);
                C18H0 c18h0 = (C18H0) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18H0.class));
                c18h0.setErrorCode(c18h4.LIZJ);
                c18h0.setErrorMessage(c18h4.LIZLLL);
                interfaceC21299818Gz.setErrorInfo(c18h0);
                completionBlock2.onFailure(0, strRelease2, (XBaseResultModel) xBaseModelCreateXModel);
            }
        };
        C18MB c18mb = new C18MB(strRelease, str, this) { // from class: X.18HG
            public final String LIZ;
            public final String LIZIZ;
            public final Boolean LIZJ;

            @Override // X.C18MB
            public final String LIZ() {
                return this.LIZ;
            }

            @Override // X.C18MB
            public final String LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.C18MB
            public final Boolean isBoeEnable() {
                return this.LIZJ;
            }

            {
                Boolean boolValueOf;
                this.LIZ = strRelease;
                this.LIZIZ = str;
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
            iHostMediaDependV2.startVideoUpload(context, c18h3, c18mb, c18m9);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "hostMediaDepend is null", null, 4, null);
    }
}
