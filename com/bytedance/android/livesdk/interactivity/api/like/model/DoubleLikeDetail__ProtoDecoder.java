package com.bytedance.android.livesdk.interactivity.api.like.model;

import X.C1597410rYu;
import X.C1597420rYv;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DoubleLikeDetail__ProtoDecoder implements IProtoDecoder<C1597420rYv> {
    public static final C1597410rYu Companion;
    public static final InterfaceC21248117ym<C1597420rYv> META;
    public static final InterfaceC21252217zR meta_double_flag;
    public static final InterfaceC21252217zR meta_renewals_num;
    public static final InterfaceC21252217zR meta_seq_id;
    public static final InterfaceC21252217zR meta_triggers_num;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1597410rYu c1597410rYu = new C1597410rYu();
        Companion = c1597410rYu;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("seq_id", 2, c260330A2a, null);
        meta_seq_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("renewals_num", 3, c260330A2a, null);
        meta_renewals_num = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("triggers_num", 4, c260330A2a, null);
        meta_triggers_num = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("double_flag", 1, C260360A2d.LIZJ, null);
        meta_double_flag = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        DoubleLikeDetail__ProtoDecoder$Companion$META$1 doubleLikeDetail__ProtoDecoder$Companion$META$1 = new DoubleLikeDetail__ProtoDecoder$Companion$META$1(c1597410rYu);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DoubleLikeDetailV2");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1597420rYv.class, c21247617yh, arrayList, doubleLikeDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1597420rYv decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1597410rYu.LIZ(flexDataNode);
    }
}
