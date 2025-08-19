package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0AJL;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ListTag__ProtoDecoder implements IProtoDecoder<ListTag> {
    public static final C0AJL Companion;
    public static final InterfaceC21248117ym<ListTag> META;
    public static final InterfaceC21252217zR meta_ecom_fans_club_tag;
    public static final InterfaceC21252217zR meta_ecom_view_tag;
    public static final InterfaceC21252217zR meta_fans_club_tag;
    public static final InterfaceC21252217zR meta_fans_tag;
    public static final InterfaceC21252217zR meta_friend_tag;
    public static final InterfaceC21252217zR meta_honor_level_tag;
    public static final InterfaceC21252217zR meta_list_tag_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_ecom_fans_club_tag$_anonymous_$3() {
        ListTag_ListTagEcomFansClubContent__ProtoDecoder.Companion.getClass();
        return ListTag_ListTagEcomFansClubContent__ProtoDecoder.META;
    }

    public static final Type meta_ecom_view_tag$_anonymous_() {
        ListTag_ListTagEcomViewContent__ProtoDecoder.Companion.getClass();
        return ListTag_ListTagEcomViewContent__ProtoDecoder.META;
    }

    public static final Type meta_fans_club_tag$_anonymous_$1() {
        ListTag_ListTagFansClubContent__ProtoDecoder.Companion.getClass();
        return ListTag_ListTagFansClubContent__ProtoDecoder.META;
    }

    public static final Type meta_fans_tag$_anonymous_$0() {
        ListTag_ListTagFansContent__ProtoDecoder.Companion.getClass();
        return ListTag_ListTagFansContent__ProtoDecoder.META;
    }

    public static final Type meta_friend_tag$_anonymous_$4() {
        ListTag_ListTagFriendContent__ProtoDecoder.Companion.getClass();
        return ListTag_ListTagFriendContent__ProtoDecoder.META;
    }

    public static final Type meta_honor_level_tag$_anonymous_$2() {
        ListTag_ListTagHonorLevelContent__ProtoDecoder.Companion.getClass();
        return ListTag_ListTagHonorLevelContent__ProtoDecoder.META;
    }

    static {
        C0AJL c0ajl = new C0AJL();
        Companion = c0ajl;
        C21247917yk c21247917yk = new C21247917yk("ecom_view_tag", 6, new C21247617yh("webcast.data.ListTagEcomViewContent"), new AObjectS15S0000000_5(60));
        meta_ecom_view_tag = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fans_tag", 5, new C21247617yh("webcast.data.ListTagFansContent"), new AObjectS15S0000000_5(62));
        meta_fans_tag = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("fans_club_tag", 2, new C21247617yh("webcast.data.ListTagFansClubContent"), new AObjectS15S0000000_5(64));
        meta_fans_club_tag = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("list_tag_type", 1, C260330A2a.LIZJ, null);
        meta_list_tag_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("honor_level_tag", 3, new C21247617yh("webcast.data.ListTagHonorLevelContent"), new AObjectS15S0000000_5(66));
        meta_honor_level_tag = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("ecom_fans_club_tag", 7, new C21247617yh("webcast.data.ListTagEcomFansClubContent"), new AObjectS15S0000000_5(68));
        meta_ecom_fans_club_tag = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("friend_tag", 4, new C21247617yh("webcast.data.ListTagFriendContent"), new AObjectS15S0000000_5(70));
        meta_friend_tag = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk7, c21247917yk3, c21247917yk5, c21247917yk6};
        ListTag__ProtoDecoder$Companion$META$1 listTag__ProtoDecoder$Companion$META$1 = new ListTag__ProtoDecoder$Companion$META$1(c0ajl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ListTag");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(ListTag.class, c21247617yh, arrayList, arrayList2, listTag__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ListTag decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AJL.LIZ(flexDataNode);
    }
}
