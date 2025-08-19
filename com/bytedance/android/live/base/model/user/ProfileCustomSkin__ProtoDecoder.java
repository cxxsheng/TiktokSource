package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C956820ath;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileCustomSkin__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin> {
    public static final C956820ath Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin> META;
    public static final InterfaceC21252217zR meta_avatar_border;
    public static final InterfaceC21252217zR meta_avatar_border_dress_id;
    public static final InterfaceC21252217zR meta_bg_ui;
    public static final InterfaceC21252217zR meta_bg_ui_webp;
    public static final InterfaceC21252217zR meta_dress_id;
    public static final InterfaceC21252217zR meta_follow_info_color;
    public static final InterfaceC21252217zR meta_honor_wall_ui;
    public static final InterfaceC21252217zR meta_main_button_ui;
    public static final InterfaceC21252217zR meta_nickname_color;
    public static final InterfaceC21252217zR meta_panel;
    public static final InterfaceC21252217zR meta_secondary_button_ui;
    public static final InterfaceC21252217zR meta_signature_color;
    public static final InterfaceC21252217zR meta_suit_shop_enter_button;
    public static final InterfaceC21252217zR meta_tag_ui;
    public static final InterfaceC21252217zR meta_visitor_button_color;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956820ath c956820ath = new C956820ath();
        Companion = c956820ath;
        C21247917yk c21247917yk = new C21247917yk("bg_ui", 15, new C21247617yh("webcast.api.user.ProfileSkin.Skin.BgUI"), AFLambdaS320S0000000_22.get$arr$(247));
        meta_bg_ui = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar_border", 1, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(246));
        meta_avatar_border = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("secondary_button_ui", 16, new C21247617yh("webcast.api.user.ProfileSkin.Skin.SecondaryButtonUI"), AFLambdaS320S0000000_22.get$arr$(252));
        meta_secondary_button_ui = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("nickname_color", 17, new C21247617yh("webcast.api.user.ProfileSkin.Skin.GradientColor"), AFLambdaS320S0000000_22.get$arr$(250));
        meta_nickname_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tag_ui", 18, new C21247617yh("webcast.api.user.ProfileSkin.Skin.TagUI"), AFLambdaS320S0000000_22.get$arr$(254));
        meta_tag_ui = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("follow_info_color", 19, c260390A2g, null);
        meta_follow_info_color = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("signature_color", 20, c260390A2g, null);
        meta_signature_color = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("honor_wall_ui", 21, new C21247617yh("webcast.api.user.ProfileSkin.Skin.HonorWallUI"), AFLambdaS320S0000000_22.get$arr$(249));
        meta_honor_wall_ui = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("avatar_border_dress_id", 22, c260390A2g, null);
        meta_avatar_border_dress_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("main_button_ui", 23, new C21247617yh("webcast.api.user.ProfileSkin.Skin.MainButtonUI"), AFLambdaS301S0000000_5.get$arr$(350));
        meta_main_button_ui = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("panel", 24, new C21247617yh("webcast.api.user.ProfileSkin.Skin.Panel"), AFLambdaS320S0000000_22.get$arr$(251));
        meta_panel = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("bg_ui_webp", 25, new C21247617yh("webcast.api.user.ProfileSkin.Skin.BgUIWebp"), AFLambdaS320S0000000_22.get$arr$(248));
        meta_bg_ui_webp = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("dress_id", 26, c260390A2g, null);
        meta_dress_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("visitor_button_color", 27, c260390A2g, null);
        meta_visitor_button_color = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("suit_shop_enter_button", 28, new C21247617yh("webcast.api.user.ProfileSkin.Skin.SuitShopEnterButton"), AFLambdaS320S0000000_22.get$arr$(253));
        meta_suit_shop_enter_button = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk12, c21247917yk8, c21247917yk6, c21247917yk9, c21247917yk3, c21247917yk2, c21247917yk7, c21247917yk14, c21247917yk15, c21247917yk, c21247917yk4, c21247917yk10, c21247917yk11, c21247917yk13};
        ProfileCustomSkin__ProtoDecoder$Companion$META$1 profileCustomSkin__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin__ProtoDecoder$Companion$META$1(c956820ath);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247717yi(ProfileCustomSkin.class, c21247617yh, arrayList, profileCustomSkin__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956820ath.LIZ(flexDataNode);
    }
}
