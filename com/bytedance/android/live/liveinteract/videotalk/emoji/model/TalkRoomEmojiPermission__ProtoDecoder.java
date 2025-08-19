package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0AOB;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TalkRoomEmojiPermission__ProtoDecoder implements IProtoDecoder<TalkRoomEmojiPermission> {
    public static final C0AOB Companion;
    public static final InterfaceC21248117ym<TalkRoomEmojiPermission> META;
    public static final InterfaceC21252217zR meta_bottom_text;
    public static final InterfaceC21252217zR meta_has_permission;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_toast_without_permission;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AOB c0aob = new C0AOB();
        Companion = c0aob;
        C21247917yk c21247917yk = new C21247917yk("has_permission", 1, C260360A2d.LIZJ, null);
        meta_has_permission = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("toast_without_permission", 2, c260390A2g, null);
        meta_toast_without_permission = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bottom_text", 3, c260390A2g, null);
        meta_bottom_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema", 4, c260390A2g, null);
        meta_schema = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        TalkRoomEmojiPermission__ProtoDecoder$Companion$META$1 talkRoomEmojiPermission__ProtoDecoder$Companion$META$1 = new TalkRoomEmojiPermission__ProtoDecoder$Companion$META$1(c0aob);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EmojiPermission");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(TalkRoomEmojiPermission.class, c21247617yh, arrayList, talkRoomEmojiPermission__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TalkRoomEmojiPermission decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOB.LIZ(flexDataNode);
    }
}
