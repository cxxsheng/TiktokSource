package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C1644700snB;
import X.C1644710snC;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftComboInfo__ProtoDecoder implements IProtoDecoder<C1644710snC> {
    public static final C1644700snB Companion;
    public static final InterfaceC21248117ym<C1644710snC> META;
    public static final InterfaceC21252217zR meta_combo_count;
    public static final InterfaceC21252217zR meta_combo_effect_img;
    public final long __Kcp__timeStamp = 1754540382548L;

    public static final Type meta_combo_effect_img$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C1644700snB c1644700snB = new C1644700snB();
        Companion = c1644700snB;
        C21247917yk c21247917yk = new C21247917yk("combo_count", 1, C260330A2a.LIZJ, null);
        meta_combo_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("combo_effect_img", 2, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(52));
        meta_combo_effect_img = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        GiftComboInfo__ProtoDecoder$Companion$META$1 giftComboInfo__ProtoDecoder$Companion$META$1 = new GiftComboInfo__ProtoDecoder$Companion$META$1(c1644700snB);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.GiftComboInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1644710snC.class, c21247617yh, arrayList, giftComboInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1644710snC decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1644700snB.LIZ(flexDataNode);
    }
}
