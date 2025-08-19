package com.bytedance.android.livesdk.chatroom.model;

import X.C1615510s26;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LuckyBoxTextMessageParams__ProtoDecoder implements IProtoDecoder<LuckyBoxTextMessageParams> {
    public static final C1615510s26 Companion;
    public static final InterfaceC21248117ym<LuckyBoxTextMessageParams> META;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540257420L;

    public static final Type meta_text$_anonymous_() {
        return C21247217yd.LIZJ(IText.class);
    }

    static {
        C1615510s26 c1615510s26 = new C1615510s26();
        Companion = c1615510s26;
        C21247917yk c21247917yk = new C21247917yk("text", 1, new C21247617yh("webcast.data.Text"), new AObjectS39S0000000_32(8));
        meta_text = c21247917yk;
        LuckyBoxTextMessageParams__ProtoDecoder$Companion$META$1 luckyBoxTextMessageParams__ProtoDecoder$Companion$META$1 = new LuckyBoxTextMessageParams__ProtoDecoder$Companion$META$1(c1615510s26);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LuckyBoxMessage.BottomCommentMsg");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(LuckyBoxTextMessageParams.class, c21247617yh, arrayList, arrayList2, luckyBoxTextMessageParams__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LuckyBoxTextMessageParams decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1615510s26.LIZ(flexDataNode);
    }
}
