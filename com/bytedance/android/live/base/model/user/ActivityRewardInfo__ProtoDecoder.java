package com.bytedance.android.live.base.model.user;

import X.C0AXW;
import X.C0AXX;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ActivityRewardInfo__ProtoDecoder implements IProtoDecoder<C0AXX> {
    public static final C0AXW Companion;
    public static final InterfaceC21248117ym<C0AXX> META;
    public static final InterfaceC21252217zR meta_Badge;
    public static final InterfaceC21252217zR meta_StoryTag;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AXW c0axw = new C0AXW();
        Companion = c0axw;
        C21247917yk c21247917yk = new C21247917yk("StoryTag", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(329));
        meta_StoryTag = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("Badge", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(328));
        meta_Badge = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ActivityRewardInfo__ProtoDecoder$Companion$META$1 activityRewardInfo__ProtoDecoder$Companion$META$1 = new ActivityRewardInfo__ProtoDecoder$Companion$META$1(c0axw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.User.ActivityInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0AXX.class, c21247617yh, arrayList, activityRewardInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AXX decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AXW.LIZ(flexDataNode);
    }
}
