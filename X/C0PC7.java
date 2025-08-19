package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybGuestLinkChangeAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybLinkCallScene;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMainLinkChangeAction;
import com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink.MultiLinkHybMediaChangeAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PC7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PC7 {
    public static JsonObject LIZ(C0PC9 c0pc9) {
        boolean z;
        String actionType;
        if (c0pc9 == null) {
            return null;
        }
        MultiLinkHybLinkCallScene multiLinkHybLinkCallSceneLIZ = c0pc9.LIZ();
        MultiLinkHybLinkCallScene multiLinkHybLinkCallScene = MultiLinkHybLinkCallScene.NotDefine;
        if (multiLinkHybLinkCallSceneLIZ != multiLinkHybLinkCallScene && !(c0pc9.LIZIZ() instanceof C0PCC)) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("is_sync_call", Boolean.valueOf(c0pc9.LIZLLL()));
            jsonObject.addProperty("call_scene", c0pc9.LIZ().getCallSceneType());
            C0PC3 c0pc3 = C0PC6.LJJJIL;
            C0PC6 changeAction = c0pc9.LIZIZ();
            c0pc3.getClass();
            Intrinsics.checkNotNullParameter(changeAction, "changeAction");
            if (changeAction instanceof MultiLinkHybMediaChangeAction) {
                actionType = ((MultiLinkHybMediaChangeAction) changeAction).getActionType();
            } else if (changeAction instanceof MultiLinkHybMainLinkChangeAction) {
                actionType = ((MultiLinkHybMainLinkChangeAction) changeAction).getActionType();
            } else if (changeAction instanceof MultiLinkHybGuestLinkChangeAction) {
                actionType = ((MultiLinkHybGuestLinkChangeAction) changeAction).getActionType();
            } else {
                actionType = "";
            }
            jsonObject.addProperty("act_type", actionType);
            jsonObject.add("act_rsp_extra", c0pc9.LIZJ());
            return jsonObject;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHybLinkChangeCallRsp but null callSceneReady=");
        if (c0pc9.LIZ() == multiLinkHybLinkCallScene) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" callTypeReady=");
        sb.append(c0pc9.LIZIZ() instanceof C0PCC);
        ALogger.i("HybLinkManager-BaseChangeRoute", StringBuilderCache.release(sb));
        return null;
    }
}
