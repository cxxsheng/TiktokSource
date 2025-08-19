package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C956980atx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileCustomSkin_BgUI__ProtoDecoder implements IProtoDecoder<ProfileCustomSkin.BgUI> {
    public static final C956980atx Companion;
    public static final InterfaceC21248117ym<ProfileCustomSkin.BgUI> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_extend_top_border;
    public static final InterfaceC21252217zR meta_overall_image;
    public static final InterfaceC21252217zR meta_right_image;
    public static final InterfaceC21252217zR meta_split_line_color;
    public static final InterfaceC21252217zR meta_top_border;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C956980atx c956980atx = new C956980atx();
        Companion = c956980atx;
        C21247917yk c21247917yk = new C21247917yk("overall_image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(241));
        meta_overall_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("top_border", 2, new C21247617yh("webcast.im.FlexImageStruct"), AFLambdaS301S0000000_5.get$arr$(348));
        meta_top_border = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("right_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(242));
        meta_right_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("color", 4, new C21247617yh("webcast.api.user.ProfileSkin.Skin.GradientColor"), AFLambdaS320S0000000_22.get$arr$(239));
        meta_color = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("split_line_color", 5, C260390A2g.LIZJ, null);
        meta_split_line_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("extend_top_border", 6, new C21247617yh("webcast.api.user.ProfileSkin.Skin.ExtendTopBorder"), AFLambdaS320S0000000_22.get$arr$(ReportExperiment.MASK_REPORT));
        meta_extend_top_border = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk, c21247917yk6};
        ProfileCustomSkin_BgUI__ProtoDecoder$Companion$META$1 profileCustomSkin_BgUI__ProtoDecoder$Companion$META$1 = new ProfileCustomSkin_BgUI__ProtoDecoder$Companion$META$1(c956980atx);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileSkin.Skin.BgUI");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ProfileCustomSkin.BgUI.class, c21247617yh, arrayList, profileCustomSkin_BgUI__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileCustomSkin.BgUI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C956980atx.LIZ(flexDataNode);
    }
}
