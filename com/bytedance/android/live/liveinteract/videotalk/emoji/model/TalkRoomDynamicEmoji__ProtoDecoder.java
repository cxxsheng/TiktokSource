package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0A2Z;
import X.C0AK8;
import X.C0APT;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TalkRoomDynamicEmoji__ProtoDecoder implements IProtoDecoder<TalkRoomDynamicEmoji> {
    public static final C0APT Companion;
    public static final InterfaceC21248117ym<TalkRoomDynamicEmoji> META;
    public static final InterfaceC21252217zR meta_animation_duration_ms;
    public static final InterfaceC21252217zR meta_avatar_resource;
    public static final InterfaceC21252217zR meta_category_type;
    public static final InterfaceC21252217zR meta_customized_random_resource;
    public static final InterfaceC21252217zR meta_disable;
    public static final InterfaceC21252217zR meta_emoji_dynamic_image;
    public static final InterfaceC21252217zR meta_emoji_id;
    public static final InterfaceC21252217zR meta_emoji_image;
    public static final InterfaceC21252217zR meta_emoji_label;
    public static final InterfaceC21252217zR meta_emoji_name;
    public static final InterfaceC21252217zR meta_emoji_result_duration_ms;
    public static final InterfaceC21252217zR meta_emoji_sound;
    public static final InterfaceC21252217zR meta_emoji_status;
    public static final InterfaceC21252217zR meta_emoji_tag;
    public static final InterfaceC21252217zR meta_interact_resource;
    public static final InterfaceC21252217zR meta_is_random;
    public static final InterfaceC21252217zR meta_need_reverse;
    public static final InterfaceC21252217zR meta_permission;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_emoji_dynamic_image$_anonymous_$3() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_emoji_image$_anonymous_$5() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_avatar_resource$_anonymous_$1() {
        TalkRoomDigitAvatarEmoji__ProtoDecoder.Companion.getClass();
        return TalkRoomDigitAvatarEmoji__ProtoDecoder.META;
    }

    public static final Type meta_customized_random_resource$_anonymous_$4() {
        EmojiCustomizedRandomResource.Companion.getClass();
        return C0AK8.LJ;
    }

    public static final Type meta_emoji_tag$_anonymous_() {
        EmojiTag__ProtoDecoder.Companion.getClass();
        return EmojiTag__ProtoDecoder.META;
    }

    public static final Type meta_interact_resource$_anonymous_$0() {
        TalkRoomInteractEmoji__ProtoDecoder.Companion.getClass();
        return TalkRoomInteractEmoji__ProtoDecoder.META;
    }

    public static final Type meta_permission$_anonymous_$2() {
        TalkRoomEmojiPermission__ProtoDecoder.Companion.getClass();
        return TalkRoomEmojiPermission__ProtoDecoder.META;
    }

    static {
        C0APT c0apt = new C0APT();
        Companion = c0apt;
        C21247917yk c21247917yk = new C21247917yk("emoji_tag", 15, new C21247617yh("webcast.data.EmojiTag"), new AObjectS15S0000000_5(938));
        meta_emoji_tag = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("emoji_status", 16, c260330A2a, null);
        meta_emoji_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("interact_resource", 11, new C21247617yh("webcast.data.EmojiInteractResource"), new AObjectS15S0000000_5(939));
        meta_interact_resource = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("is_random", 2, c260360A2d, null);
        meta_is_random = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("avatar_resource", 13, new C21247617yh("webcast.data.EmojiAvatarResource"), new AObjectS15S0000000_5(940));
        meta_avatar_resource = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("need_reverse", 14, c260360A2d, null);
        meta_need_reverse = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("permission", 9, new C21247617yh("webcast.data.EmojiPermission"), new AObjectS15S0000000_5(941));
        meta_permission = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("emoji_dynamic_image", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(942));
        meta_emoji_dynamic_image = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("customized_random_resource", 20, new C21247617yh("webcast.data.EmojiCustomizedRandomResource"), new AObjectS15S0000000_5(943));
        meta_customized_random_resource = c21247917yk9;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("emoji_label", 18, c260390A2g, null);
        meta_emoji_label = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("emoji_image", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(944));
        meta_emoji_image = c21247917yk11;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk12 = new C21247917yk("emoji_id", 1, c0a2z, null);
        meta_emoji_id = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("emoji_name", 5, c260390A2g, null);
        meta_emoji_name = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("animation_duration_ms", 6, c0a2z, null);
        meta_animation_duration_ms = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("emoji_result_duration_ms", 7, c0a2z, null);
        meta_emoji_result_duration_ms = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("type", 8, c260330A2a, null);
        meta_type = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("category_type", 12, c260330A2a, null);
        meta_category_type = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("emoji_sound", 10, c260390A2g, null);
        meta_emoji_sound = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("disable", 19, c260360A2d, null);
        meta_disable = c21247917yk19;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk14, c21247917yk4, c21247917yk15, c21247917yk, c21247917yk10, c21247917yk17, c21247917yk7, c21247917yk13, c21247917yk16, c21247917yk18, c21247917yk8, c21247917yk11, c21247917yk2, c21247917yk19, c21247917yk9, c21247917yk12, c21247917yk5, c21247917yk6};
        TalkRoomDynamicEmoji__ProtoDecoder$Companion$META$1 talkRoomDynamicEmoji__ProtoDecoder$Companion$META$1 = new TalkRoomDynamicEmoji__ProtoDecoder$Companion$META$1(c0apt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicAudienceEmoji");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        META = new C21247817yj(TalkRoomDynamicEmoji.class, c21247617yh, arrayList, arrayList2, talkRoomDynamicEmoji__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TalkRoomDynamicEmoji decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0APT.LIZ(flexDataNode);
    }
}
