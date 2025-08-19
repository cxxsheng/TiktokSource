package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C09ZC;
import X.C0A2Z;
import X.C1607280rop;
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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class SelfDisciplineInfo extends FlexModelBase<ISelfDisciplineInfo> implements ISelfDisciplineInfo, InterfaceC2508409lX, C07WH {
    public static final C09ZC Companion = new C09ZC();
    public static final InterfaceC21248117ym<SelfDisciplineInfo> META;
    public static final InterfaceC21252217zR meta_current_target;
    public static final InterfaceC21252217zR meta_punch_duration;
    public static final InterfaceC21252217zR meta_room_punch_count;
    public static final InterfaceC21252217zR meta_target_icon_uri;
    public static final InterfaceC21252217zR meta_target_list;
    public static final InterfaceC21252217zR meta_text;

    @SerializedName("current_target")
    public String currentTarget;

    @SerializedName("text")
    public String indicatorText;

    @SerializedName("punch_duration")
    public long punchDuration;

    @SerializedName("room_punch_count")
    public String roomPunchCount;

    @SerializedName("target_icon_uri")
    public String targetIconUri;

    @SerializedName("target_list")
    public List<String> targetList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelfDisciplineInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public String getCurrentTarget() {
        return (String) getDataNode().get(meta_current_target, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public String getIndicatorText() {
        return (String) getDataNode().get(meta_text, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public long getPunchDuration() {
        return ((Long) getDataNode().get(meta_punch_duration, 600L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public String getRoomPunchCount() {
        return (String) getDataNode().get(meta_room_punch_count, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public String getTargetIconUri() {
        return (String) getDataNode().get(meta_target_icon_uri, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public List<String> getTargetList() {
        return (List) getDataNode().get(meta_target_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public void setCurrentTarget(String str) {
        getDataNode().set(meta_current_target, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public void setIndicatorText(String str) {
        getDataNode().set(meta_text, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public void setPunchDuration(long j) {
        getDataNode().set(meta_punch_duration, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public void setRoomPunchCount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_room_punch_count, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public void setTargetIconUri(String str) {
        getDataNode().set(meta_target_icon_uri, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISelfDisciplineInfo
    public void setTargetList(List<String> list) {
        getDataNode().set(meta_target_list, list);
    }

    public SelfDisciplineInfo() {
        super(ISelfDisciplineInfo.class);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("target_list", 1, new C1607280rop(c260390A2g), null);
        meta_target_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("current_target", 2, c260390A2g, null);
        meta_current_target = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("target_icon_uri", 3, c260390A2g, null);
        meta_target_icon_uri = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("text", 4, c260390A2g, null);
        meta_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("punch_duration", 6, C0A2Z.LIZJ, null);
        meta_punch_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room_punch_count", 7, c260390A2g, null);
        meta_room_punch_count = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk6, c21247917yk5, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SelfDisciplineInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SelfDisciplineInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(SelfDisciplineInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
