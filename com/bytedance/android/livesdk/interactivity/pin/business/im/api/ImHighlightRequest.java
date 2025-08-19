package com.bytedance.android.livesdk.interactivity.pin.business.im.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2570709va;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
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

@ProtoMessage("webcast.api.room.ImCommonHighlightRequest")
/* loaded from: classes51.dex */
public final class ImHighlightRequest implements InterfaceC2508409lX {
    public static final C2570709va Companion = new Object() { // from class: X.09va
    };
    public static final InterfaceC21248117ym<ImHighlightRequest> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_commenter_id;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_pin_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_scene;

    @SerializedName("action_type")
    public int actionType;

    @SerializedName("commenter_id")
    public long commenterId;
    public transient FlexDataNode dataNode;

    @SerializedName("msg_id")
    public long msgId;

    @SerializedName("pin_id")
    public long pinId;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImHighlightRequest(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ImHighlightRequest() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final HashMap<String, String> toRequestFieldMap() {
        HashMap<String, String> map = new HashMap<>();
        String str = this.scene;
        if (str != null) {
            map.put(Scene.SCENE_SERVICE, str);
        }
        map.put("action_type", String.valueOf(this.actionType));
        map.put("room_id", String.valueOf(this.roomId));
        map.put("msg_id", String.valueOf(this.msgId));
        map.put("commenter_id", String.valueOf(this.commenterId));
        map.put("pin_id", String.valueOf(this.pinId));
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09va] */
    static {
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, C260390A2g.LIZJ, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_type", 2, C260330A2a.LIZJ, null);
        meta_action_type = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("msg_id", 4, c0a2z, null);
        meta_msg_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("commenter_id", 5, c0a2z, null);
        meta_commenter_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pin_id", 6, c0a2z, null);
        meta_pin_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ImHighlightRequest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.ImCommonHighlightRequest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ImHighlightRequest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
