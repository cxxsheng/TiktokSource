package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C955750ary;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileUpperArea__ProtoDecoder implements IProtoDecoder<ProfileUpperArea> {
    public static final C955750ary Companion;
    public static final InterfaceC21248117ym<ProfileUpperArea> META;
    public static final InterfaceC21252217zR meta_carousel;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C955750ary c955750ary = new C955750ary();
        Companion = c955750ary;
        C21247917yk c21247917yk = new C21247917yk("carousel", 1, new C21247617yh("webcast.data.MyLiveCarouselItem"), AFLambdaS320S0000000_22.get$arr$(283));
        meta_carousel = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ProfileUpperArea__ProtoDecoder$Companion$META$1 profileUpperArea__ProtoDecoder$Companion$META$1 = new ProfileUpperArea__ProtoDecoder$Companion$META$1(c955750ary);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.ProfileUpperArea");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ProfileUpperArea.class, c21247617yh, arrayList, profileUpperArea__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ProfileUpperArea decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C955750ary.LIZ(flexDataNode);
    }
}
