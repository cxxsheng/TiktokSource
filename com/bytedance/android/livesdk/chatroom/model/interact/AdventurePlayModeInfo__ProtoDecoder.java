package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C261630A7a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdventurePlayModeInfo__ProtoDecoder implements IProtoDecoder<AdventurePlayModeInfo> {
    public static final C261630A7a Companion;
    public static final InterfaceC21248117ym<AdventurePlayModeInfo> META;
    public static final InterfaceC21252217zR meta_finish_animation;
    public static final InterfaceC21252217zR meta_linked_user_list;
    public static final InterfaceC21252217zR meta_play_id;
    public static final InterfaceC21252217zR meta_play_id_str;
    public static final InterfaceC21252217zR meta_play_mode_status;
    public static final InterfaceC21252217zR meta_setting_content;
    public static final InterfaceC21252217zR meta_start_animation;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C261630A7a c261630A7a = new C261630A7a();
        Companion = c261630A7a;
        C21247917yk c21247917yk = new C21247917yk("play_id", 9, C0A2Z.LIZJ, null);
        meta_play_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("play_id_str", 12, C260390A2g.LIZJ, null);
        meta_play_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("play_mode_status", 7, C260330A2a.LIZJ, null);
        meta_play_mode_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("setting_content", 8, new C21247617yh("webcast.data.AdventureSettingContent"), AFLambdaS301S0000000_5.get$arr$(865));
        meta_setting_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linked_user_list", 5, new C1607280rop(new C21247617yh("webcast.data.AdventureUserInfo")), AFLambdaS301S0000000_5.get$arr$(864));
        meta_linked_user_list = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("start_animation", 10, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(866));
        meta_start_animation = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("finish_animation", 11, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(863));
        meta_finish_animation = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk3};
        AdventurePlayModeInfo__ProtoDecoder$Companion$META$1 adventurePlayModeInfo__ProtoDecoder$Companion$META$1 = new AdventurePlayModeInfo__ProtoDecoder$Companion$META$1(c261630A7a);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventurePlayModeInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(AdventurePlayModeInfo.class, c21247617yh, arrayList, arrayList2, adventurePlayModeInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventurePlayModeInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261630A7a.LIZ(flexDataNode);
    }
}
