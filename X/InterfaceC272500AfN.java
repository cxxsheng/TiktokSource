package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0AfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC272500AfN extends InterfaceC1445020nb7 {
    List<FeedItem> B2();

    void Bi(FeedItem feedItem);

    void EK0(boolean z);

    void H5(FeedItem feedItem, Room room, Bundle bundle, Long l, int i, Function1<? super Boolean, Unit> function1);

    void H8(long j, ExternalRoomExitReason externalRoomExitReason);

    AbstractC272200Aet IK0();

    void IR0();

    void V41(boolean z);

    InterfaceC275220Ajl Wj1();

    InterfaceC275220Ajl fL();

    InterfaceC275220Ajl getCurrentFragment();

    int getCurrentItem();

    void jT0();

    void nb1();

    void pf1(FeedItem feedItem, Room room, Bundle bundle, long j);

    void replaceFeedItems(int i, List<? extends FeedItem> list, List<? extends FeedItem> list2, InterfaceC272720Afj interfaceC272720Afj);

    void updateEnterRoomMonitor();
}
