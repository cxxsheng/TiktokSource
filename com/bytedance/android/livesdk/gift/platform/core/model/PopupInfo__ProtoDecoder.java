package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C1644480smp;
import X.C1644490smq;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS39S0000000_32;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PopupInfo__ProtoDecoder implements IProtoDecoder<C1644490smq> {
    public static final C1644480smp Companion;
    public static final InterfaceC21248117ym<C1644490smq> META;
    public static final InterfaceC21252217zR meta_pop_up_button_img;
    public static final InterfaceC21252217zR meta_pop_up_img;
    public static final InterfaceC21252217zR meta_pop_up_text;
    public static final InterfaceC21252217zR meta_scheme_url;
    public final long __Kcp__timeStamp = 1754540382548L;

    public static final Type meta_pop_up_button_img$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_pop_up_img$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_pop_up_text$_anonymous_() {
        return C21247217yd.LIZJ(IText.class);
    }

    static {
        C1644480smp c1644480smp = new C1644480smp();
        Companion = c1644480smp;
        C21247917yk c21247917yk = new C21247917yk("scheme_url", 4, C260390A2g.LIZJ, null);
        meta_scheme_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pop_up_text", 2, new C21247617yh("webcast.data.Text"), new AObjectS39S0000000_32(53));
        meta_pop_up_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("pop_up_button_img", 3, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(54));
        meta_pop_up_button_img = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("pop_up_img", 1, new C21247617yh("webcast.data.Image"), new AObjectS39S0000000_32(56));
        meta_pop_up_img = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        PopupInfo__ProtoDecoder$Companion$META$1 popupInfo__ProtoDecoder$Companion$META$1 = new PopupInfo__ProtoDecoder$Companion$META$1(c1644480smp);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.PopupInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C1644490smq.class, c21247617yh, arrayList, popupInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1644490smq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1644480smp.LIZ(flexDataNode);
    }
}
