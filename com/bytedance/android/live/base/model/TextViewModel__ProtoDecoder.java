package com.bytedance.android.live.base.model;

import X.C0ALA;
import X.C0ALB;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TextViewModel__ProtoDecoder implements IProtoDecoder<C0ALB> {
    public static final C0ALA Companion;
    public static final InterfaceC21248117ym<C0ALB> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_text_color;
    public static final InterfaceC21252217zR meta_text_size;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0ALA c0ala = new C0ALA();
        Companion = c0ala;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text_color", 2, c260390A2g, null);
        meta_text_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("text_size", 3, C260330A2a.LIZJ, null);
        meta_text_size = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bg_color", 4, c260390A2g, null);
        meta_bg_color = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        TextViewModel__ProtoDecoder$Companion$META$1 textViewModel__ProtoDecoder$Companion$META$1 = new TextViewModel__ProtoDecoder$Companion$META$1(c0ala);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TextViewModel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0ALB.class, c21247617yh, arrayList, textViewModel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ALB decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALA.LIZ(flexDataNode);
    }
}
