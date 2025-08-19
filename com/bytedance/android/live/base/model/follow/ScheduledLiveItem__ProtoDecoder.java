package com.bytedance.android.live.base.model.follow;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266420APl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ScheduledLiveItem__ProtoDecoder implements IProtoDecoder<ScheduledLiveItem> {
    public static final C266420APl Companion;
    public static final InterfaceC21248117ym<ScheduledLiveItem> META;
    public static final InterfaceC21252217zR meta_announcement_content;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_right_text;
    public static final InterfaceC21252217zR meta_room_data;
    public static final InterfaceC21252217zR meta_scheduled_text;
    public static final InterfaceC21252217zR meta_sec_uid;
    public static final InterfaceC21252217zR meta_under_name_text;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266420APl c266420APl = new C266420APl();
        Companion = c266420APl;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("sec_uid", 6, c260390A2g, null);
        meta_sec_uid = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("avatar", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(218));
        meta_avatar = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("right_text", 2, c260390A2g, null);
        meta_right_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("nickname", 5, c260390A2g, null);
        meta_nickname = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("announcement_content", 9, c260390A2g, null);
        meta_announcement_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("scheduled_text", 7, c260390A2g, null);
        meta_scheduled_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("under_name_text", 3, c260390A2g, null);
        meta_under_name_text = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room_data", 10, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(219));
        meta_room_data = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk6, c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk8, c21247917yk7};
        ScheduledLiveItem__ProtoDecoder$Companion$META$1 scheduledLiveItem__ProtoDecoder$Companion$META$1 = new ScheduledLiveItem__ProtoDecoder$Companion$META$1(c266420APl);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.ScheduledItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247717yi(ScheduledLiveItem.class, c21247617yh, arrayList, scheduledLiveItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ScheduledLiveItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266420APl.LIZ(flexDataNode);
    }
}
