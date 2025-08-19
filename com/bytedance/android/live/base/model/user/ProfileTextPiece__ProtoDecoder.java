package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C957300auT;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileTextPiece__ProtoDecoder implements IProtoDecoder<ProfileTextPiece> {
    public static final C957300auT Companion;
    public static final InterfaceC21248117ym<ProfileTextPiece> META;
    public static final InterfaceC21252217zR meta_alignment;
    public static final InterfaceC21252217zR meta_image_value;
    public static final InterfaceC21252217zR meta_string_value;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957300auT c957300auT = new C957300auT();
        Companion = c957300auT;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("alignment", 2, c260330A2a, null);
        meta_alignment = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("string_value", 3, new C21247617yh("webcast.api.user.TextPieceString"), AFLambdaS320S0000000_22.get$arr$(281));
        meta_string_value = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("image_value", 4, new C21247617yh("webcast.api.user.TextPieceImage"), AFLambdaS320S0000000_22.get$arr$(280));
        meta_image_value = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        ProfileTextPiece__ProtoDecoder$Companion$META$1 profileTextPiece__ProtoDecoder$Companion$META$1 = new ProfileTextPiece__ProtoDecoder$Companion$META$1(c957300auT);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.TextPiece");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileTextPiece.class, c21247617yh, arrayList, profileTextPiece__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileTextPiece decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957300auT.LIZ(flexDataNode);
    }
}
