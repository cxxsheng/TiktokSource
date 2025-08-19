package com.bytedance.android.livesdk.dynamicstrategy.api.entity;

import X.C1619360s8J;
import X.C1619370s8K;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ASTNode__ProtoDecoder implements IProtoDecoder<C1619360s8J> {
    public static final C1619370s8K Companion;
    public static final InterfaceC21248117ym<C1619360s8J> META;
    public static final InterfaceC21252217zR meta_array_node;
    public static final InterfaceC21252217zR meta_binary_node;
    public static final InterfaceC21252217zR meta_bool_node;
    public static final InterfaceC21252217zR meta_call_node;
    public static final InterfaceC21252217zR meta_condition_node;
    public static final InterfaceC21252217zR meta_float64_node;
    public static final InterfaceC21252217zR meta_identifier_node;
    public static final InterfaceC21252217zR meta_int64_node;
    public static final InterfaceC21252217zR meta_map_node;
    public static final InterfaceC21252217zR meta_node_type;
    public static final InterfaceC21252217zR meta_pair_node;
    public static final InterfaceC21252217zR meta_string_node;
    public static final InterfaceC21252217zR meta_unary_node;
    public final long __Kcp__timeStamp = 1754540313119L;

    static {
        C1619370s8K c1619370s8K = new C1619370s8K();
        Companion = c1619370s8K;
        C21247917yk c21247917yk = new C21247917yk("node_type", 1, C260330A2a.LIZJ, null);
        meta_node_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bool_node", 2, new C21247617yh("webcast.data.BoolNode"), AFLambdaS330S0000000_32.get$arr$(80));
        meta_bool_node = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("int64_node", 3, new C21247617yh("webcast.data.Int64Node"), AFLambdaS330S0000000_32.get$arr$(85));
        meta_int64_node = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("float64_node", 4, new C21247617yh("webcast.data.Float64Node"), AFLambdaS330S0000000_32.get$arr$(83));
        meta_float64_node = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("string_node", 5, new C21247617yh("webcast.data.StringNode"), AFLambdaS330S0000000_32.get$arr$(88));
        meta_string_node = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("binary_node", 6, new C21247617yh("webcast.data.BinaryNode"), AFLambdaS330S0000000_32.get$arr$(79));
        meta_binary_node = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("unary_node", 7, new C21247617yh("webcast.data.UnaryNode"), AFLambdaS330S0000000_32.get$arr$(89));
        meta_unary_node = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("call_node", 8, new C21247617yh("webcast.data.CallNode"), AFLambdaS330S0000000_32.get$arr$(81));
        meta_call_node = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("identifier_node", 9, new C21247617yh("webcast.data.IdentifierNode"), AFLambdaS330S0000000_32.get$arr$(84));
        meta_identifier_node = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("condition_node", 10, new C21247617yh("webcast.data.ConditionNode"), AFLambdaS330S0000000_32.get$arr$(82));
        meta_condition_node = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("pair_node", 11, new C21247617yh("webcast.data.PairNode"), AFLambdaS330S0000000_32.get$arr$(87));
        meta_pair_node = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("map_node", 12, new C21247617yh("webcast.data.MapNode"), AFLambdaS330S0000000_32.get$arr$(86));
        meta_map_node = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("array_node", 13, new C21247617yh("webcast.data.ArrayNode"), AFLambdaS330S0000000_32.get$arr$(78));
        meta_array_node = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk11, c21247917yk5, c21247917yk4, c21247917yk7, c21247917yk9, c21247917yk12, c21247917yk13, c21247917yk, c21247917yk6, c21247917yk2, c21247917yk10, c21247917yk3};
        ASTNode__ProtoDecoder$Companion$META$1 aSTNode__ProtoDecoder$Companion$META$1 = new ASTNode__ProtoDecoder$Companion$META$1(c1619370s8K);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ASTNode");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(C1619360s8J.class, c21247617yh, arrayList, aSTNode__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1619360s8J decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1619370s8K.LIZ(flexDataNode);
    }
}
