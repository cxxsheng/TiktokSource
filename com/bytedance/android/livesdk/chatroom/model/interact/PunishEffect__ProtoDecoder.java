package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0AR1;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PunishEffect__ProtoDecoder implements IProtoDecoder<PunishEffect> {
    public static final C0AR1 Companion;
    public static final InterfaceC21248117ym<PunishEffect> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_effect_id;
    public static final InterfaceC21252217zR meta_effect_image;
    public static final InterfaceC21252217zR meta_effect_name;
    public static final InterfaceC21252217zR meta_lowest_score;
    public static final InterfaceC21252217zR meta_need_medicine_count;
    public static final InterfaceC21252217zR meta_usable;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AR1 c0ar1 = new C0AR1();
        Companion = c0ar1;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("effect_id", 1, c0a2z, null);
        meta_effect_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("effect_name", 2, C260390A2g.LIZJ, null);
        meta_effect_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("effect_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(961));
        meta_effect_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("lowest_score", 4, c0a2z, null);
        meta_lowest_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("duration", 5, c0a2z, null);
        meta_duration = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("need_medicine_count", 6, c0a2z, null);
        meta_need_medicine_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("usable", 7, C260360A2d.LIZJ, null);
        meta_usable = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        PunishEffect__ProtoDecoder$Companion$META$1 punishEffect__ProtoDecoder$Companion$META$1 = new PunishEffect__ProtoDecoder$Companion$META$1(c0ar1);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PunishEffect");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(PunishEffect.class, c21247617yh, arrayList, punishEffect__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PunishEffect decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AR1.LIZ(flexDataNode);
    }
}
