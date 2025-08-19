package com.bytedance.android.livesdk.interactivity.api.comment.wordassociate;

import X.C0A2Z;
import X.C1582990rBe;
import X.C1583000rBf;
import X.C1607280rop;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WordAssociationResponseData__ProtoDecoder implements IProtoDecoder<C1582990rBe> {
    public static final C1583000rBf Companion;
    public static final InterfaceC21248117ym<C1582990rBe> META;
    public static final InterfaceC21252217zR meta_association_id;
    public static final InterfaceC21252217zR meta_association_id_str;
    public static final InterfaceC21252217zR meta_results;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583000rBf c1583000rBf = new C1583000rBf();
        Companion = c1583000rBf;
        C21247917yk c21247917yk = new C21247917yk("association_id", 2, C0A2Z.LIZJ, null);
        meta_association_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("results", 1, new C1607280rop(new C21247617yh("webcast.api.interaction.AssociationResult")), AFLambdaS330S0000000_32.get$arr$(245));
        meta_results = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("association_id_str", 3, C260390A2g.LIZJ, null);
        meta_association_id_str = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        WordAssociationResponseData__ProtoDecoder$Companion$META$1 wordAssociationResponseData__ProtoDecoder$Companion$META$1 = new WordAssociationResponseData__ProtoDecoder$Companion$META$1(c1583000rBf);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.WordAssociationResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1582990rBe.class, c21247617yh, arrayList, wordAssociationResponseData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1582990rBe decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583000rBf.LIZ(flexDataNode);
    }
}
