package com.bytedance.android.live.base.model.user;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C954250apY;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileTagContent__ProtoDecoder implements IProtoDecoder<ProfileTagContent> {
    public static final C954250apY Companion;
    public static final InterfaceC21248117ym<ProfileTagContent> META;
    public static final InterfaceC21252217zR meta_bg_color;
    public static final InterfaceC21252217zR meta_click_buried_point;
    public static final InterfaceC21252217zR meta_click_buried_point_params;
    public static final InterfaceC21252217zR meta_click_hide_profile;
    public static final InterfaceC21252217zR meta_is_bg_picture;
    public static final InterfaceC21252217zR meta_is_click_tag;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_show_buried_point;
    public static final InterfaceC21252217zR meta_show_buried_point_params;
    public static final InterfaceC21252217zR meta_tag_content;
    public static final InterfaceC21252217zR meta_tag_name;
    public static final InterfaceC21252217zR meta_tag_type;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C954250apY c954250apY = new C954250apY();
        Companion = c954250apY;
        C21247917yk c21247917yk = new C21247917yk("tag_type", 2, C0A2Z.LIZJ, null);
        meta_tag_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("bg_color", 1, new C21247617yh("webcast.api.user.BgColor"), AFLambdaS320S0000000_22.get$arr$(275));
        meta_bg_color = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("is_bg_picture", 3, c260360A2d, null);
        meta_is_bg_picture = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tag_content", 4, new C21247617yh("webcast.data.Text"), AFLambdaS320S0000000_22.get$arr$(276));
        meta_tag_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_click_tag", 5, c260360A2d, null);
        meta_is_click_tag = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("schema", 6, c260390A2g, null);
        meta_schema = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("click_buried_point", 7, c260390A2g, null);
        meta_click_buried_point = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("click_buried_point_params", 8, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_click_buried_point_params = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("show_buried_point", 9, c260390A2g, null);
        meta_show_buried_point = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("show_buried_point_params", 10, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_show_buried_point_params = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("click_hide_profile", 11, c260360A2d, null);
        meta_click_hide_profile = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("tag_name", 12, c260390A2g, null);
        meta_tag_name = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk10, c21247917yk7, c21247917yk8, c21247917yk9, c21247917yk, c21247917yk3, c21247917yk12, c21247917yk11};
        ProfileTagContent__ProtoDecoder$Companion$META$1 profileTagContent__ProtoDecoder$Companion$META$1 = new ProfileTagContent__ProtoDecoder$Companion$META$1(c954250apY);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileTagContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(ProfileTagContent.class, c21247617yh, arrayList, profileTagContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileTagContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C954250apY.LIZ(flexDataNode);
    }
}
