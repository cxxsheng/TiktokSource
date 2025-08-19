package com.bytedance.android.live.liveinteract.linkpanel.model;

import X.C07WH;
import X.C0A0S;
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
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.livesdk.multilink.base.model.IInteractiveScreenCastCloseResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class InteractiveScreenCastCloseResponse extends FlexModelBase<IInteractiveScreenCastCloseResponse> implements IInteractiveScreenCastCloseResponse, InterfaceC2508409lX, C07WH {
    public static final C0A0S Companion = new Object() { // from class: X.0A0S
    };
    public static final InterfaceC21248117ym<InteractiveScreenCastCloseResponse> META;
    public static final InterfaceC21252217zR meta_live_core_ext_info;
    public static final InterfaceC21252217zR meta_rtc_ext_info;
    public static final InterfaceC21252217zR meta_screen_cast_info;
    public static final InterfaceC21252217zR meta_target_ui_layout;

    @SerializedName("screen_cast_info")
    public ILinkScreenCastInfo castInfo;
    public NullableCachedModelProperty<ILinkScreenCastInfo> castInfoDelegate;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("target_ui_layout")
    public long targetUiLayout;

    @Override // com.bytedance.android.livesdk.multilink.base.model.IInteractiveScreenCastCloseResponse
    public ILinkScreenCastInfo getCastInfo() {
        return this.castInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IInteractiveScreenCastCloseResponse
    public String getLiveCoreExtInfo() {
        return (String) getDataNode().get(meta_live_core_ext_info, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IInteractiveScreenCastCloseResponse
    public String getRtcExtInfo() {
        return (String) getDataNode().get(meta_rtc_ext_info, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IInteractiveScreenCastCloseResponse
    public long getTargetUiLayout() {
        return ((Long) getDataNode().get(meta_target_ui_layout, 0L)).longValue();
    }

    public void setCastInfo(ILinkScreenCastInfo iLinkScreenCastInfo) {
        this.castInfoDelegate.setValue(iLinkScreenCastInfo);
    }

    public void setLiveCoreExtInfo(String str) {
        getDataNode().set(meta_live_core_ext_info, str);
    }

    public void setRtcExtInfo(String str) {
        getDataNode().set(meta_rtc_ext_info, str);
    }

    public void setTargetUiLayout(long j) {
        getDataNode().set(meta_target_ui_layout, Long.valueOf(j));
    }

    public InteractiveScreenCastCloseResponse() {
        super(IInteractiveScreenCastCloseResponse.class);
        this.castInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_screen_cast_info, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A0S] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rtc_ext_info", 2, c260390A2g, null);
        meta_rtc_ext_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("live_core_ext_info", 3, c260390A2g, null);
        meta_live_core_ext_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("target_ui_layout", 4, C0A2Z.LIZJ, null);
        meta_target_ui_layout = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("screen_cast_info", 1, new C21247617yh("webcast.data.InteractiveScreenCastInfo"), AFLambdaS301S0000000_5.get$arr$(584));
        meta_screen_cast_info = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractiveScreenCastCloseResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.InteractiveScreenCastCloseResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(InteractiveScreenCastCloseResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractiveScreenCastCloseResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.castInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_screen_cast_info, null);
        getDataNode().initWith(reader, META);
    }
}
