package com.bytedance.android.live.base.model.gift;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266170AOm;
import X.C266180AOn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ExhibitionUser__ProtoDecoder implements IProtoDecoder<C266180AOn> {
    public static final C266170AOm Companion;
    public static final InterfaceC21248117ym<C266180AOn> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_open_id_str;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_user_id_str;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C266170AOm c266170AOm = new C266170AOm();
        Companion = c266170AOm;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_id_str", 2, c260390A2g, null);
        meta_user_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("open_id_str", 5001, c260390A2g, null);
        meta_open_id_str = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("nickname", 3, c260390A2g, null);
        meta_nickname = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("avatar", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(226));
        meta_avatar = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk6};
        ExhibitionUser__ProtoDecoder$Companion$META$1 exhibitionUser__ProtoDecoder$Companion$META$1 = new ExhibitionUser__ProtoDecoder$Companion$META$1(c266170AOm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.ExhibitionUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C266180AOn.class, c21247617yh, arrayList, exhibitionUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266180AOn decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266170AOm.LIZ(flexDataNode);
    }
}
