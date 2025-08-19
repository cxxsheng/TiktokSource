package com.bytedance.android.livesdk.interactivity.api.expression;

import X.C0A2Z;
import X.C0AHT;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class ShowEmojiInfo__ProtoDecoder implements IProtoDecoder<ShowEmojiInfo> {
    public static final C0AHT Companion;
    public static final InterfaceC21248117ym<ShowEmojiInfo> META;
    public static final InterfaceC21252217zR meta_emoji_id;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHT c0aht = new C0AHT();
        Companion = c0aht;
        C21247917yk c21247917yk = new C21247917yk("emoji_id", 1, C0A2Z.LIZJ, null);
        meta_emoji_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
        meta_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1083));
        meta_image = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        ShowEmojiInfo__ProtoDecoder$Companion$META$1 showEmojiInfo__ProtoDecoder$Companion$META$1 = new ShowEmojiInfo__ProtoDecoder$Companion$META$1(c0aht);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.ShowEmojiInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ShowEmojiInfo.class, c21247617yh, arrayList, showEmojiInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShowEmojiInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHT.LIZ(flexDataNode);
    }
}
