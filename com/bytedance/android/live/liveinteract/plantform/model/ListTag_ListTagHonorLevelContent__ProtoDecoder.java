package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AJN;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.plantform.model.ListTag;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListTag_ListTagHonorLevelContent__ProtoDecoder implements IProtoDecoder<ListTag.ListTagHonorLevelContent> {
    public static final C0AJN Companion;
    public static final InterfaceC21248117ym<ListTag.ListTagHonorLevelContent> META;
    public static final InterfaceC21252217zR meta_new_im_icon_with_level;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_new_im_icon_with_level$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0AJN c0ajn = new C0AJN();
        Companion = c0ajn;
        C21247917yk c21247917yk = new C21247917yk("new_im_icon_with_level", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(57));
        meta_new_im_icon_with_level = c21247917yk;
        ListTag_ListTagHonorLevelContent__ProtoDecoder$Companion$META$1 listTag_ListTagHonorLevelContent__ProtoDecoder$Companion$META$1 = new ListTag_ListTagHonorLevelContent__ProtoDecoder$Companion$META$1(c0ajn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListTagHonorLevelContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(ListTag.ListTagHonorLevelContent.class, c21247617yh, arrayList, arrayList2, listTag_ListTagHonorLevelContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListTag.ListTagHonorLevelContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJN.LIZ(flexDataNode);
    }
}
