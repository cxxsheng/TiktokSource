package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C957690av6;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin.SecondaryButtonUI> {
    public static final C957690av6 Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin.SecondaryButtonUI> META;
    public static final InterfaceC21252217zR meta_background_color;
    public static final InterfaceC21252217zR meta_border_color;
    public static final InterfaceC21252217zR meta_icon_color;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C957690av6 c957690av6 = new C957690av6();
        Companion = c957690av6;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("icon_color", 1, c260390A2g, null);
        meta_icon_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("border_color", 2, c260390A2g, null);
        meta_border_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("background_color", 3, c260390A2g, null);
        meta_background_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder$Companion$META$1 profileCustomSkin_SecondaryButtonUI__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin_SecondaryButtonUI__ProtoDecoder$Companion$META$1(c957690av6);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin.SecondaryButtonUI");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(ProfileCustomSkin.SecondaryButtonUI.class, c21247617yh, arrayList, profileCustomSkin_SecondaryButtonUI__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin.SecondaryButtonUI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C957690av6.LIZ(flexDataNode);
    }
}
