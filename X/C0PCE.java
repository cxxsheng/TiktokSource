package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkGetAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMainLinkGetAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaGetAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCE {
    public static JsonObject LIZ(C0PCG c0pcg) {
        boolean z;
        String actionType;
        if (c0pcg == null) {
            return null;
        }
        MultiLinkHybLinkCallScene multiLinkHybLinkCallSceneLIZ = c0pcg.LIZ();
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene = MultiLinkHybLinkCallScene.NotDefine;
        if (multiLinkHybLinkCallSceneLIZ != multiLinkHybLinkCallScene && !(c0pcg.LIZIZ() instanceof C0PCM)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("call_scene", c0pcg.LIZ().getCallSceneType());
            C0PCF c0pcf = C0PCI.LJJJJI;
            C0PCI changeAction = c0pcg.LIZIZ();
            c0pcf.getClass();
            Intrinsics.checkNotNullParameter(changeAction, "changeAction");
            if (changeAction instanceof MultiLinkHybMediaGetAction) {
                actionType = ((MultiLinkHybMediaGetAction) changeAction).getActionType();
            } else if (changeAction instanceof MultiLinkHybMainLinkGetAction) {
                actionType = ((MultiLinkHybMainLinkGetAction) changeAction).getActionType();
            } else if (changeAction instanceof MultiLinkHybGuestLinkGetAction) {
                actionType = ((MultiLinkHybGuestLinkGetAction) changeAction).getActionType();
            } else {
                actionType = "";
            }
            jsonObject.addProperty("get_status_type", actionType);
            jsonObject.add("get_status_rsp_extra", c0pcg.LIZJ());
            return jsonObject;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHybLinkGetCallRsp but null callSceneReady=");
        if (c0pcg.LIZ() == multiLinkHybLinkCallScene) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" callTypeReady=");
        sb.append(c0pcg.LIZIZ() instanceof C0PCM);
        ALogger.i("HybLinkManager-BaseGetRoute", StringBuilderCache.release(sb));
        return null;
    }
}
