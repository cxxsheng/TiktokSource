package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2597709zw;
import X.C2598009zz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LikeCount__ProtoDecoder implements IProtoDecoder<C2598009zz> {
    public static final C2597709zw Companion;
    public static final InterfaceC21248117ym<C2598009zz> META;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2597709zw c2597709zw = new C2597709zw();
        Companion = c2597709zw;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("count", 1, c0a2z, null);
        meta_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("version", 2, c0a2z, null);
        meta_version = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        LikeCount__ProtoDecoder$Companion$META$1 likeCount__ProtoDecoder$Companion$META$1 = new LikeCount__ProtoDecoder$Companion$META$1(c2597709zw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatLikeCount");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2598009zz.class, c21247617yh, arrayList, likeCount__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2598009zz decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2597709zw.LIZ(flexDataNode);
    }
}
