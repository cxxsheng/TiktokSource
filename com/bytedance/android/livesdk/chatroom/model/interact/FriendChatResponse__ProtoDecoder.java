package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C0ASV;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FriendChatResponse__ProtoDecoder implements IProtoDecoder<FriendChatResponse> {
    public static final C0ASV Companion;
    public static final InterfaceC21248117ym<FriendChatResponse> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ASV c0asv = new C0ASV();
        Companion = c0asv;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_id", 2, c0a2z, null);
        meta_msg_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, C260390A2g.LIZJ, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(885));
        meta_user = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("display_text", 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(884));
        meta_display_text = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3};
        FriendChatResponse__ProtoDecoder$Companion$META$1 friendChatResponse__ProtoDecoder$Companion$META$1 = new FriendChatResponse__ProtoDecoder$Companion$META$1(c0asv);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.FriendChatResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(FriendChatResponse.class, c21247617yh, arrayList, friendChatResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FriendChatResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ASV.LIZ(flexDataNode);
    }
}
