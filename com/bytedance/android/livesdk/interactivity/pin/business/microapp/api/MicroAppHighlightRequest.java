package com.bytedance.android.livesdk.interactivity.pin.business.microapp.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2523609nz;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.MicroAppHighlightRequest")
/* loaded from: classes51.dex */
public final class MicroAppHighlightRequest implements InterfaceC2508409lX {
    public static final C2523609nz Companion = new Object() { // from class: X.09nz
    };
    public static final InterfaceC21248117ym<MicroAppHighlightRequest> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_commenter_id;
    public static final InterfaceC21252217zR meta_commenter_open_id;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_pin_id;
    public static final InterfaceC21252217zR meta_room_id;

    @SerializedName("commenter_id")
    public long _commenterId;

    @SerializedName("commenter_open_id")
    public String _commenterOpenId;

    @SerializedName("action_type")
    public int actionType;
    public transient FlexDataNode dataNode;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("pin_id")
    public long pinId;

    @SerializedName("room_id")
    public long roomId;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public MicroAppHighlightRequest() {
        this._commenterOpenId = "0";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final String getCommenterId() {
        return UserIdCompat.Companion.userId(Long.valueOf(this._commenterId), this._commenterOpenId);
    }

    public final HashMap<String, String> toRequestFieldMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put(Scene.SCENE_SERVICE, "applets_highlight");
        map.put("action_type", String.valueOf(this.actionType));
        map.put("room_id", String.valueOf(this.roomId));
        map.put("commenter_id", getCommenterId());
        map.put("msg_id", String.valueOf(this.msgId));
        map.put("pin_id", String.valueOf(this.pinId));
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09nz] */
    static {
        C21247917yk c21247917yk = new C21247917yk("action_type", 2, C260330A2a.LIZJ, null);
        meta_action_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("msg_id", 4, c0a2z, null);
        meta_msg_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("commenter_id", 5, c0a2z, null);
        meta_commenter_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("commenter_open_id", 5000, C260390A2g.LIZJ, null);
        meta_commenter_open_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pin_id", 6, c0a2z, null);
        meta_pin_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MicroAppHighlightRequest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.MicroAppHighlightRequest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(MicroAppHighlightRequest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setCommenterId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._commenterId = UserIdCompat.Companion.toAwemeUserId(value);
        this._commenterOpenId = value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MicroAppHighlightRequest(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this._commenterOpenId = "0";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
