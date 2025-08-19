package com.bytedance.android.live.recharge.platform.model;

import X.C0A2Z;
import X.C21176117nA;
import X.C21186717os;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class WalletInfo__ProtoDecoder implements IProtoDecoder<C21186717os> {
    public static final C21176117nA Companion;
    public static final InterfaceC21248117ym<C21186717os> META;
    public static final InterfaceC21252217zR meta_diamond;
    public static final InterfaceC21252217zR meta_money;
    public final long __Kcp__timeStamp = 1754645337821L;

    static {
        C21176117nA c21176117nA = new C21176117nA();
        Companion = c21176117nA;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("diamond", 3, c0a2z, null);
        meta_diamond = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("money", 1, c0a2z, null);
        meta_money = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        WalletInfo__ProtoDecoder$Companion$META$1 walletInfo__ProtoDecoder$Companion$META$1 = new WalletInfo__ProtoDecoder$Companion$META$1(c21176117nA);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.InfoResult.InfoData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C21186717os.class, c21247617yh, arrayList, walletInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21186717os decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21176117nA.LIZ(flexDataNode);
    }
}
