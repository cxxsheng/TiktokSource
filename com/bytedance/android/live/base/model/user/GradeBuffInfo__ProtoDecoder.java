package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C0ATF;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GradeBuffInfo__ProtoDecoder implements IProtoDecoder<GradeBuffInfo> {
    public static final C0ATF Companion;
    public static final InterfaceC21248117ym<GradeBuffInfo> META;
    public static final InterfaceC21252217zR meta_buff_badge;
    public static final InterfaceC21252217zR meta_buff_level;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0ATF c0atf = new C0ATF();
        Companion = c0atf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("buff_level", 1, c0a2z, null);
        meta_buff_level = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_time", 3, c0a2z, null);
        meta_end_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("status", 2, C260330A2a.LIZJ, null);
        meta_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("buff_badge", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(339));
        meta_buff_badge = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        GradeBuffInfo__ProtoDecoder$Companion$META$1 gradeBuffInfo__ProtoDecoder$Companion$META$1 = new GradeBuffInfo__ProtoDecoder$Companion$META$1(c0atf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GradeBuffInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GradeBuffInfo.class, c21247617yh, arrayList, arrayList2, gradeBuffInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GradeBuffInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ATF.LIZ(flexDataNode);
    }
}
