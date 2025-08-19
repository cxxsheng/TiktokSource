package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C957880avP;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileCustomSkin_ExtendTopBorder__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin.ExtendTopBorder> {
    public static final C957880avP Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin.ExtendTopBorder> META;
    public static final InterfaceC21252217zR meta_overlay_image;
    public static final InterfaceC21252217zR meta_overlay_pic_type;
    public static final InterfaceC21252217zR meta_overlay_webp_enter;
    public static final InterfaceC21252217zR meta_overlay_webp_loop;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957880avP c957880avP = new C957880avP();
        Companion = c957880avP;
        C21247917yk c21247917yk = new C21247917yk("overlay_pic_type", 1, C260330A2a.LIZJ, null);
        meta_overlay_pic_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("overlay_image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(243));
        meta_overlay_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("overlay_webp_enter", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(244));
        meta_overlay_webp_enter = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("overlay_webp_loop", 4, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(245));
        meta_overlay_webp_loop = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        ProfileCustomSkin_ExtendTopBorder__ProtoDecoder$Companion$META$1 profileCustomSkin_ExtendTopBorder__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin_ExtendTopBorder__ProtoDecoder$Companion$META$1(c957880avP);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin.ExtendTopBorder");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileCustomSkin.ExtendTopBorder.class, c21247617yh, arrayList, profileCustomSkin_ExtendTopBorder__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin.ExtendTopBorder decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957880avP.LIZ(flexDataNode);
    }
}
