package com.bytedance.android.live.core.model.profit;

import X.C21233517wQ;
import X.C21233617wR;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DSLimitCalmPeriod__ProtoDecoder implements IProtoDecoder<C21233617wR> {
    public static final C21233517wQ Companion;
    public static final InterfaceC21248117ym<C21233617wR> META;
    public static final InterfaceC21252217zR meta_left_time_second;
    public static final InterfaceC21252217zR meta_need_face_recognition;
    public static final InterfaceC21252217zR meta_popup_text;
    public static final InterfaceC21252217zR meta_two_elements_verified;
    public static final InterfaceC21252217zR meta_verify_type;
    public final long __Kcp__timeStamp = 1754540257420L;

    static {
        C21233517wQ c21233517wQ = new C21233517wQ();
        Companion = c21233517wQ;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("left_time_second", 1, c260330A2a, null);
        meta_left_time_second = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("popup_text", 2, C260390A2g.LIZJ, null);
        meta_popup_text = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("need_face_recognition", 3, c260360A2d, null);
        meta_need_face_recognition = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("two_elements_verified", 4, c260360A2d, null);
        meta_two_elements_verified = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("verify_type", 5, c260330A2a, null);
        meta_verify_type = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk4, c21247917yk2, c21247917yk3};
        DSLimitCalmPeriod__ProtoDecoder$Companion$META$1 dSLimitCalmPeriod__ProtoDecoder$Companion$META$1 = new DSLimitCalmPeriod__ProtoDecoder$Companion$META$1(c21233517wQ);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DSLimitCalmPeriod");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C21233617wR.class, c21247617yh, arrayList, dSLimitCalmPeriod__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21233617wR decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21233517wQ.LIZ(flexDataNode);
    }
}
