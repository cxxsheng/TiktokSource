package com.bytedance.android.livesdk.chatroom.model.multicamera;

import X.C07WH;
import X.C0A24;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CameraInfo extends FlexModelBase<ICameraInfo> implements ICameraInfo, InterfaceC2508409lX, C07WH {
    public static final C0A24 Companion = new Object() { // from class: X.0A24
    };
    public static final InterfaceC21248117ym<CameraInfo> META;
    public static final InterfaceC21252217zR meta_camera_id;
    public static final InterfaceC21252217zR meta_camera_name;
    public static final InterfaceC21252217zR meta_rtmp_push_url;

    @SerializedName("camera_id")
    public Long cameraId;

    @SerializedName("camera_name")
    public String cameraName;

    @SerializedName("rtmp_push_url")
    public String rtmpPushUrl;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CameraInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICameraInfo
    public Long getCameraId() {
        return (Long) getDataNode().get(meta_camera_id, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICameraInfo
    public String getCameraName() {
        return (String) getDataNode().get(meta_camera_name, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICameraInfo
    public String getRtmpPushUrl() {
        return (String) getDataNode().get(meta_rtmp_push_url, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICameraInfo
    public void setCameraId(Long l) {
        getDataNode().set(meta_camera_id, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICameraInfo
    public void setCameraName(String str) {
        getDataNode().set(meta_camera_name, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.multicamera.ICameraInfo
    public void setRtmpPushUrl(String str) {
        getDataNode().set(meta_rtmp_push_url, str);
    }

    public CameraInfo() {
        super(ICameraInfo.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A24] */
    static {
        C21247917yk c21247917yk = new C21247917yk("camera_id", 1, C0A2Z.LIZJ, null);
        meta_camera_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("camera_name", 2, c260390A2g, null);
        meta_camera_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rtmp_push_url", 3, c260390A2g, null);
        meta_rtmp_push_url = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CameraInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.CameraInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(CameraInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
