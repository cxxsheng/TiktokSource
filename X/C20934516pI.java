package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerSwitchSceneContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.ISwitchChannelInviteData;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20934516pI extends C20899216jb implements InterfaceC20873516fS {
    public final InterfaceC20901816k1 e;

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.e;
    }

    public final void LJIIL(ILinkerMessage msg) {
        ISwitchSceneData switchSceneData;
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        ILinkerSwitchSceneContent switchSceneContent = msg.getSwitchSceneContent();
        if (switchSceneContent != null && (switchSceneData = switchSceneContent.getSwitchSceneData()) != null) {
            IMultiAnchorExtraBridge multiAnchorExtra = switchSceneData.getMultiAnchorExtra();
            if (multiAnchorExtra != null) {
                C20881316gi.LIZLLL(jSONObject, "multi_anchor_extra", C0PH7.LIZ(multiAnchorExtra));
            }
            IMultiChannelInfo multiChannelInfo = switchSceneData.getMultiChannelInfo();
            if (multiChannelInfo != null) {
                C20881316gi.LIZLLL(jSONObject, "multi_channel_info", C263050ACm.LIZ(multiChannelInfo));
            }
            C20881316gi.LIZLLL(jSONObject, "multi_channel_version", String.valueOf(switchSceneData.getVersion()));
        }
        C20950916rw c20950916rwLJJLIIIJL = C20900316jm.LJJLIIIJL(this);
        if (c20950916rwLJJLIIIJL != null) {
            C20881316gi.LIZJ(jSONObject, "relink_success_time_gap", System.currentTimeMillis() - c20950916rwLJJLIIIJL.c);
        }
        C20900316jm.LJJJJI(this).getClass();
        C20939316q4.LJIIL(msg, jSONObject);
        LIZJ(jSONObject);
        C20900316jm.LJJJJI(this).LJJJJJ("duplicate_switch_scene_msg", jSONObject, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20934516pI(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp linkInstanceService) {
        super(interfaceC20896516jA, interfaceC1487320ohL, linkInstanceService);
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.e = linkInstanceService;
    }

    public final void LJIILIIL(C20982816x5 params, ISwitchChannelInviteData iSwitchChannelInviteData, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "invite_params", params.toString());
        if (iSwitchChannelInviteData != null) {
            C20881316gi.LIZLLL(jSONObject, "not_allow_map", iSwitchChannelInviteData.getNotAllowMap().toString());
        }
        LIZJ(jSONObject);
        C20900316jm.LJJJJI(this).LJJJJI("switch_channel_invite_failed", th, jSONObject, Long.valueOf(j));
        C20900316jm.LJJLIL(this).LIZJ("/webcast/linkmic/switch_channel_invite/", new C20899416jd(params.LIZIZ, 0, 0, 0, null, 0, 0, null, null, null, null, 4094), th, j);
    }
}
