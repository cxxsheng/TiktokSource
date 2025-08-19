package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0A2Z;
import X.C0AQ1;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorLinkUser__ProtoDecoder implements IProtoDecoder<AnchorLinkUser> {
    public static final C0AQ1 Companion;
    public static final InterfaceC21248117ym<AnchorLinkUser> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_is_background;
    public static final InterfaceC21252217zR meta_k_song_uid;
    public static final InterfaceC21252217zR meta_link_status;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_linker_id;
    public static final InterfaceC21252217zR meta_linkmic_id;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_linkmic_unique_id;
    public static final InterfaceC21252217zR meta_mc_status;
    public static final InterfaceC21252217zR meta_mic_pos_tag_info;
    public static final InterfaceC21252217zR meta_modify_time;
    public static final InterfaceC21252217zR meta_role_type;
    public static final InterfaceC21252217zR meta_silence_status;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_user_position;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AQ1 c0aq1 = new C0AQ1();
        Companion = c0aq1;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("mc_status", 12, c0a2z, null);
        meta_mc_status = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("silence_status", 7, c260330A2a, null);
        meta_silence_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("k_song_uid", 18, c0a2z, null);
        meta_k_song_uid = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linker_id", 9, c0a2z, null);
        meta_linker_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_CONTENT, 11, new C21247617yh("webcast.data.ListUser.Content"), AFLambdaS301S0000000_5.get$arr$(587));
        meta_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user_position", 6, c260330A2a, null);
        meta_user_position = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("link_status", 4, c260330A2a, null);
        meta_link_status = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("linkmic_unique_id", 17, c260390A2g, null);
        meta_linkmic_unique_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("linkmic_id_str", 3, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("mic_pos_tag_info", 15, new C21247617yh("webcast.data.MicPosTagInfo"), AFLambdaS301S0000000_5.get$arr$(588));
        meta_mic_pos_tag_info = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(589));
        meta_user = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk(MiPushMessage.KEY_EXTRA, CameraPositionSearchWaitTime.DEFAULT, c260390A2g, null);
        meta_extra = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("role_type", 10, c260330A2a, null);
        meta_role_type = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("is_background", 13, c0a2z, null);
        meta_is_background = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("modify_time", 8, c0a2z, null);
        meta_modify_time = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("link_type", 5, c260330A2a, null);
        meta_link_type = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("linkmic_id", 2, c0a2z, null);
        meta_linkmic_id = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk14, c21247917yk13, c21247917yk3, c21247917yk15, c21247917yk6, c21247917yk7, c21247917yk8, c21247917yk, c21247917yk5, c21247917yk9, c21247917yk16, c21247917yk4, c21247917yk17, c21247917yk2, c21247917yk12, c21247917yk11};
        AnchorLinkUser__ProtoDecoder$Companion$META$1 anchorLinkUser__ProtoDecoder$Companion$META$1 = new AnchorLinkUser__ProtoDecoder$Companion$META$1(c0aq1);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        META = new C21247817yj(AnchorLinkUser.class, c21247617yh, arrayList, arrayList2, anchorLinkUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorLinkUser decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQ1.LIZ(flexDataNode);
    }
}
