package com.bytedance.android.live.base.model.follow;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263830AFm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PlaceHolder__ProtoDecoder implements IProtoDecoder<PlaceHolder> {
    public static final C263830AFm Companion;
    public static final InterfaceC21248117ym<PlaceHolder> META;
    public static final InterfaceC21252217zR meta_msg;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263830AFm c263830AFm = new C263830AFm();
        Companion = c263830AFm;
        C21247917yk c21247917yk = new C21247917yk("msg", 2, C260390A2g.LIZJ, null);
        meta_msg = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 1, C0A2Z.LIZJ, null);
        meta_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        PlaceHolder__ProtoDecoder$Companion$META$1 placeHolder__ProtoDecoder$Companion$META$1 = new PlaceHolder__ProtoDecoder$Companion$META$1(c263830AFm);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.Placeholder");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(PlaceHolder.class, c21247617yh, arrayList, placeHolder__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PlaceHolder decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263830AFm.LIZ(flexDataNode);
    }
}
