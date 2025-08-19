package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C957340auX;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileText__ProtoDecoder implements IProtoDecoder<ProfileText> {
    public static final C957340auX Companion;
    public static final InterfaceC21248117ym<ProfileText> META;
    public static final InterfaceC21252217zR meta_pieces;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957340auX c957340auX = new C957340auX();
        Companion = c957340auX;
        C21247917yk c21247917yk = new C21247917yk("pieces", 1, new C1607280rop(new C21247617yh("webcast.api.user.TextPiece")), AFLambdaS320S0000000_22.get$arr$(282));
        meta_pieces = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ProfileText__ProtoDecoder$Companion$META$1 profileText__ProtoDecoder$Companion$META$1 = new ProfileText__ProtoDecoder$Companion$META$1(c957340auX);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.Text");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ProfileText.class, c21247617yh, arrayList, profileText__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileText decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957340auX.LIZ(flexDataNode);
    }
}
