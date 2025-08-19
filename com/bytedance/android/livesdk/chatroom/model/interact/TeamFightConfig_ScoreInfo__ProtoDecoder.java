package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0AL5;
import X.C0AL6;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeamFightConfig_ScoreInfo__ProtoDecoder implements IProtoDecoder<C0AL6> {
    public static final C0AL5 Companion;
    public static final InterfaceC21248117ym<C0AL6> META;
    public static final InterfaceC21252217zR meta_intro;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AL5 c0al5 = new C0AL5();
        Companion = c0al5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("intro", 3, c260390A2g, null);
        meta_intro = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        TeamFightConfig_ScoreInfo__ProtoDecoder$Companion$META$1 teamFightConfig_ScoreInfo__ProtoDecoder$Companion$META$1 = new TeamFightConfig_ScoreInfo__ProtoDecoder$Companion$META$1(c0al5);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetTeamfightConfResponse.ScoreType");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0AL6.class, c21247617yh, arrayList, teamFightConfig_ScoreInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AL6 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AL5.LIZ(flexDataNode);
    }
}
