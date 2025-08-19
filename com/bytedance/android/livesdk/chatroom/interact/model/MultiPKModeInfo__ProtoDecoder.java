package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C267010ARs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiPKModeInfo__ProtoDecoder implements IProtoDecoder<MultiPKModeInfo> {
    public static final C267010ARs Companion;
    public static final InterfaceC21248117ym<MultiPKModeInfo> META;
    public static final InterfaceC21252217zR meta_mode_tab;
    public static final InterfaceC21252217zR meta_open_user_id_to_team_id;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267010ARs c267010ARs = new C267010ARs();
        Companion = c267010ARs;
        C21247917yk c21247917yk = new C21247917yk("mode_tab", 1, C260330A2a.LIZJ, null);
        meta_mode_tab = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_user_id_to_team_id", 5000, new C1607300ror(c260390A2g, c0a2z), null);
        meta_open_user_id_to_team_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("version", 3, c0a2z, null);
        meta_version = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        MultiPKModeInfo__ProtoDecoder$Companion$META$1 multiPKModeInfo__ProtoDecoder$Companion$META$1 = new MultiPKModeInfo__ProtoDecoder$Companion$META$1(c267010ARs);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiPKModeInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(MultiPKModeInfo.class, c21247617yh, arrayList, multiPKModeInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiPKModeInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267010ARs.LIZ(flexDataNode);
    }
}
