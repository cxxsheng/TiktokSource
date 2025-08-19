package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0AP9;
import X.C0APA;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattleRecordsResponse__ProtoDecoder implements IProtoDecoder<C0APA> {
    public static final C0AP9 Companion;
    public static final InterfaceC21248117ym<C0APA> META;
    public static final InterfaceC21252217zR meta_consecutive_record;
    public static final InterfaceC21252217zR meta_no_record_tip;
    public static final InterfaceC21252217zR meta_records;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0AP9 c0ap9 = new C0AP9();
        Companion = c0ap9;
        C21247917yk c21247917yk = new C21247917yk("consecutive_record", 1, new C21247617yh("webcast.data.BattleConsecutiveRecordInfo"), AFLambdaS301S0000000_5.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W));
        meta_consecutive_record = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("no_record_tip", 3, C260390A2g.LIZJ, null);
        meta_no_record_tip = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("records", 2, new C1607280rop(new C21247617yh("webcast.api.battle.RecordResponse.BattleRecord")), AFLambdaS301S0000000_5.get$arr$(721));
        meta_records = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        BattleRecordsResponse__ProtoDecoder$Companion$META$1 battleRecordsResponse__ProtoDecoder$Companion$META$1 = new BattleRecordsResponse__ProtoDecoder$Companion$META$1(c0ap9);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RecordResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0APA.class, c21247617yh, arrayList, battleRecordsResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0APA decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AP9.LIZ(flexDataNode);
    }
}
