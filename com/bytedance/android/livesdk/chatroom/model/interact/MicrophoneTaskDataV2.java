package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C09YA;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.MicrophoneTaskDataV2")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class MicrophoneTaskDataV2 extends FlexModelBase<IMicrophoneTaskDataV2> implements IMicrophoneTaskDataV2, InterfaceC2508409lX, C07WH {
    public static final C09YA Companion = new C09YA();
    public static final InterfaceC21248117ym<MicrophoneTaskDataV2> META;
    public static final InterfaceC21252217zR meta_current_score;
    public static final InterfaceC21252217zR meta_need_score_to_next;
    public static final InterfaceC21252217zR meta_order_sing_stage;

    @SerializedName("current_score")
    public long currentScore;

    @SerializedName("need_score_to_next")
    public long needScoreToNext;

    @SerializedName("order_sing_stage")
    public int orderSingStage;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MicrophoneTaskDataV2(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMicrophoneTaskDataV2
    public long getCurrentScore() {
        return ((Long) getDataNode().get(meta_current_score, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMicrophoneTaskDataV2
    public long getNeedScoreToNext() {
        return ((Long) getDataNode().get(meta_need_score_to_next, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IMicrophoneTaskDataV2
    public int getOrderSingStage() {
        return ((Integer) getDataNode().get(meta_order_sing_stage, 0)).intValue();
    }

    public void setCurrentScore(long j) {
        getDataNode().set(meta_current_score, Long.valueOf(j));
    }

    public void setNeedScoreToNext(long j) {
        getDataNode().set(meta_need_score_to_next, Long.valueOf(j));
    }

    public void setOrderSingStage(int i) {
        getDataNode().set(meta_order_sing_stage, Integer.valueOf(i));
    }

    public MicrophoneTaskDataV2() {
        super(IMicrophoneTaskDataV2.class);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("current_score", 1, c0a2z, null);
        meta_current_score = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("need_score_to_next", 2, c0a2z, null);
        meta_need_score_to_next = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("order_sing_stage", 3, C260330A2a.LIZJ, null);
        meta_order_sing_stage = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MicrophoneTaskDataV2.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MicrophoneTaskDataV2");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(MicrophoneTaskDataV2.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
