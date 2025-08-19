package com.bytedance.android.livesdk.interactivity.comment.share.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2581909xO;
import X.C2582009xP;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ItemShareResponseData__ProtoDecoder implements IProtoDecoder<C2582009xP> {
    public static final C2581909xO Companion;
    public static final InterfaceC21248117ym<C2582009xP> META;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_item_style;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_public_area_common;
    public final long __Kcp__timeStamp = 1754645393543L;

    static {
        C2581909xO c2581909xO = new C2581909xO();
        Companion = c2581909xO;
        C21247917yk c21247917yk = new C21247917yk("msg_id", 4, C0A2Z.LIZJ, null);
        meta_msg_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("display_text", 1, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1109));
        meta_display_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("public_area_common", 3, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1111));
        meta_public_area_common = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("item_style", 2, new C21247617yh("webcast.data.ShareItemStyle"), AFLambdaS301S0000000_5.get$arr$(1110));
        meta_item_style = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        ItemShareResponseData__ProtoDecoder$Companion$META$1 itemShareResponseData__ProtoDecoder$Companion$META$1 = new ItemShareResponseData__ProtoDecoder$Companion$META$1(c2581909xO);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.ItemShareResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2582009xP.class, c21247617yh, arrayList, itemShareResponseData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2582009xP decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2581909xO.LIZ(flexDataNode);
    }
}
