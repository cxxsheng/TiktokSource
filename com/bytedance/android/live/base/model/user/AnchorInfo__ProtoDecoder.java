package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263720AFb;
import X.C263780AFh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorInfo__ProtoDecoder implements IProtoDecoder<C263780AFh> {
    public static final C263720AFb Companion;
    public static final InterfaceC21248117ym<C263780AFh> META;
    public static final InterfaceC21252217zR meta_level;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263720AFb c263720AFb = new C263720AFb();
        Companion = c263720AFb;
        C21247917yk c21247917yk = new C21247917yk("level", 1, C0A2Z.LIZJ, null);
        meta_level = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AnchorInfo__ProtoDecoder$Companion$META$1 anchorInfo__ProtoDecoder$Companion$META$1 = new AnchorInfo__ProtoDecoder$Companion$META$1(c263720AFb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.AnchorInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C263780AFh.class, c21247617yh, arrayList, anchorInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263780AFh decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263720AFb.LIZ(flexDataNode);
    }
}
