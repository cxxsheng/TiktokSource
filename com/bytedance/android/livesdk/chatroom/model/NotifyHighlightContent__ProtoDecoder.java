package com.bytedance.android.livesdk.chatroom.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2456209d7;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NotifyHighlightContent__ProtoDecoder implements IProtoDecoder<NotifyHighlightContent> {
    public static final C2456209d7 Companion;
    public static final InterfaceC21248117ym<NotifyHighlightContent> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_need_high_light;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2456209d7 c2456209d7 = new C2456209d7();
        Companion = c2456209d7;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, C260390A2g.LIZJ, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("need_high_light", 2, C260360A2d.LIZJ, null);
        meta_need_high_light = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        NotifyHighlightContent__ProtoDecoder$Companion$META$1 notifyHighlightContent__ProtoDecoder$Companion$META$1 = new NotifyHighlightContent__ProtoDecoder$Companion$META$1(c2456209d7);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyMessage.Content");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(NotifyHighlightContent.class, c21247617yh, arrayList, notifyHighlightContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public NotifyHighlightContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2456209d7.LIZ(flexDataNode);
    }
}
