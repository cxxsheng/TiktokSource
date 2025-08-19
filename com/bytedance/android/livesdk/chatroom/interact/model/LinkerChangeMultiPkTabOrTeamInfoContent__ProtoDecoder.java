package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C267000ARr;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder implements IProtoDecoder<LinkerChangeMultiPkTabOrTeamInfoContent> {
    public static final C267000ARr Companion;
    public static final InterfaceC21248117ym<LinkerChangeMultiPkTabOrTeamInfoContent> META;
    public static final InterfaceC21252217zR meta_multi_pk_mode_info;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C267000ARr c267000ARr = new C267000ARr();
        Companion = c267000ARr;
        C21247917yk c21247917yk = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("multi_pk_mode_info", 1, new C21247617yh("webcast.data.MultiPKModeInfo"), AFLambdaS301S0000000_5.get$arr$(738));
        meta_multi_pk_mode_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LinkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder$Companion$META$1 linkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder$Companion$META$1 = new LinkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder$Companion$META$1(c267000ARr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerChangeMultiPKTeamInfoContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(LinkerChangeMultiPkTabOrTeamInfoContent.class, c21247617yh, arrayList, linkerChangeMultiPkTabOrTeamInfoContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerChangeMultiPkTabOrTeamInfoContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C267000ARr.LIZ(flexDataNode);
    }
}
