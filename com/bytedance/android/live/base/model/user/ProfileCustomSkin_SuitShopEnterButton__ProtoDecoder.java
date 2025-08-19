package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C955790as2;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin.SuitShopEnterButton> {
    public static final C955790as2 Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin.SuitShopEnterButton> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_text_color;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C955790as2 c955790as2 = new C955790as2();
        Companion = c955790as2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        meta_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text_color", 2, c260390A2g, null);
        meta_text_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bg_color", 3, c260390A2g, null);
        meta_bg_color = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema", 4, c260390A2g, null);
        meta_schema = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk, c21247917yk2};
        ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder$Companion$META$1 profileCustomSkin_SuitShopEnterButton__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin_SuitShopEnterButton__ProtoDecoder$Companion$META$1(c955790as2);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin.SuitShopEnterButton");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(ProfileCustomSkin.SuitShopEnterButton.class, c21247617yh, arrayList, profileCustomSkin_SuitShopEnterButton__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin.SuitShopEnterButton decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C955790as2.LIZ(flexDataNode);
    }
}
