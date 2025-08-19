package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2523209nv;
import X.C260330A2a;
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
public final class DuoBattleConfigContent extends FlexModelBase<IDuoBattleConfigContent> implements IDuoBattleConfigContent, InterfaceC2508409lX, C07WH {
    public static final C2523209nv Companion = new C2523209nv();
    public static final InterfaceC21248117ym<DuoBattleConfigContent> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_score_type;

    @SerializedName("duration")
    public long duration;

    @SerializedName("score_type")
    public int scoreType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuoBattleConfigContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IDuoBattleConfigContent
    public long getDuration() {
        return ((Long) getDataNode().get(meta_duration, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IDuoBattleConfigContent
    public int getScoreType() {
        return ((Integer) getDataNode().get(meta_score_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IDuoBattleConfigContent
    public void setDuration(long j) {
        getDataNode().set(meta_duration, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IDuoBattleConfigContent
    public void setScoreType(int i) {
        getDataNode().set(meta_score_type, Integer.valueOf(i));
    }

    public DuoBattleConfigContent() {
        super(IDuoBattleConfigContent.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("duration", 1, C0A2Z.LIZJ, null);
        meta_duration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score_type", 2, C260330A2a.LIZJ, null);
        meta_score_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(DuoBattleConfigContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DuoBattleConfigContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(DuoBattleConfigContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
