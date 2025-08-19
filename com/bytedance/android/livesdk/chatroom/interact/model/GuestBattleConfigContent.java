package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2523309nw;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class GuestBattleConfigContent extends FlexModelBase<IGuestBattleConfigContent> implements IGuestBattleConfigContent, InterfaceC2508409lX, C07WH {
    public static final C2523309nw Companion = new Object() { // from class: X.09nw
    };
    public static final InterfaceC21248117ym<GuestBattleConfigContent> META;
    public static final InterfaceC21252217zR meta_is_anchor_involved;
    public static final InterfaceC21252217zR meta_last_battle_duration_by_anchor;
    public static final InterfaceC21252217zR meta_loser_num;
    public static final InterfaceC21252217zR meta_score_type;

    @SerializedName("is_anchor_involved")
    public long is_anchor_involved;

    @SerializedName("last_battle_duration_by_anchor")
    public long last_battle_duration_by_anchor;

    @SerializedName("loser_num")
    public long loserNum;

    @SerializedName("score_type")
    public int scoreType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuestBattleConfigContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public long getLast_battle_duration_by_anchor() {
        return ((Long) getDataNode().get(meta_last_battle_duration_by_anchor, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public long getLoserNum() {
        return ((Long) getDataNode().get(meta_loser_num, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public int getScoreType() {
        Long l = (Long) getDataNode().get(meta_score_type, 0L);
        return (l == null ? null : Integer.valueOf(l.intValue())).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public long is_anchor_involved() {
        Integer num = (Integer) getDataNode().get(meta_is_anchor_involved, Integer.valueOf((int) 0));
        return (num == null ? null : Long.valueOf(num.longValue())).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public void setLast_battle_duration_by_anchor(long j) {
        getDataNode().set(meta_last_battle_duration_by_anchor, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public void setLoserNum(long j) {
        getDataNode().set(meta_loser_num, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public void setScoreType(int i) {
        getDataNode().set(meta_score_type, Long.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.IGuestBattleConfigContent
    public void set_anchor_involved(long j) {
        getDataNode().set(meta_is_anchor_involved, Integer.valueOf((int) j));
    }

    public GuestBattleConfigContent() {
        super(IGuestBattleConfigContent.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattleUpdateSettingResponse{loserNum=");
        sb.append(getLoserNum());
        sb.append(", is_anchor_involved=");
        sb.append(is_anchor_involved());
        sb.append(", last_battle_duration_by_anchor=");
        sb.append(getLast_battle_duration_by_anchor());
        sb.append(", score_type=");
        sb.append(getScoreType());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09nw] */
    static {
        C21247917yk c21247917yk = new C21247917yk("is_anchor_involved", 1, C260330A2a.LIZJ, null);
        meta_is_anchor_involved = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("last_battle_duration_by_anchor", 2, c0a2z, null);
        meta_last_battle_duration_by_anchor = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("loser_num", 3, c0a2z, null);
        meta_loser_num = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("score_type", 4, c0a2z, null);
        meta_score_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GuestBattleConfigContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestBattleConfigContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GuestBattleConfigContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
