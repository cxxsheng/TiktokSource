package com.bytedance.android.live.base.model.user;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C955740arx;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DressSuitInfo__ProtoDecoder implements IProtoDecoder<DressSuitInfo> {
    public static final C955740arx Companion;
    public static final InterfaceC21248117ym<DressSuitInfo> META;
    public static final InterfaceC21252217zR meta_badge;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_suit_id;
    public static final InterfaceC21252217zR meta_user_suit_id;
    public final long __Kcp__timeStamp = 1754645359118L;

    static {
        C955740arx c955740arx = new C955740arx();
        Companion = c955740arx;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 2, c260390A2g, null);
        meta_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("badge", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(163));
        meta_badge = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("suit_id", 4, c260390A2g, null);
        meta_suit_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("user_suit_id", 5, c260390A2g, null);
        meta_user_suit_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(Scene.SCENE_SERVICE, 6, C260330A2a.LIZJ, null);
        meta_scene = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 8, c260390A2g, null);
        meta_extra = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk6};
        DressSuitInfo__ProtoDecoder$Companion$META$1 dressSuitInfo__ProtoDecoder$Companion$META$1 = new DressSuitInfo__ProtoDecoder$Companion$META$1(c955740arx);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.DressSuitInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(DressSuitInfo.class, c21247617yh, arrayList, dressSuitInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DressSuitInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C955740arx.LIZ(flexDataNode);
    }
}
