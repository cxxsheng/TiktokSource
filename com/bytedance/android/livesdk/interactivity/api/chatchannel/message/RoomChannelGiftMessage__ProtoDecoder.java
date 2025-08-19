package com.bytedance.android.livesdk.interactivity.api.chatchannel.message;

import X.C1579470r5y;
import X.C1579930r6i;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelGiftMessage__ProtoDecoder implements IProtoDecoder<C1579470r5y> {
    public static final C1579930r6i Companion;
    public static final InterfaceC21248117ym<C1579470r5y> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_rtf_content;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754637797171L;

    static {
        C1579930r6i c1579930r6i = new C1579930r6i();
        Companion = c1579930r6i;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS350S0000000_52.get$arr$(134));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rtf_content", 3, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(133));
        meta_rtf_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(219));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        RoomChannelGiftMessage__ProtoDecoder$Companion$META$1 roomChannelGiftMessage__ProtoDecoder$Companion$META$1 = new RoomChannelGiftMessage__ProtoDecoder$Companion$META$1(c1579930r6i);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomChannelGiftMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1579470r5y.class, c21247617yh, arrayList, roomChannelGiftMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1579470r5y decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1579930r6i.LIZ(flexDataNode);
    }
}
