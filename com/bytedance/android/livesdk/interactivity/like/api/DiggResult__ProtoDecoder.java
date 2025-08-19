package com.bytedance.android.livesdk.interactivity.like.api;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C261740A7l;
import X.C261750A7m;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DiggResult__ProtoDecoder implements IProtoDecoder<C261750A7m> {
    public static final C261740A7l Companion;
    public static final InterfaceC21248117ym<C261750A7m> META;
    public static final InterfaceC21252217zR meta_double_flag;
    public static final InterfaceC21252217zR meta_double_flag_v2;
    public final long __Kcp__timeStamp = 1754645421275L;

    static {
        C261740A7l c261740A7l = new C261740A7l();
        Companion = c261740A7l;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("double_flag_v2", 2, c260360A2d, null);
        meta_double_flag_v2 = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("double_flag", 1, c260360A2d, null);
        meta_double_flag = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        DiggResult__ProtoDecoder$Companion$META$1 diggResult__ProtoDecoder$Companion$META$1 = new DiggResult__ProtoDecoder$Companion$META$1(c261740A7l);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.LikeResponse.LikeResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C261750A7m.class, c21247617yh, arrayList, diggResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C261750A7m decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261740A7l.LIZ(flexDataNode);
    }
}
