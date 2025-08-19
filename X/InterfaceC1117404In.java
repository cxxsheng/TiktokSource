package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.04In, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public interface InterfaceC1117404In extends C04NO {
    void Bi(FeedItem feedItem);

    void Cg(String str);

    void H5(FeedItem feedItem, Room room, Bundle bundle, Long l, int i, Function1<Boolean, Unit> function1);

    void JM(FeedItem feedItem, Room room, Bundle bundle, Long l);

    void Mg();

    boolean PS();

    void Y6(C285720B1r c285720B1r);

    boolean dl();

    /* renamed from: do, reason: not valid java name */
    int mo1do();

    void e1(boolean z);

    void enableViewPagerCache(long j, String str);

    void gK(Room room, Long l, Long l2);

    void mI();

    void oS(Room room);

    void playNext(boolean z);
}
