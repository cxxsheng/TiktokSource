package com.bytedance.android.live.base.model.live;

import X.C0A2Z;
import X.C0AOP;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomViewStats__ProtoDecoder implements IProtoDecoder<RoomViewStats> {
    public static final C0AOP Companion;
    public static final InterfaceC21248117ym<RoomViewStats> META;
    public static final InterfaceC21252217zR meta_display_long;
    public static final InterfaceC21252217zR meta_display_middle;
    public static final InterfaceC21252217zR meta_display_short;
    public static final InterfaceC21252217zR meta_display_type;
    public static final InterfaceC21252217zR meta_display_value;
    public static final InterfaceC21252217zR meta_display_version;
    public static final InterfaceC21252217zR meta_incremental;
    public static final InterfaceC21252217zR meta_is_hidden;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AOP c0aop = new C0AOP();
        Companion = c0aop;
        C21247917yk c21247917yk = new C21247917yk("display_type", 8, C260330A2a.LIZJ, null);
        meta_display_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("display_middle", 3, c260390A2g, null);
        meta_display_middle = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_hidden", 1, c260360A2d, null);
        meta_is_hidden = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("display_long", 4, c260390A2g, null);
        meta_display_long = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("incremental", 7, c260360A2d, null);
        meta_incremental = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("display_short", 2, c260390A2g, null);
        meta_display_short = c21247917yk6;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("display_value", 5, c0a2z, null);
        meta_display_value = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("display_version", 6, c0a2z, null);
        meta_display_version = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk7, c21247917yk6, c21247917yk8, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5};
        RoomViewStats__ProtoDecoder$Companion$META$1 roomViewStats__ProtoDecoder$Companion$META$1 = new RoomViewStats__ProtoDecoder$Companion$META$1(c0aop);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomViewStats");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(RoomViewStats.class, c21247617yh, arrayList, roomViewStats__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomViewStats decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AOP.LIZ(flexDataNode);
    }
}
