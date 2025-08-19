package com.bytedance.android.livesdk.interactivity.api.like.model;

import X.C1583880rD5;
import X.C1583890rD6;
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
public final class DoubleLikeSyncData__ProtoDecoder implements IProtoDecoder<C1583890rD6> {
    public static final C1583880rD5 Companion;
    public static final InterfaceC21248117ym<C1583890rD6> META;
    public static final InterfaceC21252217zR meta_doubleLikeStatus;
    public static final InterfaceC21252217zR meta_normal_display_text;
    public static final InterfaceC21252217zR meta_self_display_text;
    public final long __Kcp__timeStamp = 1754645339379L;

    static {
        C1583880rD5 c1583880rD5 = new C1583880rD5();
        Companion = c1583880rD5;
        C21247917yk c21247917yk = new C21247917yk("normal_display_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(141));
        meta_normal_display_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("self_display_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS350S0000000_52.get$arr$(142));
        meta_self_display_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("doubleLikeStatus", 1, new C21247617yh("webcast.im.DoubleLikeDetailV2"), AFLambdaS330S0000000_32.get$arr$(250));
        meta_doubleLikeStatus = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        DoubleLikeSyncData__ProtoDecoder$Companion$META$1 doubleLikeSyncData__ProtoDecoder$Companion$META$1 = new DoubleLikeSyncData__ProtoDecoder$Companion$META$1(c1583880rD5);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DoubleLikeSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1583890rD6.class, c21247617yh, arrayList, doubleLikeSyncData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1583890rD6 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1583880rD5.LIZ(flexDataNode);
    }
}
