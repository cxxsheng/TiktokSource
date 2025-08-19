package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.1C6N, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C6N extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackSocketNotExist() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "socket does not exist", 21102, 3, "D").build());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x015d, code lost:
    
        if (r10.equals("exit_group") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0167, code lost:
    
        if (r10.equals("join_group") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x016b, code lost:
    
        r5 = r4.LJIIJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x016d, code lost:
    
        if (r5 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x016f, code lost:
    
        r6 = r5.optJSONArray("groupInfoArray");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0175, code lost:
    
        if (r6 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0177, code lost:
    
        r7 = com.bytedance.memoryx.StringBuilderCache.get();
        r7.append("socketTaskId:");
        r7.append(r4.LIZIZ.intValue());
        r7.append(", operationType:");
        r7.append(r4.LJFF);
        r7.append(", envId:");
        r7.append(r4.LIZLLL);
        r7.append(", serviceId:");
        r7.append(r4.LJ);
        r7.append(", path:");
        r7.append(r4.LIZJ);
        r7.append(", groupInfo:");
        r7.append(r6);
        com.bytedance.bdp.appbase.base.log.BdpLogger.i("OperateCloudSocketTaskApiHandler", com.bytedance.memoryx.StringBuilderCache.release(r7));
        r2 = (com.tt.miniapp.websocket.mgr.SocketManager) r3.LIZ.getService(com.tt.miniapp.websocket.mgr.SocketManager.class);
        r1 = r4.LIZIZ;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "paramParser.socketTaskId");
        r8 = r2.getSocketTask(r1.intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01d1, code lost:
    
        if (r8 != null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01d3, code lost:
    
        r3.callbackSocketNotExist();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01db, code lost:
    
        if (r8.isWsConnected() != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01dd, code lost:
    
        r3.callbackData(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData.Builder.createFail(r3.getApiName(), "socket is not open", 21103, 4, "D").build());
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01f4, code lost:
    
        r15 = new java.util.ArrayList();
        r7 = r6.length();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01fe, code lost:
    
        if (r5 >= r7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0200, code lost:
    
        r2 = r6.optJSONObject(r5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "groupInfo.optJSONObject(index)");
        r15.add(r2);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x020f, code lost:
    
        r2 = r3.LIZ;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "context");
        r9 = new com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudRequester(r2);
        r10 = r4.LIZLLL;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, "paramParser.envID");
        r11 = r4.LJ;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, "paramParser.serviceID");
        r13 = r4.LIZJ;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "paramParser.path");
        r5 = com.bytedance.memoryx.StringBuilderCache.get();
        r5.append(r8.getRequest().extra.optString("timestamp"));
        r5.append('_');
        r5.append(r4.LIZIZ.intValue());
        r14 = com.bytedance.memoryx.StringBuilderCache.release(r5);
        r12 = r4.LJFF;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "paramParser.operationType");
        r1 = new X.C2228931C5o(r3);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, "clientSessionId");
        r9.LJI(com.bytedance.bdp.app.miniapp.se.cloud.AwemeCloudConstant$RefreshFromSource.ChangeGroup, new X.C1C5J(r9, r10, r11, r12, r13, r14, r15, r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0271, code lost:
    
        r3.callbackInternalError("params groupInfoArray is required");
     */
    /* JADX WARN: Type inference failed for: r1v28, types: [X.1C5o] */
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo r18) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1C6N.handleApi(com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo):void");
    }

    public C1C6N(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
