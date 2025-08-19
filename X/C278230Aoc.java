package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aoc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278230Aoc extends DrawRoomListProvider implements InterfaceC278250Aoe {
    @Override // com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider, X.AbstractC272200Aet
    public final String LJJIJL() {
        return "MultiRoomListProvider";
    }

    @Override // X.InterfaceC278250Aoe
    public final void onDestroy() {
        super.release();
    }

    @Override // com.bytedance.android.livesdk.live.listprovider.DrawRoomListProvider, X.AbstractC272200Aet
    public final void release() {
        Set<InterfaceC273640AhD> set = this.a;
        if (set != null) {
            ((HashSet) set).clear();
        }
        this.E.clear();
        this.C = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C278230Aoc(Bundle roomArgs, String url, Room room) {
        super(roomArgs, url, "", null, room, null, false);
        Intrinsics.checkNotNullParameter(roomArgs, "roomArgs");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.AbstractC272200Aet
    public final void LJJIJIIJI(List<FeedItem> list, FeedExtra feedExtra, Boolean bool) {
        boolean zBooleanValue;
        if (list == null || feedExtra == null) {
            return;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        DrawRoomListProvider.LJJLIIIJJIZ(this, list, feedExtra, zBooleanValue, 0, false, false, 56);
    }
}
