package com.bytedance.android.livesdk.interactivity.pin.business.common.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261710A7i;
import X.C941030aUE;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.room.CommonPictureTextHighlightRequest")
/* loaded from: classes51.dex */
public final class CommonPictureTextHighlightRequest implements InterfaceC2508409lX {
    public static final C261710A7i Companion = new Object() { // from class: X.0A7i
    };
    public static final InterfaceC21248117ym<CommonPictureTextHighlightRequest> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_pin_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_scene;

    @SerializedName("action_type")
    public int _actionType;

    @SerializedName("pin_id")
    public long _pinId;

    @SerializedName("room_id")
    public long _roomId;

    @SerializedName(Scene.SCENE_SERVICE)
    public String _scene;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommonPictureTextHighlightRequest(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final int getActionType() {
        return this._actionType;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final long getPinId() {
        return this._pinId;
    }

    public final long getRoomId() {
        return this._roomId;
    }

    public final String getScene() {
        return this._scene;
    }

    public final int get_actionType() {
        return this._actionType;
    }

    public final long get_pinId() {
        return this._pinId;
    }

    public final long get_roomId() {
        return this._roomId;
    }

    public final String get_scene() {
        return this._scene;
    }

    public final void setActionType(int i) {
        this._actionType = i;
    }

    public final void setPinId(long j) {
        this._pinId = j;
    }

    public final void setRoomId(long j) {
        this._roomId = j;
    }

    public final void setScene(String str) {
        this._scene = str;
    }

    public final void set_actionType(int i) {
        this._actionType = i;
    }

    public final void set_pinId(long j) {
        this._pinId = j;
    }

    public final void set_roomId(long j) {
        this._roomId = j;
    }

    public final void set_scene(String str) {
        this._scene = str;
    }

    public CommonPictureTextHighlightRequest() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A7i] */
    static {
        C21247917yk c21247917yk = new C21247917yk(Scene.SCENE_SERVICE, 1, C260390A2g.LIZJ, null);
        meta_scene = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_type", 2, C260330A2a.LIZJ, null);
        meta_action_type = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 3, c0a2z, null);
        meta_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pin_id", 4, c0a2z, null);
        meta_pin_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommonPictureTextHighlightRequest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CommonPictureTextHighlightRequest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(CommonPictureTextHighlightRequest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final Observable<C941030aUE<CommonPictureTextHighlightResponse>> request() {
        HashMap map = new HashMap();
        String scene = getScene();
        if (scene != null) {
            map.put(Scene.SCENE_SERVICE, scene);
        }
        map.put("action_type", String.valueOf(getActionType()));
        map.put("room_id", String.valueOf(getRoomId()));
        map.put("pin_id", String.valueOf(getPinId()));
        PinCommonPictureTextApi.LIZ.getClass();
        Object service = LiveClient.get().getService(PinCommonPictureTextApi.class);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return ((PinCommonPictureTextApi) service).request(map);
    }
}
