package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C267110ASc;
import X.C267120ASd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AutoMatchBanner__ProtoDecoder implements IProtoDecoder<C267120ASd> {
    public static final C267110ASc Companion;
    public static final InterfaceC21248117ym<C267120ASd> META;
    public static final InterfaceC21252217zR meta_button_text;
    public static final InterfaceC21252217zR meta_main_guide_text;
    public static final InterfaceC21252217zR meta_sub_guide_text;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267110ASc c267110ASc = new C267110ASc();
        Companion = c267110ASc;
        C21247917yk c21247917yk = new C21247917yk("main_guide_text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(718));
        meta_main_guide_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_guide_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(719));
        meta_sub_guide_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("button_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(717));
        meta_button_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AutoMatchBanner__ProtoDecoder$Companion$META$1 autoMatchBanner__ProtoDecoder$Companion$META$1 = new AutoMatchBanner__ProtoDecoder$Companion$META$1(c267110ASc);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.AutoMatchBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C267120ASd.class, c21247617yh, arrayList, autoMatchBanner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C267120ASd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267110ASc.LIZ(flexDataNode);
    }
}
