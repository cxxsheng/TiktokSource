package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C1620580sAH;
import X.C1620590sAI;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FeatureValue__ProtoDecoder implements IProtoDecoder<C1620580sAH> {
    public static final C1620590sAI Companion;
    public static final InterfaceC21248117ym<C1620580sAH> META;
    public static final InterfaceC21252217zR meta_bool_array_val;
    public static final InterfaceC21252217zR meta_bool_val;
    public static final InterfaceC21252217zR meta_float64_array_val;
    public static final InterfaceC21252217zR meta_float64_val;
    public static final InterfaceC21252217zR meta_int64_array_val;
    public static final InterfaceC21252217zR meta_int64_val;
    public static final InterfaceC21252217zR meta_map_val;
    public static final InterfaceC21252217zR meta_string_array_val;
    public static final InterfaceC21252217zR meta_string_val;
    public static final InterfaceC21252217zR meta_val_type;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1620590sAI c1620590sAI = new C1620590sAI();
        Companion = c1620590sAI;
        C21247917yk c21247917yk = new C21247917yk("val_type", 1, C260330A2a.LIZJ, null);
        meta_val_type = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("int64_val", 2, c0a2z, null);
        meta_int64_val = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("bool_val", 3, c260360A2d, null);
        meta_bool_val = c21247917yk3;
        C260370A2e c260370A2e = C260370A2e.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("float64_val", 4, c260370A2e, null);
        meta_float64_val = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("string_val", 5, c260390A2g, null);
        meta_string_val = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("map_val", 6, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_map_val = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("int64_array_val", 7, new C1607280rop(c0a2z), null);
        meta_int64_array_val = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("string_array_val", 8, new C1607280rop(c260390A2g), null);
        meta_string_array_val = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("bool_array_val", 9, new C1607280rop(c260360A2d), null);
        meta_bool_array_val = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("float64_array_val", 10, new C1607280rop(c260370A2e), null);
        meta_float64_array_val = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk9, c21247917yk4, c21247917yk7, c21247917yk8, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk10};
        FeatureValue__ProtoDecoder$Companion$META$1 featureValue__ProtoDecoder$Companion$META$1 = new FeatureValue__ProtoDecoder$Companion$META$1(c1620590sAI);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeatureValue");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(C1620580sAH.class, c21247617yh, arrayList, featureValue__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1620580sAH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1620590sAI.LIZ(flexDataNode);
    }
}
