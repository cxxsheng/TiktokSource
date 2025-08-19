package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C957350auY;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileTextFormat__ProtoDecoder implements IProtoDecoder<ProfileTextFormat> {
    public static final C957350auY Companion;
    public static final InterfaceC21248117ym<ProfileTextFormat> META;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_font_size;
    public static final InterfaceC21252217zR meta_font_style;
    public static final InterfaceC21252217zR meta_font_type;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957350auY c957350auY = new C957350auY();
        Companion = c957350auY;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("font_type", 1, c260330A2a, null);
        meta_font_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("font_size", 2, c260330A2a, null);
        meta_font_size = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("font_style", 3, c260330A2a, null);
        meta_font_style = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("font_color", 4, C260390A2g.LIZJ, null);
        meta_font_color = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        ProfileTextFormat__ProtoDecoder$Companion$META$1 profileTextFormat__ProtoDecoder$Companion$META$1 = new ProfileTextFormat__ProtoDecoder$Companion$META$1(c957350auY);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.TextFormat");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileTextFormat.class, c21247617yh, arrayList, profileTextFormat__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileTextFormat decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957350auY.LIZ(flexDataNode);
    }
}
