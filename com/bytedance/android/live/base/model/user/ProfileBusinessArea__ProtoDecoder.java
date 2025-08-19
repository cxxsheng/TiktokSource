package com.bytedance.android.live.base.model.user;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C955960asJ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileBusinessArea__ProtoDecoder implements IProtoDecoder<ProfileBusinessArea> {
    public static final C955960asJ Companion;
    public static final InterfaceC21248117ym<ProfileBusinessArea> META;
    public static final InterfaceC21252217zR meta_bottom_banner_list;
    public static final InterfaceC21252217zR meta_bottom_element_list;
    public static final InterfaceC21252217zR meta_exhibition_banner;
    public static final InterfaceC21252217zR meta_group_live_banner;
    public static final InterfaceC21252217zR meta_resident_guest_banner;
    public static final InterfaceC21252217zR meta_top_element_list;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C955960asJ c955960asJ = new C955960asJ();
        Companion = c955960asJ;
        C21247917yk c21247917yk = new C21247917yk("top_element_list", 1, new C1607280rop(new C21247617yh("webcast.api.user.HonorWallElement")), AFLambdaS320S0000000_22.get$arr$(237));
        meta_top_element_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("exhibition_banner", 3, new C21247617yh("webcast.api.user.GiftExhibitionBanner"), AFLambdaS320S0000000_22.get$arr$(234));
        meta_exhibition_banner = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bottom_element_list", 2, new C1607280rop(new C21247617yh("webcast.api.user.HonorWallElement")), AFLambdaS320S0000000_22.get$arr$(233));
        meta_bottom_element_list = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("group_live_banner", 4, new C21247617yh("webcast.api.user.GroupLiveBanner"), AFLambdaS320S0000000_22.get$arr$(235));
        meta_group_live_banner = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("resident_guest_banner", 6, new C21247617yh("webcast.api.user.ResidentGuestBanner"), AFLambdaS320S0000000_22.get$arr$(236));
        meta_resident_guest_banner = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("bottom_banner_list", 5, new C1607280rop(new C21247617yh("webcast.api.user.HonorWallElement")), AFLambdaS320S0000000_22.get$arr$(232));
        meta_bottom_banner_list = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk};
        ProfileBusinessArea__ProtoDecoder$Companion$META$1 profileBusinessArea__ProtoDecoder$Companion$META$1 = new ProfileBusinessArea__ProtoDecoder$Companion$META$1(c955960asJ);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileBusinessArea");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(ProfileBusinessArea.class, c21247617yh, arrayList, profileBusinessArea__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileBusinessArea decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C955960asJ.LIZ(flexDataNode);
    }
}
