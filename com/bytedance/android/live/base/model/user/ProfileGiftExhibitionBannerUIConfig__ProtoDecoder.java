package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C954660aqD;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileGiftExhibitionBannerUIConfig__ProtoDecoder implements IProtoDecoder<ProfileGiftExhibitionBannerUIConfig> {
    public static final C954660aqD Companion;
    public static final InterfaceC21248117ym<ProfileGiftExhibitionBannerUIConfig> META;
    public static final InterfaceC21252217zR meta_background_icon;
    public static final InterfaceC21252217zR meta_border_color;
    public static final InterfaceC21252217zR meta_gradient_color;
    public static final InterfaceC21252217zR meta_text_color;
    public static final InterfaceC21252217zR meta_text_color_v3;
    public static final InterfaceC21252217zR meta_title_color_v3;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954660aqD c954660aqD = new C954660aqD();
        Companion = c954660aqD;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text_color", 1, c260390A2g, null);
        meta_text_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gradient_color", 2, new C1607280rop(c260390A2g), null);
        meta_gradient_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("background_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(260));
        meta_background_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("border_color", 4, c260390A2g, null);
        meta_border_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("title_color_v3", 5, c260390A2g, null);
        meta_title_color_v3 = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("text_color_v3", 6, c260390A2g, null);
        meta_text_color_v3 = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4, c21247917yk5};
        ProfileGiftExhibitionBannerUIConfig__ProtoDecoder$Companion$META$1 profileGiftExhibitionBannerUIConfig__ProtoDecoder$Companion$META$1 = new ProfileGiftExhibitionBannerUIConfig__ProtoDecoder$Companion$META$1(c954660aqD);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.GiftExhibitionBanner.UIConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ProfileGiftExhibitionBannerUIConfig.class, c21247617yh, arrayList, profileGiftExhibitionBannerUIConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileGiftExhibitionBannerUIConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954660aqD.LIZ(flexDataNode);
    }
}
