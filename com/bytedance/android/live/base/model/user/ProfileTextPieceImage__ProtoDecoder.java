package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C957310auU;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileTextPieceImage__ProtoDecoder implements IProtoDecoder<ProfileTextPieceImage> {
    public static final C957310auU Companion;
    public static final InterfaceC21248117ym<ProfileTextPieceImage> META;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_image_format;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957310auU c957310auU = new C957310auU();
        Companion = c957310auU;
        C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(277));
        meta_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("image_format", 2, new C21247617yh("webcast.api.user.ImageFormat"), AFLambdaS320S0000000_22.get$arr$(278));
        meta_image_format = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ProfileTextPieceImage__ProtoDecoder$Companion$META$1 profileTextPieceImage__ProtoDecoder$Companion$META$1 = new ProfileTextPieceImage__ProtoDecoder$Companion$META$1(c957310auU);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.TextPieceImage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProfileTextPieceImage.class, c21247617yh, arrayList, profileTextPieceImage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileTextPieceImage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957310auU.LIZ(flexDataNode);
    }
}
