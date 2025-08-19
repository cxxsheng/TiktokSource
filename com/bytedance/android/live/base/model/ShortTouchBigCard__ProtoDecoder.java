package com.bytedance.android.live.base.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266330APc;
import X.C266340APd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTouchBigCard__ProtoDecoder implements IProtoDecoder<C266340APd> {
    public static final C266330APc Companion;
    public static final InterfaceC21248117ym<C266340APd> META;
    public static final InterfaceC21252217zR meta_big_card_url;
    public static final InterfaceC21252217zR meta_container_type;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266330APc c266330APc = new C266330APc();
        Companion = c266330APc;
        C21247917yk c21247917yk = new C21247917yk("big_card_url", 1, C260390A2g.LIZJ, null);
        meta_big_card_url = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("height", 4, c260330A2a, null);
        meta_height = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("container_type", 2, c260330A2a, null);
        meta_container_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("duration", 5, c260330A2a, null);
        meta_duration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("width", 3, c260330A2a, null);
        meta_width = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk2};
        ShortTouchBigCard__ProtoDecoder$Companion$META$1 shortTouchBigCard__ProtoDecoder$Companion$META$1 = new ShortTouchBigCard__ProtoDecoder$Companion$META$1(c266330APc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShortTouchBigCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C266340APd.class, c21247617yh, arrayList, shortTouchBigCard__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266340APd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266330APc.LIZ(flexDataNode);
    }
}
