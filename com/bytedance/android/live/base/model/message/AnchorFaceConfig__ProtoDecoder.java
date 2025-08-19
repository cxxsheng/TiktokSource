package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2597409zt;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorFaceConfig__ProtoDecoder implements IProtoDecoder<AnchorFaceConfig> {
    public static final C2597409zt Companion;
    public static final InterfaceC21248117ym<AnchorFaceConfig> META;
    public static final InterfaceC21252217zR meta_contour_enable;
    public static final InterfaceC21252217zR meta_frequency;
    public static final InterfaceC21252217zR meta_user_count;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2597409zt c2597409zt = new C2597409zt();
        Companion = c2597409zt;
        C21247917yk c21247917yk = new C21247917yk("contour_enable", 1, C260360A2d.LIZJ, null);
        meta_contour_enable = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("frequency", 2, c0a2z, null);
        meta_frequency = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_count", 3, c0a2z, null);
        meta_user_count = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AnchorFaceConfig__ProtoDecoder$Companion$META$1 anchorFaceConfig__ProtoDecoder$Companion$META$1 = new AnchorFaceConfig__ProtoDecoder$Companion$META$1(c2597409zt);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorFaceConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(AnchorFaceConfig.class, c21247617yh, arrayList, anchorFaceConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorFaceConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2597409zt.LIZ(flexDataNode);
    }
}
