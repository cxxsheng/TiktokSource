package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C1607280rop;
import X.C1607300ror;
import X.C1644150smI;
import X.C1644300smX;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SpeedyGiftPopupInfo__ProtoDecoder implements IProtoDecoder<C1644150smI> {
    public static final C1644300smX Companion;
    public static final InterfaceC21248117ym<C1644150smI> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_pop_up_info;
    public static final InterfaceC21252217zR meta_toolbar_icon_dynamic;
    public static final InterfaceC21252217zR meta_toolbar_icon_scheme_url;
    public static final InterfaceC21252217zR meta_toolbar_icon_static;
    public final long __Kcp__timeStamp = 1754540382548L;

    public static final Type meta_toolbar_icon_dynamic$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_toolbar_icon_static$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_pop_up_info$_anonymous_$1() {
        PopupInfo__ProtoDecoder.Companion.getClass();
        return PopupInfo__ProtoDecoder.META;
    }

    static {
        C1644300smX c1644300smX = new C1644300smX();
        Companion = c1644300smX;
        C21247917yk c21247917yk = new C21247917yk("toolbar_icon_dynamic", 1, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(61));
        meta_toolbar_icon_dynamic = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("toolbar_icon_scheme_url", 3, c260390A2g, null);
        meta_toolbar_icon_scheme_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("toolbar_icon_static", 2, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(63));
        meta_toolbar_icon_static = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pop_up_info", 4, new C1607280rop(new C21247617yh("webcast.api.gift.PopupInfo")), new AObjectS39S0000000_32(64));
        meta_pop_up_info = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk5};
        SpeedyGiftPopupInfo__ProtoDecoder$Companion$META$1 speedyGiftPopupInfo__ProtoDecoder$Companion$META$1 = new SpeedyGiftPopupInfo__ProtoDecoder$Companion$META$1(c1644300smX);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.SpeedyGiftPopupInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C1644150smI.class, c21247617yh, arrayList, speedyGiftPopupInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1644150smI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1644300smX.LIZ(flexDataNode);
    }
}
