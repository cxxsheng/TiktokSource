package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.086D, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086D<V> implements Callable {
    public final /* synthetic */ FeedAvatarEntranceIdentify a;
    public final /* synthetic */ VideoItemParams b;
    public final /* synthetic */ boolean c;

    public C086D(FeedAvatarEntranceIdentify feedAvatarEntranceIdentify, VideoItemParams videoItemParams, boolean z) {
        this.a = feedAvatarEntranceIdentify;
        this.b = videoItemParams;
        this.c = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(C21017085c.LIZ(this.a, this.b));
        if (this.c) {
            str = "remove";
        } else {
            str = "cancel";
        }
        mutableMap.put("button_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_shortcut_setting_popup_click", (Map<String, String>) mutableMap, "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper", "com.ss.android.ugc.aweme.feed.avatar_entrance.mob.FeedAvatarEntranceMobHelper$onEntranceClosePopupClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }
}
