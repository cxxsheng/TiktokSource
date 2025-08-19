package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C0A6A;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_audience.UpdatePositionResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerUpdatePositionResult extends FlexModelBase<ILinkerUpdatePositionResult> implements ILinkerUpdatePositionResult, InterfaceC2508409lX, C07WH {
    public static final C0A6A Companion = new Object() { // from class: X.0A6A
    };
    public static final InterfaceC21248117ym<LinkerUpdatePositionResult> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("client_ui_info")
    public final ClientUIInfo clientUiInfo;
    public NullableCachedModelProperty<ClientUIInfo> clientUiInfoDelegate;

    @SerializedName("linked_users")
    public List<? extends IAnchorLinkUserBridge> linkUsers;

    @IgnoreProtoFieldCheck
    @SerializedName("linker_content_map")
    public Map<Long, ? extends RoomLinkerContent> linkerContentMap;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult
    public ClientUIInfo getClientUiInfo() {
        return this.clientUiInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult
    public Map<Long, RoomLinkerContent> getLinkerContentMap() {
        return (Map) getDataNode().get(meta_linker_content_map, new LinkedHashMap());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult
    public long getVersion() {
        return ((Long) getDataNode().get(meta_version, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult
    public void setLinkUsers(List<? extends IAnchorLinkUserBridge> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        getDataNode().set(meta_linked_users, list);
    }

    public void setLinkerContentMap(Map<Long, ? extends RoomLinkerContent> map) {
        getDataNode().set(meta_linker_content_map, map);
    }

    public void setVersion(long j) {
        getDataNode().set(meta_version, Long.valueOf(j));
    }

    public LinkerUpdatePositionResult() {
        super(ILinkerUpdatePositionResult.class);
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkerUpdatePositionResult
    public List<? extends IAnchorLinkUserBridge> getLinkUsers() {
        List<? extends IAnchorLinkUserBridge> list = (List) getDataNode().get(meta_linked_users, new ArrayList());
        if (list == null) {
            return null;
        }
        return list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A6A] */
    static {
        C21247917yk c21247917yk = new C21247917yk("linked_users", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(940));
        meta_linked_users = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("version", 3, c0a2z, null);
        meta_version = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("linker_content_map", 4, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(941));
        meta_linker_content_map = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("client_ui_info", 5, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(939));
        meta_client_ui_info = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerUpdatePositionResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.UpdatePositionResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkerUpdatePositionResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerUpdatePositionResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.clientUiInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_ui_info, null);
        getDataNode().initWith(reader, META);
    }
}
