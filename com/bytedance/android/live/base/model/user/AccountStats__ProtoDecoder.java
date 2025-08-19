package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2384331IFg;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AccountStats__ProtoDecoder implements IProtoDecoder<AccountStats> {
    public static final C2384331IFg Companion;
    public static final InterfaceC21248117ym<AccountStats> META;
    public static final InterfaceC21252217zR meta_total_consume_to_target;
    public static final InterfaceC21252217zR meta_total_income;
    public static final InterfaceC21252217zR meta_videos_count;
    public static final InterfaceC21252217zR meta_videos_count_enable;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C2384331IFg c2384331IFg = new C2384331IFg();
        Companion = c2384331IFg;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("videos_count", 1, c0a2z, null);
        meta_videos_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("videos_count_enable", 2, C260360A2d.LIZJ, null);
        meta_videos_count_enable = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("total_income", 3, c0a2z, null);
        meta_total_income = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("total_consume_to_target", 4, c0a2z, null);
        meta_total_consume_to_target = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4};
        AccountStats__ProtoDecoder$Companion$META$1 accountStats__ProtoDecoder$Companion$META$1 = new AccountStats__ProtoDecoder$Companion$META$1(c2384331IFg);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.AccountStats");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(AccountStats.class, c21247617yh, arrayList, accountStats__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AccountStats decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384331IFg.LIZ(flexDataNode);
    }
}
