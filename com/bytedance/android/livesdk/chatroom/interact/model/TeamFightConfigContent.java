package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2511209lz;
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
public final class TeamFightConfigContent extends FlexModelBase<ITeamFightConfigContent> implements ITeamFightConfigContent, InterfaceC2508409lX, C07WH {
    public static final C2511209lz Companion = new C2511209lz();
    public static final InterfaceC21248117ym<TeamFightConfigContent> META;
    public static final InterfaceC21252217zR meta_last_fight_duration_by_anchor;

    @SerializedName("last_fight_duration_by_anchor")
    public long last_fight_duration_by_anchor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TeamFightConfigContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ITeamFightConfigContent
    public long getLast_fight_duration_by_anchor() {
        return ((Long) getDataNode().get(meta_last_fight_duration_by_anchor, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.interact.model.ITeamFightConfigContent
    public void setLast_fight_duration_by_anchor(long j) {
        getDataNode().set(meta_last_fight_duration_by_anchor, Long.valueOf(j));
    }

    public TeamFightConfigContent() {
        super(ITeamFightConfigContent.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("last_fight_duration_by_anchor", 1, C0A2Z.LIZJ, null);
        meta_last_fight_duration_by_anchor = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamFightConfigContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TeamFightConfigContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(TeamFightConfigContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
