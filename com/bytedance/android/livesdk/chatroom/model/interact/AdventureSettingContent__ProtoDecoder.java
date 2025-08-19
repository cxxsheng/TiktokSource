package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C265630AMk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdventureSettingContent__ProtoDecoder implements IProtoDecoder<AdventureSettingContent> {
    public static final C265630AMk Companion;
    public static final InterfaceC21248117ym<AdventureSettingContent> META;
    public static final InterfaceC21252217zR meta_call_stage;
    public static final InterfaceC21252217zR meta_header_background;
    public static final InterfaceC21252217zR meta_stage_info_list;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265630AMk c265630AMk = new C265630AMk();
        Companion = c265630AMk;
        C21247917yk c21247917yk = new C21247917yk("header_background", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(868));
        meta_header_background = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("stage_info_list", 2, new C1607280rop(new C21247617yh("webcast.data.AdventureStageInfo")), AFLambdaS301S0000000_5.get$arr$(869));
        meta_stage_info_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("call_stage", 3, new C21247617yh("webcast.data.AdventureStageInfo"), AFLambdaS301S0000000_5.get$arr$(867));
        meta_call_stage = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AdventureSettingContent__ProtoDecoder$Companion$META$1 adventureSettingContent__ProtoDecoder$Companion$META$1 = new AdventureSettingContent__ProtoDecoder$Companion$META$1(c265630AMk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AdventureSettingContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(AdventureSettingContent.class, c21247617yh, arrayList, arrayList2, adventureSettingContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdventureSettingContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265630AMk.LIZ(flexDataNode);
    }
}
