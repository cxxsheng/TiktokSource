package com.bytedance.android.live.base.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C261940A8f;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FlexImageStruct__ProtoDecoder implements IProtoDecoder<FlexImageStruct> {
    public static final C261940A8f Companion;
    public static final InterfaceC21248117ym<FlexImageStruct> META;
    public static final InterfaceC21252217zR meta_flex_setting;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_list;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C261940A8f c261940A8f = new C261940A8f();
        Companion = c261940A8f;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("url_list", 1, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("uri", 2, c260390A2g, null);
        meta_uri = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("flex_setting", 3, new C1607280rop(C0A2Z.LIZJ), null);
        meta_flex_setting = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        FlexImageStruct__ProtoDecoder$Companion$META$1 flexImageStruct__ProtoDecoder$Companion$META$1 = new FlexImageStruct__ProtoDecoder$Companion$META$1(c261940A8f);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FlexImageStruct");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(FlexImageStruct.class, c21247617yh, arrayList, arrayList2, flexImageStruct__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public FlexImageStruct decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C261940A8f.LIZ(flexDataNode);
    }
}
