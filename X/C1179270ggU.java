package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.discover.model.patch.PoiPatchDataCenter;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.mob.PoiPatchDataMonitorMobEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ggU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179270ggU extends AbstractC1179290ggW implements StatefulMethod {
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0ggV] */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1179300ggX params = (InterfaceC1179300ggX) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        final String dataId = params.getDataId();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dataId: ");
        sb.append(dataId);
        C1181130gjU.LIZ("XGetPoiPatchDataMethod", StringBuilderCache.release(sb));
        final PoiPatchDataCenter poiPatchDataCenterLJIIIZ = SearchLifeService.LJIIJ().LJIIIZ();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZLLL = poiPatchDataCenterLJIIIZ.LIZLLL(dataId);
        objectRef.element = LIZLLL;
        if (LIZLLL == 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dataId: ");
            sb2.append(dataId);
            sb2.append(" 数据还没准备好，注册回调等待数据");
            C1181130gjU.LIZ("XGetPoiPatchDataMethod", StringBuilderCache.release(sb2));
            poiPatchDataCenterLJIIIZ.LIZIZ(dataId, new InterfaceC1172450gVU<String>() { // from class: X.0ggV
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1172450gVU
                public final void onSuccess(String data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    objectRef.element = data;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("dataId: ");
                    sb3.append(dataId);
                    sb3.append(" 收到patch数据，回调");
                    C1181130gjU.LIZ("XGetPoiPatchDataMethod", StringBuilderCache.release(sb3));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    CompletionBlock<InterfaceC1179310ggY> completionBlock = callback;
                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1179310ggY.class);
                    ((InterfaceC1179310ggY) xBaseModelCreateXModel).setPatchData(objectRef.element);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    poiPatchDataCenterLJIIIZ.LIZ(dataId);
                    C1179270ggU c1179270ggU = this;
                    String str = dataId;
                    long j = jCurrentTimeMillis;
                    c1179270ggU.getClass();
                    C1179270ggU.LIZJ(j, jCurrentTimeMillis2, str, false);
                }
            });
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("dataId: ");
        sb3.append(dataId);
        sb3.append(" 成功获取patch数据，返回给前端");
        C1181130gjU.LIZ("XGetPoiPatchDataMethod", StringBuilderCache.release(sb3));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1179310ggY.class);
        ((InterfaceC1179310ggY) xBaseModelCreateXModel).setPatchData((String) objectRef.element);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        LIZJ(jCurrentTimeMillis, jCurrentTimeMillis2, dataId, true);
    }

    public static void LIZJ(long j, long j2, String dataId, boolean z) {
        String str;
        PoiPatchDataMonitorMobEvent poiPatchDataMonitorMobEvent = new PoiPatchDataMonitorMobEvent();
        poiPatchDataMonitorMobEvent.LIZLLL("receiveRequestTimestamp", String.valueOf(j));
        Intrinsics.checkNotNullParameter(dataId, "dataId");
        poiPatchDataMonitorMobEvent.LIZLLL("dataId", dataId);
        poiPatchDataMonitorMobEvent.LIZLLL("sendDataTimestamp", String.valueOf(j2));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        poiPatchDataMonitorMobEvent.LIZLLL("dataIsReady", str);
        poiPatchDataMonitorMobEvent.LIZLLL("dataHandledTime", String.valueOf(j2 - j));
        poiPatchDataMonitorMobEvent.LIZLLL("result", ProfileManager.VERSION);
        poiPatchDataMonitorMobEvent.post();
    }
}
