package X;

import com.bytedance.android.livesdk.chatroom.model.interact.Rank;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_profit.RoomBattleContributorRanklistResponse.ResponseData")
/* renamed from: X.09dD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2456809dD implements InterfaceC2508409lX {
    public static final C21247717yi c = new C21247717yi(C2456809dD.class, new C21247617yh("webcast.api.linkmic_profit.RoomBattleContributorRanklistResponse.ResponseData"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2456809dD.class)));
    public final List<Rank> a = CollectionsKt__CollectionsKt.emptyList();
    public final transient ReflectiveFlexDataNode b = new ReflectiveFlexDataNode(this);

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }
}
