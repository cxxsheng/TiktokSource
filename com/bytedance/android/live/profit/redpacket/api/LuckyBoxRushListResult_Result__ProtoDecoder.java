package com.bytedance.android.live.profit.redpacket.api;

import X.C21094917a4;
import X.C21095017a5;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LuckyBoxRushListResult_Result__ProtoDecoder implements IProtoDecoder<C21095017a5> {
    public static final C21094917a4 Companion;
    public static final InterfaceC21248117ym<C21095017a5> META;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_label_image;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754645358937L;

    static {
        C21094917a4 c21094917a4 = new C21094917a4();
        Companion = c21094917a4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("label_image", 8, new C21247617yh("webcast.data.Image"), AFLambdaS341S0000000_43.get$arr$(36));
        meta_label_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS341S0000000_43.get$arr$(37));
        meta_user = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("nick_name", 4, c260390A2g, null);
        meta_nick_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS341S0000000_43.get$arr$(35));
        meta_image = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk, c21247917yk3};
        LuckyBoxRushListResult_Result__ProtoDecoder$Companion$META$1 luckyBoxRushListResult_Result__ProtoDecoder$Companion$META$1 = new LuckyBoxRushListResult_Result__ProtoDecoder$Companion$META$1(c21094917a4);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.luckybox.RushedListResponse.RushedData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C21095017a5.class, c21247617yh, arrayList, luckyBoxRushListResult_Result__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C21095017a5 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C21094917a4.LIZ(flexDataNode);
    }
}
