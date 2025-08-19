package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C0ASL;
import X.C0ASM;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorPrecisionMatchSettings__ProtoDecoder implements IProtoDecoder<C0ASM> {
    public static final C0ASL Companion;
    public static final InterfaceC21248117ym<C0ASM> META;
    public static final InterfaceC21252217zR meta_accept_precision_match;
    public static final InterfaceC21252217zR meta_precision_match_frequency;
    public static final InterfaceC21252217zR meta_precision_match_prefer_gender;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASL c0asl = new C0ASL();
        Companion = c0asl;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("precision_match_prefer_gender", 2, c0a2z, null);
        meta_precision_match_prefer_gender = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("precision_match_frequency", 3, c0a2z, null);
        meta_precision_match_frequency = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("accept_precision_match", 1, C260360A2d.LIZJ, null);
        meta_accept_precision_match = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AnchorPrecisionMatchSettings__ProtoDecoder$Companion$META$1 anchorPrecisionMatchSettings__ProtoDecoder$Companion$META$1 = new AnchorPrecisionMatchSettings__ProtoDecoder$Companion$META$1(c0asl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PrecisionMatchSettings");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0ASM.class, c21247617yh, arrayList, anchorPrecisionMatchSettings__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ASM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASL.LIZ(flexDataNode);
    }
}
