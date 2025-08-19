package com.bytedance.android.live.base.model.gift;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C266190AOo;
import X.C266200AOp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ExhibitionGiftItem__ProtoDecoder implements IProtoDecoder<C266200AOp> {
    public static final C266190AOo Companion;
    public static final InterfaceC21248117ym<C266200AOp> META;
    public static final InterfaceC21252217zR meta_advanced_task;
    public static final InterfaceC21252217zR meta_gift;
    public static final InterfaceC21252217zR meta_is_lighted;
    public static final InterfaceC21252217zR meta_lighted_threshold;
    public static final InterfaceC21252217zR meta_naming_user;
    public static final InterfaceC21252217zR meta_received_count;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266190AOo c266190AOo = new C266190AOo();
        Companion = c266190AOo;
        C21247917yk c21247917yk = new C21247917yk("gift", 1, new C21247617yh("webcast.api.gift.ExhibitionGiftStruct"), AFLambdaS301S0000000_5.get$arr$(222));
        meta_gift = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("lighted_threshold", 2, c0a2z, null);
        meta_lighted_threshold = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("received_count", 3, c0a2z, null);
        meta_received_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_lighted", 4, C260360A2d.LIZJ, null);
        meta_is_lighted = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("naming_user", 5, new C21247617yh("webcast.api.gift.ExhibitionUser"), AFLambdaS301S0000000_5.get$arr$(223));
        meta_naming_user = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("advanced_task", 6, new C21247617yh("webcast.api.gift.ExhibitionAdvancedTask"), AFLambdaS301S0000000_5.get$arr$(221));
        meta_advanced_task = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk6};
        ExhibitionGiftItem__ProtoDecoder$Companion$META$1 exhibitionGiftItem__ProtoDecoder$Companion$META$1 = new ExhibitionGiftItem__ProtoDecoder$Companion$META$1(c266190AOo);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.ExhibitionGiftItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C266200AOp.class, c21247617yh, arrayList, exhibitionGiftItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266200AOp decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266190AOo.LIZ(flexDataNode);
    }
}
