package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2468009f1;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightSelectGuestsResult;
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
public final class LinkRoomFightSelectGuestsResult extends FlexModelBase<ILinkRoomFightSelectGuestsResult> implements ILinkRoomFightSelectGuestsResult, InterfaceC2508409lX, C07WH {
    public static final C2468009f1 Companion = new Object() { // from class: X.09f1
    };
    public static final InterfaceC21248117ym<LinkRoomFightSelectGuestsResult> META;
    public static final InterfaceC21252217zR meta_duration_sec;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("toast")
    public String toast;

    @SerializedName("duration_sec")
    public long waitDurationSecond;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightSelectGuestsResult(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightSelectGuestsResult
    public String getToast() {
        return (String) getDataNode().get(meta_toast, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkRoomFightSelectGuestsResult
    public long getWaitDurationSecond() {
        return ((Long) getDataNode().get(meta_duration_sec, 0L)).longValue();
    }

    public void setToast(String str) {
        getDataNode().set(meta_toast, str);
    }

    public void setWaitDurationSecond(long j) {
        getDataNode().set(meta_duration_sec, Long.valueOf(j));
    }

    public LinkRoomFightSelectGuestsResult() {
        super(ILinkRoomFightSelectGuestsResult.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09f1] */
    static {
        C21247917yk c21247917yk = new C21247917yk("duration_sec", 1, C0A2Z.LIZJ, null);
        meta_duration_sec = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightSelectGuestsResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.SelectGuestsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkRoomFightSelectGuestsResult.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
