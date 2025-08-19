package com.bytedance.android.livesdk.interactivity.api.comment.wordassociate;

import X.C0A2Z;
import X.C1583570rCa;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WordAssociationRequest__ProtoDecoder implements IProtoDecoder<WordAssociationRequest> {
    public static final C1583570rCa Companion;
    public static final InterfaceC21248117ym<WordAssociationRequest> META;
    public static final InterfaceC21252217zR meta_content_encode;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_spelling_content_encode;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583570rCa c1583570rCa = new C1583570rCa();
        Companion = c1583570rCa;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("spelling_content_encode", 3, c260390A2g, null);
        meta_spelling_content_encode = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 1, C0A2Z.LIZJ, null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("content_encode", 2, c260390A2g, null);
        meta_content_encode = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        WordAssociationRequest__ProtoDecoder$Companion$META$1 wordAssociationRequest__ProtoDecoder$Companion$META$1 = new WordAssociationRequest__ProtoDecoder$Companion$META$1(c1583570rCa);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.WordAssociationRequest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(WordAssociationRequest.class, c21247617yh, arrayList, wordAssociationRequest__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public WordAssociationRequest decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583570rCa.LIZ(flexDataNode);
    }
}
