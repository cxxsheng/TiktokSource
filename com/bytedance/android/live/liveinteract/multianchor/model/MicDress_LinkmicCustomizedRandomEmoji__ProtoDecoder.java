package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C0A2Z;
import X.C0ANX;
import X.C0ANY;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder implements IProtoDecoder<C0ANY> {
    public static final C0ANX Companion;
    public static final InterfaceC21248117ym<C0ANY> META;
    public static final InterfaceC21252217zR meta_emoji_displayd_dynamic_image;
    public static final InterfaceC21252217zR meta_emoji_status_image;
    public static final InterfaceC21252217zR meta_random_num;
    public static final InterfaceC21252217zR meta_refresh_timestamp;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_trigger_reason;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_emoji_displayd_dynamic_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_emoji_status_image$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0ANX c0anx = new C0ANX();
        Companion = c0anx;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("refresh_timestamp", 2, c0a2z, null);
        meta_refresh_timestamp = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("emoji_displayd_dynamic_image", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(26));
        meta_emoji_displayd_dynamic_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("status", 1, C260330A2a.LIZJ, null);
        meta_status = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("trigger_reason", 7, C260390A2g.LIZJ, null);
        meta_trigger_reason = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("emoji_status_image", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(27));
        meta_emoji_status_image = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("type", 6, c0a2z, null);
        meta_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("random_num", 5, c0a2z, null);
        meta_random_num = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk7, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk3};
        MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder$Companion$META$1 micDress_LinkmicCustomizedRandomEmoji__ProtoDecoder$Companion$META$1 = new MicDress_LinkmicCustomizedRandomEmoji__ProtoDecoder$Companion$META$1(c0anx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicCustomizedRandomEmoji");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C0ANY.class, c21247617yh, arrayList, micDress_LinkmicCustomizedRandomEmoji__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANY decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANX.LIZ(flexDataNode);
    }
}
