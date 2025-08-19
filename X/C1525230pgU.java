package X;

import com.bytedance.android.livehostapi.business.depend.gamecp.InstalledFinishData;
import com.bytedance.android.livehostapi.business.depend.gamecp.ProgressData;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525230pgU extends AbstractC1496020ovN {
    public static int LIZJ(ProgressData progressData) {
        Object objLIZ;
        C1295040jhD c1295040jhDLLJJJJ;
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (c1295040jhDLLJJJJ = iLiveOuterServiceLLLLLLIL.LLJJJJ()) != null) {
            objLIZ = c1295040jhDLLJJJJ.LIZ("live_gamecp_download_disguised_progress_enable", Boolean.FALSE);
        } else {
            objLIZ = null;
        }
        if (Intrinsics.areEqual(objLIZ, Boolean.TRUE)) {
            return progressData.LJ;
        }
        return progressData.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0098 A[PHI: r0
      0x0098: PHI (r0v14 java.lang.Integer) = (r0v13 java.lang.Integer), (r0v27 java.lang.Integer) binds: [B:22:0x008a, B:25:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r18, com.bytedance.ies.xbridge.model.idl.CompletionBlock r19, com.bytedance.ies.xbridge.XBridgePlatformType r20) {
        /*
            r17 = this;
            r2 = r18
            X.0ovO r2 = (X.InterfaceC1496030ovO) r2
            java.lang.String r10 = "1"
            java.lang.String r9 = "c.s.a.u.aw.d.ui.sea.j.xb.id.xre3"
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "callback"
            r11 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "type"
            r1 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Map r7 = r2.getDownloadInfo()
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L2f
            r12 = 0
            r13 = 0
            r15 = 6
            r14 = r13
            r16 = r13
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r11, r12, r13, r14, r15, r16)
            return
        L2f:
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.RuntimeException -> Ld7
            java.lang.String r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r7)     // Catch: java.lang.RuntimeException -> Ld7
            com.google.gson.JsonParser r0 = new com.google.gson.JsonParser     // Catch: java.lang.RuntimeException -> Ld7
            r0.<init>()     // Catch: java.lang.RuntimeException -> Ld7
            com.google.gson.JsonElement r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.parse(r0, r1)     // Catch: java.lang.RuntimeException -> Ld7
            com.google.gson.JsonObject r6 = r0.getAsJsonObject()     // Catch: java.lang.RuntimeException -> Ld7
            java.lang.String r0 = "getAsJsonObject(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.RuntimeException -> Ld7
            kotlin.jvm.internal.Ref$IntRef r4 = new kotlin.jvm.internal.Ref$IntRef
            r4.<init>()
            java.lang.Class<com.bytedance.android.livehostapi.business.IHostGameCP> r0 = com.bytedance.android.livehostapi.business.IHostGameCP.class
            com.bytedance.android.live.base.IService r5 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.business.IHostGameCP r5 = (com.bytedance.android.livehostapi.business.IHostGameCP) r5
            java.lang.String r8 = "token"
            com.google.gson.JsonElement r0 = r6.get(r8)
            r3 = 0
            if (r0 == 0) goto L60
            goto L62
        L60:
            r1 = r3
            goto L66
        L62:
            java.lang.String r1 = r0.getAsString()     // Catch: java.lang.Throwable -> L6a
        L66:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L6a
            goto L79
        L6a:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "optstr"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r9, r0, r1, r10)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r1)
        L79:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L80
            r1 = r3
        L80:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L86
            java.lang.String r1 = ""
        L86:
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r1)
            if (r0 != 0) goto L98
            if (r5 == 0) goto Ld5
            int r0 = r5.LLIIIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto La1
        L98:
            r6.addProperty(r8, r0)
            int r0 = r0.intValue()
            r4.element = r0
        La1:
            if (r5 == 0) goto Ld5
            r2 = r17
            com.bytedance.ies.xbridge.model.context.XContextProviderFactory r0 = r2.getContextProviderFactory()
            android.content.Context r1 = X.C1185370gqK.LIZ(r0)
            X.0pgX r0 = new X.0pgX
            r0.<init>(r7, r5, r2, r4)
            int r0 = r5.U(r1, r6, r0)
        Lb6:
            r4.element = r0
            java.lang.Class<X.0ovM> r0 = X.InterfaceC1496010ovM.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.ies.xbridge.model.idl.XBaseModel r2 = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel(r0)
            r1 = r2
            X.0ovM r1 = (X.InterfaceC1496010ovM) r1
            int r0 = r4.element
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.setToken(r0)
            com.bytedance.ies.xbridge.model.idl.XBaseResultModel r2 = (com.bytedance.ies.xbridge.model.idl.XBaseResultModel) r2
            r0 = 2
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onSuccess$default(r11, r2, r3, r0, r3)
            return
        Ld5:
            r0 = 0
            goto Lb6
        Ld7:
            r2 = move-exception
            java.lang.String r1 = "h"
            java.lang.String r0 = "java/lang/RuntimeException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r9, r1, r0, r10)
            r12 = 0
            r13 = 0
            r15 = 6
            r14 = r13
            r16 = r13
            com.bytedance.ies.xbridge.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1525230pgU.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }

    public static void LIZLLL(C1525230pgU c1525230pgU, int i, int i2, int i3, int i4, InstalledFinishData installedFinishData, int i5) {
        Map<String, String> eventMap;
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        if ((i5 & 16) != 0) {
            installedFinishData = null;
        }
        c1525230pgU.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("downStatus", Integer.valueOf(i));
        linkedHashMap.put("token", Integer.valueOf(i2));
        linkedHashMap.put("process", Integer.valueOf(i3));
        linkedHashMap.put("errorCode", Integer.valueOf(i4));
        if (installedFinishData != null && (eventMap = installedFinishData.getEventMap()) != null && (!eventMap.isEmpty())) {
            linkedHashMap.putAll(eventMap);
        }
        IDLXBridgeMethod.JSEventDelegate jSEventDelegate = (IDLXBridgeMethod.JSEventDelegate) c1525230pgU.provideContext(IDLXBridgeMethod.JSEventDelegate.class);
        if (jSEventDelegate != null) {
            jSEventDelegate.sendJSEvent("gamePromoterDownloadStatusEvent", linkedHashMap);
        }
    }
}
