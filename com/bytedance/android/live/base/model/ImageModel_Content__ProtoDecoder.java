package com.bytedance.android.live.base.model;

import X.C0A2Z;
import X.C0AQX;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ImageModel_Content__ProtoDecoder implements IProtoDecoder<ImageModel.Content> {
    public static final C0AQX Companion;
    public static final InterfaceC21248117ym<ImageModel.Content> META;
    public static final InterfaceC21252217zR meta_alternative_text;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0AQX c0aqx = new C0AQX();
        Companion = c0aqx;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("font_color", 2, c260390A2g, null);
        meta_font_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("alternative_text", 4, c260390A2g, null);
        meta_alternative_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("level", 3, C0A2Z.LIZJ, null);
        meta_level = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        ImageModel_Content__ProtoDecoder$Companion$META$1 imageModel_Content__ProtoDecoder$Companion$META$1 = new ImageModel_Content__ProtoDecoder$Companion$META$1(c0aqx);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Image.Content");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(ImageModel.Content.class, c21247617yh, arrayList, arrayList2, imageModel_Content__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ImageModel.Content decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AQX.LIZ(flexDataNode);
    }
}
