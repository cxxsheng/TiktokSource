package com.bytedance.android.livesdk.interactivity.comment.share.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2581509xK;
import X.C2581609xL;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ItemShareListResponseData__ProtoDecoder implements IProtoDecoder<C2581609xL> {
    public static final C2581509xK Companion;
    public static final InterfaceC21248117ym<C2581609xL> META;
    public static final InterfaceC21252217zR meta_share_data_list;
    public final long __Kcp__timeStamp = 1754645393543L;

    static {
        C2581509xK c2581509xK = new C2581509xK();
        Companion = c2581509xK;
        C21247917yk c21247917yk = new C21247917yk("share_data_list", 1, new C1607280rop(new C21247617yh("webcast.api.interaction.ItemShareListResponse.ShareData")), AFLambdaS301S0000000_5.get$arr$(1108));
        meta_share_data_list = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ItemShareListResponseData__ProtoDecoder$Companion$META$1 itemShareListResponseData__ProtoDecoder$Companion$META$1 = new ItemShareListResponseData__ProtoDecoder$Companion$META$1(c2581509xK);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.interaction.ItemShareListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C2581609xL.class, c21247617yh, arrayList, itemShareListResponseData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2581609xL decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2581509xK.LIZ(flexDataNode);
    }
}
