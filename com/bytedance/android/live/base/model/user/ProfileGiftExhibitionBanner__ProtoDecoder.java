package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C954650aqC;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileGiftExhibitionBanner__ProtoDecoder implements IProtoDecoder<ProfileGiftExhibitionBanner> {
    public static final C954650aqC Companion;
    public static final InterfaceC21248117ym<ProfileGiftExhibitionBanner> META;
    public static final InterfaceC21252217zR meta_achieved_gifts;
    public static final InterfaceC21252217zR meta_achieved_icon;
    public static final InterfaceC21252217zR meta_grade_level;
    public static final InterfaceC21252217zR meta_jump_schema;
    public static final InterfaceC21252217zR meta_level_up_animation;
    public static final InterfaceC21252217zR meta_light_sweep_animation;
    public static final InterfaceC21252217zR meta_lighted_count;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_total_count;
    public static final InterfaceC21252217zR meta_ui_config;
    public static final InterfaceC21252217zR meta_universe_info;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954650aqC c954650aqC = new C954650aqC();
        Companion = c954650aqC;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("lighted_count", 2, c260330A2a, null);
        meta_lighted_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("total_count", 3, c260330A2a, null);
        meta_total_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("jump_schema", 4, c260390A2g, null);
        meta_jump_schema = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("achieved_icon", 5, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(264));
        meta_achieved_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("achieved_gifts", 6, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS320S0000000_22.get$arr$(263));
        meta_achieved_gifts = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("light_sweep_animation", 7, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(266));
        meta_light_sweep_animation = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("ui_config", 8, new C21247617yh("webcast.api.user.GiftExhibitionBanner.UIConfig"), AFLambdaS320S0000000_22.get$arr$(267));
        meta_ui_config = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("grade_level", 9, c260330A2a, null);
        meta_grade_level = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("level_up_animation", 10, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(265));
        meta_level_up_animation = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("universe_info", 11, new C21247617yh("webcast.api.user.GiftExhibitionBanner.UniverseInfo"), AFLambdaS320S0000000_22.get$arr$(268));
        meta_universe_info = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk8, c21247917yk11};
        ProfileGiftExhibitionBanner__ProtoDecoder$Companion$META$1 profileGiftExhibitionBanner__ProtoDecoder$Companion$META$1 = new ProfileGiftExhibitionBanner__ProtoDecoder$Companion$META$1(c954650aqC);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GiftExhibitionBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(ProfileGiftExhibitionBanner.class, c21247617yh, arrayList, profileGiftExhibitionBanner__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileGiftExhibitionBanner decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954650aqC.LIZ(flexDataNode);
    }
}
