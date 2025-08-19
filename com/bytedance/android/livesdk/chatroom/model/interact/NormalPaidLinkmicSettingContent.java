package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2572009vn;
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
public final class NormalPaidLinkmicSettingContent extends FlexModelBase<INormalPaidLinkmicSettingContent> implements INormalPaidLinkmicSettingContent, InterfaceC2508409lX, C07WH {
    public static final C2572009vn Companion = new C2572009vn();
    public static final InterfaceC21248117ym<NormalPaidLinkmicSettingContent> META;
    public static final InterfaceC21252217zR meta_limited_time;
    public static final InterfaceC21252217zR meta_paid_count;

    @SerializedName("limited_time")
    public long limitedTime;

    @SerializedName("paid_count")
    public long paidCount;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalPaidLinkmicSettingContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicSettingContent
    public long getLimitedTime() {
        return ((Long) getDataNode().get(meta_limited_time, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicSettingContent
    public long getPaidCount() {
        return ((Long) getDataNode().get(meta_paid_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicSettingContent
    public void setLimitedTime(long j) {
        getDataNode().set(meta_limited_time, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicSettingContent
    public void setPaidCount(long j) {
        getDataNode().set(meta_paid_count, Long.valueOf(j));
    }

    public NormalPaidLinkmicSettingContent() {
        super(INormalPaidLinkmicSettingContent.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("paid_count", 1, c0a2z, null);
        meta_paid_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("limited_time", 2, c0a2z, null);
        meta_limited_time = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NormalPaidLinkmicSettingContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.NormalPaidLinkmicSettingContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(NormalPaidLinkmicSettingContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
