package X;

import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import org.json.JSONObject;

/* renamed from: X.0Pj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656980Pj3 {
    public final C1878407Hf LIZ = new C1878407Hf();

    public static void LIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
        VideoPlayDataContext videoPlayDataContext;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("VideoPlay");
        if ((c1627510sLSLJFF instanceof VideoPlayDataContext) && (videoPlayDataContext = (VideoPlayDataContext) c1627510sLSLJFF) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("item_id", videoPlayDataContext.bl1().getValue());
            jSONObject.put("status", videoPlayDataContext.al1().getValue().intValue());
            interfaceC639450Ovs.addSeiField("anchor_video_play", jSONObject, 1, false, false);
        }
    }
}
