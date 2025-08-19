package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0AGQ;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OpenGameConfig__ProtoDecoder implements IProtoDecoder<OpenGameConfig> {
    public static final C0AGQ Companion;
    public static final InterfaceC21248117ym<OpenGameConfig> META;
    public static final InterfaceC21252217zR meta_app_extra;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_game_title;
    public static final InterfaceC21252217zR meta_icon_image;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGQ c0agq = new C0AGQ();
        Companion = c0agq;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, c260390A2g, null);
        meta_app_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("app_extra", 2, c260390A2g, null);
        meta_app_extra = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(602));
        meta_icon_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("game_title", 4, c260390A2g, null);
        meta_game_title = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        OpenGameConfig__ProtoDecoder$Companion$META$1 openGameConfig__ProtoDecoder$Companion$META$1 = new OpenGameConfig__ProtoDecoder$Companion$META$1(c0agq);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OpenGameConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(OpenGameConfig.class, c21247617yh, arrayList, arrayList2, openGameConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public OpenGameConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGQ.LIZ(flexDataNode);
    }
}
