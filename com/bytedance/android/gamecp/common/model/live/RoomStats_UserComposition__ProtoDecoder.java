package com.bytedance.android.gamecp.common.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384281IFb;
import X.C2384291IFc;
import X.C260370A2e;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class RoomStats_UserComposition__ProtoDecoder implements IProtoDecoder<C2384291IFc> {
    public static final C2384281IFb Companion;
    public static final InterfaceC21248117ym<C2384291IFc> META;
    public static final InterfaceC21252217zR meta_city;
    public static final InterfaceC21252217zR meta_my_follow;
    public static final InterfaceC21252217zR meta_other;
    public static final InterfaceC21252217zR meta_video_detail;
    public final long __Kcp__timeStamp = 1754645375772L;

    static {
        C2384281IFb c2384281IFb = new C2384281IFb();
        Companion = c2384281IFb;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("city", 1, c260370A2e, null);
        meta_city = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("my_follow", 3, c260370A2e, null);
        meta_my_follow = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("video_detail", 2, c260370A2e, null);
        meta_video_detail = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("other", 4, c260370A2e, null);
        meta_other = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        RoomStats_UserComposition__ProtoDecoder$Companion$META$1 roomStats_UserComposition__ProtoDecoder$Companion$META$1 = new RoomStats_UserComposition__ProtoDecoder$Companion$META$1(c2384281IFb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomStats.UserCountComposition");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2384291IFc.class, c21247617yh, arrayList, roomStats_UserComposition__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2384291IFc decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384281IFb.LIZ(flexDataNode);
    }
}
