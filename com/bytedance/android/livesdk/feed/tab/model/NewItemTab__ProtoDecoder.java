package com.bytedance.android.livesdk.feed.tab.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C1IFG;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2284351EMs;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class NewItemTab__ProtoDecoder implements IProtoDecoder<C2284351EMs> {
    public static final C1IFG Companion;
    public static final InterfaceC21248117ym<C2284351EMs> META;
    public static final InterfaceC21252217zR meta_custom_layout;
    public static final InterfaceC21252217zR meta_enable_dislike;
    public static final InterfaceC21252217zR meta_enter_source;
    public static final InterfaceC21252217zR meta_event;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_shield_enter_source;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754560499790L;

    static {
        C1IFG c1ifg = new C1IFG();
        Companion = c1ifg;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("shield_enter_source", 8, new C1607280rop(c260390A2g), null);
        meta_shield_enter_source = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("custom_layout", 9, C260360A2d.LIZJ, null);
        meta_custom_layout = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("type", 6, c0a2z, null);
        meta_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("event", 5, c260390A2g, null);
        meta_event = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("enter_source", 7, new C1607280rop(c260390A2g), null);
        meta_enter_source = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("style", 3, c0a2z, null);
        meta_style = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("enable_dislike", 4, c0a2z, null);
        meta_enable_dislike = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk8, c21247917yk, c21247917yk4, c21247917yk5, c21247917yk3, c21247917yk9};
        NewItemTab__ProtoDecoder$Companion$META$1 newItemTab__ProtoDecoder$Companion$META$1 = new NewItemTab__ProtoDecoder$Companion$META$1(c1ifg);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.tab.TabItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C2284351EMs.class, c21247617yh, arrayList, newItemTab__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2284351EMs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFG.LIZ(flexDataNode);
    }
}
