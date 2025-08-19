package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957290auS;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileTextPieceString__ProtoDecoder implements IProtoDecoder<ProfileTextPieceString> {
    public static final C957290auS Companion;
    public static final InterfaceC21248117ym<ProfileTextPieceString> META;
    public static final InterfaceC21252217zR meta_format;
    public static final InterfaceC21252217zR meta_string_value;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957290auS c957290auS = new C957290auS();
        Companion = c957290auS;
        C21247917yk c21247917yk = new C21247917yk("format", 1, new C21247617yh("webcast.api.user.TextFormat"), AFLambdaS320S0000000_22.get$arr$(279));
        meta_format = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("string_value", 2, C260390A2g.LIZJ, null);
        meta_string_value = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ProfileTextPieceString__ProtoDecoder$Companion$META$1 profileTextPieceString__ProtoDecoder$Companion$META$1 = new ProfileTextPieceString__ProtoDecoder$Companion$META$1(c957290auS);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.TextPieceString");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProfileTextPieceString.class, c21247617yh, arrayList, profileTextPieceString__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileTextPieceString decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957290auS.LIZ(flexDataNode);
    }
}
