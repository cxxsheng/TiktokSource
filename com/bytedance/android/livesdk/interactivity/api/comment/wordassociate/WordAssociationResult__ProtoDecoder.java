package com.bytedance.android.livesdk.interactivity.api.comment.wordassociate;

import X.C1581080r8Z;
import X.C1581090r8a;
import X.C1607300ror;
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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WordAssociationResult__ProtoDecoder implements IProtoDecoder<C1581080r8Z> {
    public static final C1581090r8a Companion;
    public static final InterfaceC21248117ym<C1581080r8Z> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_association_display_text;
    public static final InterfaceC21252217zR meta_extra_map;
    public static final InterfaceC21252217zR meta_schema_url;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1581090r8a c1581090r8a = new C1581090r8a();
        Companion = c1581090r8a;
        C21247917yk c21247917yk = new C21247917yk("association_display_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS330S0000000_32.get$arr$(246));
        meta_association_display_text = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("schema_url", 3, c260390A2g, null);
        meta_schema_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("extra_map", 100, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra_map = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("action_type", 1, C260330A2a.LIZJ, null);
        meta_action_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        WordAssociationResult__ProtoDecoder$Companion$META$1 wordAssociationResult__ProtoDecoder$Companion$META$1 = new WordAssociationResult__ProtoDecoder$Companion$META$1(c1581090r8a);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.AssociationResult");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1581080r8Z.class, c21247617yh, arrayList, wordAssociationResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1581080r8Z decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1581090r8a.LIZ(flexDataNode);
    }
}
