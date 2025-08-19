package com.bytedance.android.livesdk.chatroom.interact.model;

import X.C0A00;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkmicSetting__ProtoDecoder implements IProtoDecoder<LinkmicSetting> {
    public static final C0A00 Companion;
    public static final InterfaceC21248117ym<LinkmicSetting> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_value;
    public final long __Kcp__timeStamp = 1754645391782L;

    static {
        C0A00 c0a00 = new C0A00();
        Companion = c0a00;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, new C21247617yh("webcast.data.SettingContent"), AFLambdaS301S0000000_5.get$arr$(753));
        meta_content = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("key", 1, c260330A2a, null);
        meta_key = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("value", 2, c260330A2a, null);
        meta_value = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        LinkmicSetting__ProtoDecoder$Companion$META$1 linkmicSetting__ProtoDecoder$Companion$META$1 = new LinkmicSetting__ProtoDecoder$Companion$META$1(c0a00);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LinkmicSetting.class, c21247617yh, arrayList, arrayList2, linkmicSetting__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkmicSetting decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A00.LIZ(flexDataNode);
    }
}
