package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AJP;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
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
public final class ListTag_ListTagEcomFansClubContent__ProtoDecoder implements IProtoDecoder<ListTag.ListTagEcomFansClubContent> {
    public static final C0AJP Companion;
    public static final InterfaceC21248117ym<ListTag.ListTagEcomFansClubContent> META;
    public static final InterfaceC21252217zR meta_club_name;
    public static final InterfaceC21252217zR meta_ecom_fans_club_tag;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_ecom_fans_club_tag$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0AJP c0ajp = new C0AJP();
        Companion = c0ajp;
        C21247917yk c21247917yk = new C21247917yk("ecom_fans_club_tag", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(43));
        meta_ecom_fans_club_tag = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("club_name", 2, C260390A2g.LIZJ, null);
        meta_club_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        ListTag_ListTagEcomFansClubContent__ProtoDecoder$Companion$META$1 listTag_ListTagEcomFansClubContent__ProtoDecoder$Companion$META$1 = new ListTag_ListTagEcomFansClubContent__ProtoDecoder$Companion$META$1(c0ajp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListTagEcomFansClubContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ListTag.ListTagEcomFansClubContent.class, c21247617yh, arrayList, arrayList2, listTag_ListTagEcomFansClubContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListTag.ListTagEcomFansClubContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJP.LIZ(flexDataNode);
    }
}
