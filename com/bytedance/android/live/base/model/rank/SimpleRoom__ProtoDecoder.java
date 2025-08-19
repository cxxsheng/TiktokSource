package com.bytedance.android.live.base.model.rank;

import X.C0A2Z;
import X.C0ANU;
import X.C0ANV;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SimpleRoom__ProtoDecoder implements IProtoDecoder<C0ANV> {
    public static final C0ANU Companion;
    public static final InterfaceC21248117ym<C0ANV> META;
    public static final InterfaceC21252217zR meta_challenge_info;
    public static final InterfaceC21252217zR meta_content_label;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_user_count;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANU c0anu = new C0ANU();
        Companion = c0anu;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id_str", 2, c260390A2g, null);
        meta_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 5, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_count", 6, c0a2z, null);
        meta_user_count = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("cover", 20, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(326));
        meta_cover = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("challenge_info", 110, c260390A2g, null);
        meta_challenge_info = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("content_label", 118, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(325));
        meta_content_label = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk3};
        SimpleRoom__ProtoDecoder$Companion$META$1 simpleRoom__ProtoDecoder$Companion$META$1 = new SimpleRoom__ProtoDecoder$Companion$META$1(c0anu);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ranklist.Rank.SimpleRoom");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C0ANV.class, c21247617yh, arrayList, simpleRoom__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANV decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANU.LIZ(flexDataNode);
    }
}
