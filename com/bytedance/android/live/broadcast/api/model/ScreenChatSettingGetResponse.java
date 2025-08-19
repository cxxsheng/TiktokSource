package com.bytedance.android.live.broadcast.api.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260130A1g;
import X.C260150A1i;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.privilege.ScreenChatSettingGetResponse.Data")
/* loaded from: classes51.dex */
public final class ScreenChatSettingGetResponse implements InterfaceC2508409lX {
    public static final C260150A1i Companion = new Object() { // from class: X.0A1i
    };
    public static final InterfaceC21248117ym<ScreenChatSettingGetResponse> META;
    public static final InterfaceC21252217zR meta_setting;

    @SerializedName("setting")
    public C260130A1g _data;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScreenChatSettingGetResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final C260130A1g getData() {
        return this._data;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final C260130A1g get_data() {
        return this._data;
    }

    public final void setData(C260130A1g c260130A1g) {
        this._data = c260130A1g;
    }

    public final void set_data(C260130A1g c260130A1g) {
        this._data = c260130A1g;
    }

    public ScreenChatSettingGetResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A1i] */
    static {
        C21247917yk c21247917yk = new C21247917yk("setting", 1, new C21247617yh("webcast.api.privilege.ScreenChatSetting"), AFLambdaS301S0000000_5.get$arr$(410));
        meta_setting = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ScreenChatSettingGetResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.privilege.ScreenChatSettingGetResponse.Data");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ScreenChatSettingGetResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
