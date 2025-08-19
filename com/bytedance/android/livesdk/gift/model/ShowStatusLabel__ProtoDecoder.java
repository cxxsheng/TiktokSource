package com.bytedance.android.livesdk.gift.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260380A2f;
import X.C260390A2g;
import X.C266690AQm;
import X.C266700AQn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ShowStatusLabel__ProtoDecoder implements IProtoDecoder<C266700AQn> {
    public static final C266690AQm Companion;
    public static final InterfaceC21248117ym<C266700AQn> META;
    public static final InterfaceC21252217zR meta_show_status_label_bg_color;
    public static final InterfaceC21252217zR meta_show_status_label_text;
    public static final InterfaceC21252217zR meta_show_status_label_text_transparency;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266690AQm c266690AQm = new C266690AQm();
        Companion = c266690AQm;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_status_label_text", 1, c260390A2g, null);
        meta_show_status_label_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show_status_label_text_transparency", 2, C260380A2f.LIZJ, null);
        meta_show_status_label_text_transparency = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_status_label_bg_color", 3, c260390A2g, null);
        meta_show_status_label_bg_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        ShowStatusLabel__ProtoDecoder$Companion$META$1 showStatusLabel__ProtoDecoder$Companion$META$1 = new ShowStatusLabel__ProtoDecoder$Companion$META$1(c266690AQm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShowStatusLabel");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C266700AQn.class, c21247617yh, arrayList, showStatusLabel__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266700AQn decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266690AQm.LIZ(flexDataNode);
    }
}
