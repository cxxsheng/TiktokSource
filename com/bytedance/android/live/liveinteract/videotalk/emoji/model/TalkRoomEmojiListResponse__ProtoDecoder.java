package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C265330ALg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TalkRoomEmojiListResponse__ProtoDecoder implements IProtoDecoder<TalkRoomEmojiListResponse> {
    public static final C265330ALg Companion;
    public static final InterfaceC21248117ym<TalkRoomEmojiListResponse> META;
    public static final InterfaceC21252217zR meta_emoji;
    public static final InterfaceC21252217zR meta_millisecond_level_time_control;
    public static final InterfaceC21252217zR meta_time_control_text;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265330ALg c265330ALg = new C265330ALg();
        Companion = c265330ALg;
        C21247917yk c21247917yk = new C21247917yk("emoji", 1, new C1607280rop(new C21247617yh("webcast.data.LinkmicAudienceEmoji")), AFLambdaS301S0000000_5.get$arr$(656));
        meta_emoji = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("millisecond_level_time_control", 2, C0A2Z.LIZJ, null);
        meta_millisecond_level_time_control = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("time_control_text", 3, C260390A2g.LIZJ, null);
        meta_time_control_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        TalkRoomEmojiListResponse__ProtoDecoder$Companion$META$1 talkRoomEmojiListResponse__ProtoDecoder$Companion$META$1 = new TalkRoomEmojiListResponse__ProtoDecoder$Companion$META$1(c265330ALg);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.ListEmojisResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(TalkRoomEmojiListResponse.class, c21247617yh, arrayList, arrayList2, talkRoomEmojiListResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TalkRoomEmojiListResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265330ALg.LIZ(flexDataNode);
    }
}
