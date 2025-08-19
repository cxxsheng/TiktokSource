package com.bytedance.android.livesdk.interactivity.api.expression;

import X.C0A2Z;
import X.C0AHU;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShowEmojiListResponse__ProtoDecoder implements IProtoDecoder<ShowEmojiListResponse> {
    public static final C0AHU Companion;
    public static final InterfaceC21248117ym<ShowEmojiListResponse> META;
    public static final InterfaceC21252217zR meta_default_emoji_expire;
    public static final InterfaceC21252217zR meta_default_emojis;
    public static final InterfaceC21252217zR meta_season_emojis;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C0AHU c0ahu = new C0AHU();
        Companion = c0ahu;
        C21247917yk c21247917yk = new C21247917yk("season_emojis", 2, new C1607280rop(new C21247617yh("webcast.api.show.ShowEmojiInfo")), AFLambdaS301S0000000_5.get$arr$(1085));
        meta_season_emojis = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("default_emojis", 1, new C1607280rop(new C21247617yh("webcast.api.show.ShowEmojiInfo")), AFLambdaS301S0000000_5.get$arr$(1084));
        meta_default_emojis = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("default_emoji_expire", 3, C0A2Z.LIZJ, null);
        meta_default_emoji_expire = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        ShowEmojiListResponse__ProtoDecoder$Companion$META$1 showEmojiListResponse__ProtoDecoder$Companion$META$1 = new ShowEmojiListResponse__ProtoDecoder$Companion$META$1(c0ahu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.ShowEmojiListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ShowEmojiListResponse.class, c21247617yh, arrayList, showEmojiListResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShowEmojiListResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHU.LIZ(flexDataNode);
    }
}
