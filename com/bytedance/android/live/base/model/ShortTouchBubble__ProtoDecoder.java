package com.bytedance.android.live.base.model;

import X.C0ALC;
import X.C0ALD;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShortTouchBubble__ProtoDecoder implements IProtoDecoder<C0ALD> {
    public static final C0ALC Companion;
    public static final InterfaceC21248117ym<C0ALD> META;
    public static final InterfaceC21252217zR meta_bubble_id;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_strategy;
    public static final InterfaceC21252217zR meta_ui_model;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_ui_model$_anonymous_() {
        TextViewModel__ProtoDecoder.Companion.getClass();
        return TextViewModel__ProtoDecoder.META;
    }

    static {
        C0ALC c0alc = new C0ALC();
        Companion = c0alc;
        C21247917yk c21247917yk = new C21247917yk("bubble_id", 1, C260390A2g.LIZJ, null);
        meta_bubble_id = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("strategy", 3, c260330A2a, null);
        meta_strategy = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 4, c260330A2a, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ui_model", 2, new C21247617yh("webcast.data.TextViewModel"), new AObjectS15S0000000_5(11));
        meta_ui_model = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk4, c21247917yk2};
        ShortTouchBubble__ProtoDecoder$Companion$META$1 shortTouchBubble__ProtoDecoder$Companion$META$1 = new ShortTouchBubble__ProtoDecoder$Companion$META$1(c0alc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShortTouchBubble");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0ALD.class, c21247617yh, arrayList, shortTouchBubble__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ALD decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALC.LIZ(flexDataNode);
    }
}
