package com.bytedance.android.live.broadcast.api.model;

import X.C1448410nga;
import X.C1463620o57;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorPermissionResponse__ProtoDecoder implements IProtoDecoder<C1448410nga> {
    public static final C1463620o57 Companion;
    public static final InterfaceC21248117ym<C1448410nga> META;
    public static final InterfaceC21252217zR meta_apply_detail;
    public static final InterfaceC21252217zR meta_apply_status;
    public static final InterfaceC21252217zR meta_desc;
    public final long __Kcp__timeStamp = 1754645394370L;

    static {
        C1463620o57 c1463620o57 = new C1463620o57();
        Companion = c1463620o57;
        C21247917yk c21247917yk = new C21247917yk("apply_status", 1, C260330A2a.LIZJ, null);
        meta_apply_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("apply_detail", 3, new C21247617yh("webcast.api.anchor.AnchorPermissionStatusResponse.ApplyDetail"), AFLambdaS328S0000000_30.get$arr$(21));
        meta_apply_detail = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("desc", 2, C260390A2g.LIZJ, null);
        meta_desc = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AnchorPermissionResponse__ProtoDecoder$Companion$META$1 anchorPermissionResponse__ProtoDecoder$Companion$META$1 = new AnchorPermissionResponse__ProtoDecoder$Companion$META$1(c1463620o57);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.anchor.AnchorPermissionStatusResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1448410nga.class, c21247617yh, arrayList, anchorPermissionResponse__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1448410nga decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1463620o57.LIZ(flexDataNode);
    }
}
