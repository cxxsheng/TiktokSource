package com.bytedance.android.live.base.model.user;

import X.C1IFH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AuthorReputation__ProtoDecoder implements IProtoDecoder<AuthorReputation> {
    public static final C1IFH Companion;
    public static final InterfaceC21248117ym<AuthorReputation> META;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_percent;
    public static final InterfaceC21252217zR meta_recommend_count;
    public static final InterfaceC21252217zR meta_sales;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C1IFH c1ifh = new C1IFH();
        Companion = c1ifh;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score", 2, C260370A2e.LIZJ, null);
        meta_score = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("level", 3, C260330A2a.LIZJ, null);
        meta_level = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("sales", 4, c260390A2g, null);
        meta_sales = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("percent", 5, c260390A2g, null);
        meta_percent = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("recommend_count", 6, c260390A2g, null);
        meta_recommend_count = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk5, c21247917yk6, c21247917yk4};
        AuthorReputation__ProtoDecoder$Companion$META$1 authorReputation__ProtoDecoder$Companion$META$1 = new AuthorReputation__ProtoDecoder$Companion$META$1(c1ifh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.AuthorReputation");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(AuthorReputation.class, c21247617yh, arrayList, authorReputation__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AuthorReputation decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFH.LIZ(flexDataNode);
    }
}
