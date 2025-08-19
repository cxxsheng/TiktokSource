package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C957250auO;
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
public final class ProfileCustomSkin_BgUIWebp__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin.BgUIWebp> {
    public static final C957250auO Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin.BgUIWebp> META;
    public static final InterfaceC21252217zR meta_overall_image;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957250auO c957250auO = new C957250auO();
        Companion = c957250auO;
        C21247917yk c21247917yk = new C21247917yk("overall_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(238));
        meta_overall_image = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ProfileCustomSkin_BgUIWebp__ProtoDecoder$Companion$META$1 profileCustomSkin_BgUIWebp__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin_BgUIWebp__ProtoDecoder$Companion$META$1(c957250auO);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin.BgUIWebp");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ProfileCustomSkin.BgUIWebp.class, c21247617yh, arrayList, profileCustomSkin_BgUIWebp__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin.BgUIWebp decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957250auO.LIZ(flexDataNode);
    }
}
