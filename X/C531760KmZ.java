package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.JsonUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* renamed from: X.0KmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531760KmZ extends AbstractC531790Kmc implements StatefulMethod {
    public boolean d;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        BDVideoUploader bDVideoUploader = C0KPX.LIZ;
        if (bDVideoUploader != null) {
            bDVideoUploader.close();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02b7 A[Catch: IOException -> 0x02c5, TryCatch #7 {IOException -> 0x02c5, blocks: (B:144:0x02b2, B:146:0x02b7, B:148:0x02bc, B:150:0x02c1), top: B:194:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02bc A[Catch: IOException -> 0x02c5, TryCatch #7 {IOException -> 0x02c5, blocks: (B:144:0x02b2, B:146:0x02b7, B:148:0x02bc, B:150:0x02c1), top: B:194:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c1 A[Catch: IOException -> 0x02c5, TRY_LEAVE, TryCatch #7 {IOException -> 0x02c5, blocks: (B:144:0x02b2, B:146:0x02b7, B:148:0x02bc, B:150:0x02c1), top: B:194:0x02b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ac A[Catch: IOException -> 0x01bf, TRY_ENTER, TryCatch #10 {IOException -> 0x01bf, blocks: (B:80:0x01ac, B:82:0x01b1, B:84:0x01b6, B:86:0x01bb, B:63:0x0188, B:64:0x018b, B:66:0x0190, B:68:0x0195), top: B:196:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01b1 A[Catch: IOException -> 0x01bf, TryCatch #10 {IOException -> 0x01bf, blocks: (B:80:0x01ac, B:82:0x01b1, B:84:0x01b6, B:86:0x01bb, B:63:0x0188, B:64:0x018b, B:66:0x0190, B:68:0x0195), top: B:196:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b6 A[Catch: IOException -> 0x01bf, TryCatch #10 {IOException -> 0x01bf, blocks: (B:80:0x01ac, B:82:0x01b1, B:84:0x01b6, B:86:0x01bb, B:63:0x0188, B:64:0x018b, B:66:0x0190, B:68:0x0195), top: B:196:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bb A[Catch: IOException -> 0x01bf, TRY_LEAVE, TryCatch #10 {IOException -> 0x01bf, blocks: (B:80:0x01ac, B:82:0x01b1, B:84:0x01b6, B:86:0x01bb, B:63:0x0188, B:64:0x018b, B:66:0x0190, B:68:0x0195), top: B:196:0x0154 }] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(final com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r21, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r22, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C531760KmZ.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Kmj] */
    public final void LIZ(final IBDXBridgeContext iBDXBridgeContext, String str, InterfaceC531780Kmb interfaceC531780Kmb, final CompletionBlock completionBlock) {
        final String strRelease;
        Number sliceSize;
        InterfaceC531810Kme uploadConfig = interfaceC531780Kmb.getUploadConfig();
        if (uploadConfig == null || (strRelease = uploadConfig.getTraceId()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bridge_");
            sb.append(UUID.randomUUID());
            strRelease = StringBuilderCache.release(sb);
        }
        final ?? r1 = new InterfaceC531900Kmn() { // from class: X.0Kmj
            @Override // X.InterfaceC531900Kmn
            public final void LIZ(long j) {
                iBDXBridgeContext.sendEvent("uploadVideoToVODProgress", MapsKt__MapsKt.mapOf(TuplesKt.to("traceID", strRelease), TuplesKt.to("traceId", strRelease), TuplesKt.to("progress", Float.valueOf(j / 100))));
            }

            @Override // X.InterfaceC531900Kmn
            public final void LIZJ(C531890Kmm c531890Kmm) {
                CompletionBlock<InterfaceC531840Kmh> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC531840Kmh.class));
                InterfaceC531840Kmh interfaceC531840Kmh = (InterfaceC531840Kmh) xBaseModelCreateXModel;
                interfaceC531840Kmh.setTraceId(strRelease);
                InterfaceC531850Kmi interfaceC531850Kmi = (InterfaceC531850Kmi) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531850Kmi.class));
                interfaceC531850Kmi.setErrorCode(c531890Kmm.LIZJ);
                interfaceC531850Kmi.setErrorMessage(c531890Kmm.LIZLLL);
                interfaceC531840Kmh.setErrorInfo(interfaceC531850Kmi);
                completionBlock2.onFailure(0, "upload failed", (XBaseResultModel) xBaseModelCreateXModel);
            }

            @Override // X.InterfaceC531900Kmn
            public final void LIZLLL(C531890Kmm c531890Kmm) {
                CompletionBlock<InterfaceC531840Kmh> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC531840Kmh.class));
                InterfaceC531840Kmh interfaceC531840Kmh = (InterfaceC531840Kmh) xBaseModelCreateXModel;
                interfaceC531840Kmh.setTraceId(strRelease);
                InterfaceC531850Kmi interfaceC531850Kmi = (InterfaceC531850Kmi) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531850Kmi.class));
                interfaceC531850Kmi.setErrorCode(c531890Kmm.LIZJ);
                interfaceC531850Kmi.setErrorMessage(c531890Kmm.LIZLLL);
                interfaceC531840Kmh.setErrorInfo(interfaceC531850Kmi);
                completionBlock2.onFailure(-7, "upload cancel", (XBaseResultModel) xBaseModelCreateXModel);
            }

            @Override // X.InterfaceC531900Kmn
            public final void LIZIZ(C531890Kmm c531890Kmm) {
                CompletionBlock<InterfaceC531840Kmh> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC531840Kmh.class));
                InterfaceC531840Kmh interfaceC531840Kmh = (InterfaceC531840Kmh) xBaseModelCreateXModel;
                interfaceC531840Kmh.setTraceId(strRelease);
                InterfaceC531880Kml interfaceC531880Kml = (InterfaceC531880Kml) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531880Kml.class));
                interfaceC531880Kml.setVid(c531890Kmm.LIZ);
                interfaceC531880Kml.setCoverUri(c531890Kmm.LIZIZ);
                Map<String, Object> mapJsonToMap = JsonUtils.INSTANCE.jsonToMap(new JSONObject(c531890Kmm.LJ));
                Intrinsics.checkNotNull(mapJsonToMap, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                interfaceC531880Kml.setMetaInfo(mapJsonToMap);
                interfaceC531840Kmh.setVideoInfo(interfaceC531880Kml);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }

            @Override // X.InterfaceC531900Kmn
            public final void LJ(Exception e, C531890Kmm c531890Kmm) {
                Intrinsics.checkNotNullParameter(e, "e");
                CompletionBlock<InterfaceC531840Kmh> completionBlock2 = completionBlock;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("some exception happened : ");
                sb2.append(e.getMessage());
                sb2.append("; metaInfo = ");
                sb2.append(c531890Kmm.LJ);
                String strRelease2 = StringBuilderCache.release(sb2);
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC531840Kmh.class));
                InterfaceC531840Kmh interfaceC531840Kmh = (InterfaceC531840Kmh) xBaseModelCreateXModel;
                interfaceC531840Kmh.setTraceId(strRelease);
                InterfaceC531880Kml interfaceC531880Kml = (InterfaceC531880Kml) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531880Kml.class));
                interfaceC531880Kml.setVid(c531890Kmm.LIZ);
                interfaceC531880Kml.setCoverUri(c531890Kmm.LIZIZ);
                interfaceC531840Kmh.setVideoInfo(interfaceC531880Kml);
                InterfaceC531850Kmi interfaceC531850Kmi = (InterfaceC531850Kmi) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC531850Kmi.class));
                interfaceC531850Kmi.setErrorCode(c531890Kmm.LIZJ);
                interfaceC531850Kmi.setErrorMessage(c531890Kmm.LIZLLL);
                interfaceC531840Kmh.setErrorInfo(interfaceC531850Kmi);
                completionBlock2.onFailure(0, strRelease2, (XBaseResultModel) xBaseModelCreateXModel);
            }
        };
        C531820Kmf c531820Kmf = new C531820Kmf(strRelease, str, this);
        final BDVideoUploader bDVideoUploader = new BDVideoUploader();
        bDVideoUploader.setPathName(str);
        bDVideoUploader.setUploadDomain(interfaceC531780Kmb.getAuthConfig().getHostName());
        bDVideoUploader.setTopAccessKey(interfaceC531780Kmb.getAuthConfig().getAccessKeyId());
        bDVideoUploader.setTopSecretKey(interfaceC531780Kmb.getAuthConfig().getSecretAccessKey());
        bDVideoUploader.setTopSessionToken(interfaceC531780Kmb.getAuthConfig().getSessionToken());
        bDVideoUploader.setSpaceName(interfaceC531780Kmb.getAuthConfig().getSpaceName());
        InterfaceC531810Kme uploadConfig2 = interfaceC531780Kmb.getUploadConfig();
        Number socketNum = null;
        if (uploadConfig2 != null && uploadConfig2.getSliceSize() != null) {
            InterfaceC531810Kme uploadConfig3 = interfaceC531780Kmb.getUploadConfig();
            if (uploadConfig3 != null) {
                sliceSize = uploadConfig3.getSliceSize();
            } else {
                sliceSize = null;
            }
            Intrinsics.checkNotNull(sliceSize);
            bDVideoUploader.setSliceSize(sliceSize.intValue());
        } else {
            bDVideoUploader.setSliceSize(524288);
        }
        InterfaceC531810Kme uploadConfig4 = interfaceC531780Kmb.getUploadConfig();
        if (uploadConfig4 != null && uploadConfig4.getSocketNum() != null) {
            InterfaceC531810Kme uploadConfig5 = interfaceC531780Kmb.getUploadConfig();
            if (uploadConfig5 != null) {
                socketNum = uploadConfig5.getSocketNum();
            }
            Intrinsics.checkNotNull(socketNum);
            bDVideoUploader.setSocketNum(socketNum.intValue());
        } else {
            bDVideoUploader.setSocketNum(2);
        }
        bDVideoUploader.setSliceReTryCount(3);
        bDVideoUploader.setFileRetryCount(3);
        bDVideoUploader.setTraceId(strRelease);
        Boolean bool = c531820Kmf.LIZ;
        if (bool != null) {
            bDVideoUploader.setOpenBoe(bool.booleanValue());
        }
        C0KPX.LIZ = bDVideoUploader;
        Intrinsics.checkNotNull(bDVideoUploader);
        bDVideoUploader.setListener(new BDVideoUploaderListener(r1, bDVideoUploader) { // from class: X.0Kmk
            public final InterfaceC531900Kmn LIZ;
            public final BDVideoUploader LIZIZ;

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final String getStringFromExtern(int i) {
                return "";
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onLog(int i, int i2, String str2) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onUploadVideoStage(int i, long j) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final int videoUploadCheckNetState(int i, int i2) {
                return 0;
            }

            {
                Intrinsics.checkNotNullParameter(r1, "callback");
                Intrinsics.checkNotNullParameter(bDVideoUploader, "uploader");
                this.LIZ = r1;
                this.LIZIZ = bDVideoUploader;
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) {
                C531890Kmm c531890Kmm = new C531890Kmm(bDVideoInfo);
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    this.LIZ.LIZLLL(c531890Kmm);
                                    this.LIZIZ.close();
                                    return;
                                }
                                return;
                            }
                            this.LIZ.LIZJ(c531890Kmm);
                            this.LIZIZ.close();
                            return;
                        }
                        this.LIZ.LIZ(j);
                        return;
                    }
                    this.LIZ.LIZIZ(c531890Kmm);
                    this.LIZIZ.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.uti.xup1", "ono", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZ.LJ(e, c531890Kmm);
                    this.LIZIZ.close();
                }
            }
        });
        BDVideoUploader bDVideoUploader2 = C0KPX.LIZ;
        if (bDVideoUploader2 != null) {
            bDVideoUploader2.start();
        }
    }
}
