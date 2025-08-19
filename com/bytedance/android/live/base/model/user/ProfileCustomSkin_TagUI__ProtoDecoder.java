package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957700av7;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileCustomSkin_TagUI__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin.TagUI> {
    public static final C957700av7 Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin.TagUI> META;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_word_color;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957700av7 c957700av7 = new C957700av7();
        Companion = c957700av7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("word_color", 1, c260390A2g, null);
        meta_word_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("background_color", 2, c260390A2g, null);
        meta_background_color = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ProfileCustomSkin_TagUI__ProtoDecoder$Companion$META$1 profileCustomSkin_TagUI__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin_TagUI__ProtoDecoder$Companion$META$1(c957700av7);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin.TagUI");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(ProfileCustomSkin.TagUI.class, c21247617yh, arrayList, profileCustomSkin_TagUI__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin.TagUI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957700av7.LIZ(flexDataNode);
    }
}
