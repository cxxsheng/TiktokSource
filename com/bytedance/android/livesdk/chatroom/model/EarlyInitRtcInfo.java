package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import X.C0AAM;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkmicMediaInfoBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.EarlyInitRtcEnginelData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class EarlyInitRtcInfo extends FlexModelBase<IEarlyInitRtcInfo> implements IEarlyInitRtcInfo, InterfaceC2508409lX, C07WH {
    public static final C0AAM Companion = new Object() { // from class: X.0AAM
    };
    public static final InterfaceC21248117ym<EarlyInitRtcInfo> META;
    public static final InterfaceC21252217zR meta_is_in_waiting;
    public static final InterfaceC21252217zR meta_media_info;
    public static final InterfaceC21252217zR meta_oner_appid;

    @SerializedName("is_in_waiting")
    public boolean isInWaiting;

    @SerializedName("media_info")
    public ILinkmicMediaInfoBridge mediaInfo;
    public NullableCachedModelProperty<ILinkmicMediaInfoBridge> mediaInfoDelegate;

    @SerializedName("oner_appid")
    public String rtcAppId;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo
    public ILinkmicMediaInfoBridge getMediaInfo() {
        return this.mediaInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo
    public String getRtcAppId() {
        return (String) getDataNode().get(meta_oner_appid, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo
    public boolean isInWaiting() {
        return ((Boolean) getDataNode().get(meta_is_in_waiting, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo
    public void setInWaiting(boolean z) {
        getDataNode().set(meta_is_in_waiting, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo
    public void setMediaInfo(ILinkmicMediaInfoBridge iLinkmicMediaInfoBridge) {
        this.mediaInfoDelegate.setValue(iLinkmicMediaInfoBridge);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IEarlyInitRtcInfo
    public void setRtcAppId(String str) {
        getDataNode().set(meta_oner_appid, str);
    }

    public EarlyInitRtcInfo() {
        super(IEarlyInitRtcInfo.class);
        this.mediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_media_info, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isWaiting ");
        sb.append(isInWaiting());
        sb.append(" mediaInfo ");
        sb.append(getMediaInfo());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0AAM] */
    static {
        C21247917yk c21247917yk = new C21247917yk("is_in_waiting", 1, C260360A2d.LIZJ, null);
        meta_is_in_waiting = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("media_info", 2, new C21247617yh("webcast.data.LinkmicMediaInfo"), AFLambdaS301S0000000_5.get$arr$(789));
        meta_media_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("oner_appid", 3, C260390A2g.LIZJ, null);
        meta_oner_appid = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EarlyInitRtcInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EarlyInitRtcEnginelData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(EarlyInitRtcInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EarlyInitRtcInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.mediaInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_media_info, null);
        getDataNode().initWith(reader, META);
    }
}
