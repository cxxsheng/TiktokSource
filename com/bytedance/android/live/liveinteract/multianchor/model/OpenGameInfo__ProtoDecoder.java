package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C260420A2j;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OpenGameInfo__ProtoDecoder implements IProtoDecoder<OpenGameInfo> {
    public static final C260420A2j Companion;
    public static final InterfaceC21248117ym<OpenGameInfo> META;
    public static final InterfaceC21252217zR meta_anchor_open_game_role_infos;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_game_extra;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_game_type;
    public static final InterfaceC21252217zR meta_link_game_id;
    public static final InterfaceC21252217zR meta_linker_extra;
    public static final InterfaceC21252217zR meta_stream_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C260420A2j c260420A2j = new C260420A2j();
        Companion = c260420A2j;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, c260390A2g, null);
        meta_app_id = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("game_type", 8, c0a2z, null);
        meta_game_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("game_id", 3, c0a2z, null);
        meta_game_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("link_game_id", 4, c0a2z, null);
        meta_link_game_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("linker_extra", 9, c260390A2g, null);
        meta_linker_extra = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("anchor_open_game_role_infos", 11, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.AnchorOpenGameRoleInfo")), AFLambdaS301S0000000_5.get$arr$(603));
        meta_anchor_open_game_role_infos = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("stream_url", 2, new C21247617yh("webcast.data.StreamUrl"), AFLambdaS301S0000000_5.get$arr$(604));
        meta_stream_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("game_extra", 5, c260390A2g, null);
        meta_game_extra = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk7, c21247917yk3};
        OpenGameInfo__ProtoDecoder$Companion$META$1 openGameInfo__ProtoDecoder$Companion$META$1 = new OpenGameInfo__ProtoDecoder$Companion$META$1(c260420A2j);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.OpenGameInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(OpenGameInfo.class, c21247617yh, arrayList, arrayList2, openGameInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public OpenGameInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C260420A2j.LIZ(flexDataNode);
    }
}
