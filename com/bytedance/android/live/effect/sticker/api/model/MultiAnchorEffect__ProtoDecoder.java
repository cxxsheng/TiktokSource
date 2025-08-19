package com.bytedance.android.live.effect.sticker.api.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2424809Vj;
import X.C2424909Vk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiAnchorEffect__ProtoDecoder implements IProtoDecoder<C2424909Vk> {
    public static final C2424809Vj Companion;
    public static final InterfaceC21248117ym<C2424909Vk> META;
    public static final InterfaceC21252217zR meta_anchor_id;
    public static final InterfaceC21252217zR meta_effect_ids;
    public final long __Kcp__timeStamp = 1754645415820L;

    static {
        C2424809Vj c2424809Vj = new C2424809Vj();
        Companion = c2424809Vj;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_id", 1, c0a2z, null);
        meta_anchor_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("effect_ids", 2, new C1607280rop(c0a2z), null);
        meta_effect_ids = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        MultiAnchorEffect__ProtoDecoder$Companion$META$1 multiAnchorEffect__ProtoDecoder$Companion$META$1 = new MultiAnchorEffect__ProtoDecoder$Companion$META$1(c2424809Vj);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.MultiAnchorEffect");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2424909Vk.class, c21247617yh, arrayList, multiAnchorEffect__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2424909Vk decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2424809Vj.LIZ(flexDataNode);
    }
}
