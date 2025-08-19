package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0ARI;
import X.C0ARJ;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorBattleSettings__ProtoDecoder implements IProtoDecoder<C0ARJ> {
    public static final C0ARI Companion;
    public static final InterfaceC21248117ym<C0ARJ> META;
    public static final InterfaceC21252217zR meta_precision_match_settings;
    public static final InterfaceC21252217zR meta_settings;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0ARI c0ari = new C0ARI();
        Companion = c0ari;
        C21247917yk c21247917yk = new C21247917yk("settings", 1, new C21247617yh("webcast.data.BattleUserSettings"), AFLambdaS301S0000000_5.get$arr$(710));
        meta_settings = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("precision_match_settings", 2, new C21247617yh("webcast.data.PrecisionMatchSettings"), AFLambdaS301S0000000_5.get$arr$(709));
        meta_precision_match_settings = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AnchorBattleSettings__ProtoDecoder$Companion$META$1 anchorBattleSettings__ProtoDecoder$Companion$META$1 = new AnchorBattleSettings__ProtoDecoder$Companion$META$1(c0ari);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.BattleGetSettingsResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ARJ.class, c21247617yh, arrayList, anchorBattleSettings__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ARJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ARI.LIZ(flexDataNode);
    }
}
