package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto;

import X.C0A2Z;
import X.C0A98;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class ShowChatResponse__ProtoDecoder implements IProtoDecoder<ShowChatResponse> {
    public static final C0A98 Companion;
    public static final InterfaceC21248117ym<ShowChatResponse> META;
    public static final InterfaceC21252217zR meta_background_image;
    public static final InterfaceC21252217zR meta_color_value;
    public static final InterfaceC21252217zR meta_comment_role;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_effect_type;
    public static final InterfaceC21252217zR meta_fullscreen_text_color;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_landscape_area_common;
    public static final InterfaceC21252217zR meta_medal;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754560457749L;

    static {
        C0A98 c0a98 = new C0A98();
        Companion = c0a98;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_id", 2, c0a2z, null);
        meta_msg_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("landscape_area_common", 10, new C21247617yh("webcast.api.show.ShowChatResponse.LandscapeAreaCommon"), AFLambdaS301S0000000_5.get$arr$(991));
        meta_landscape_area_common = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("comment_role", 11, new C21247617yh("webcast.api.show.ShowChatResponse.CommentRoleConfig"), AFLambdaS301S0000000_5.get$arr$(989));
        meta_comment_role = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("medal", 12, new C21247617yh("webcast.data.CommentMedal"), AFLambdaS301S0000000_5.get$arr$(992));
        meta_medal = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("effect_type", 14, C260330A2a.LIZJ, null);
        meta_effect_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("color_value", 9, new C1607280rop(c260390A2g), null);
        meta_color_value = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("background_image", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(988));
        meta_background_image = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("fullscreen_text_color", 8, c260390A2g, null);
        meta_fullscreen_text_color = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(993));
        meta_user = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("display_text", 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(990));
        meta_display_text = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk3, c21247917yk10, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk7, c21247917yk8, c21247917yk5, c21247917yk11, c21247917yk12, c21247917yk4};
        ShowChatResponse__ProtoDecoder$Companion$META$1 showChatResponse__ProtoDecoder$Companion$META$1 = new ShowChatResponse__ProtoDecoder$Companion$META$1(c0a98);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.ShowChatResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(ShowChatResponse.class, c21247617yh, arrayList, showChatResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShowChatResponse decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A98.LIZ(flexDataNode);
    }
}
