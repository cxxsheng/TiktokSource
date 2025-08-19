package X;

import com.bytedance.android.live.core.setting.LIVE_OFF_WEBCAST_TAB_API;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.tab.api.FeedTabApi;
import com.bytedance.android.livesdk.feed.tab.repository.RemoteFeedTabDataSource;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1EOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284831EOo extends C2284821EOn {
    public static C2284821EOn LIZLLL;
    public static final boolean LJ = LIVE_OFF_WEBCAST_TAB_API.INSTANCE.getValue().booleanValue();

    public static C2284821EOn LJFF() {
        if (LIZLLL == null) {
            if (!LJ) {
                LIZLLL = new C2284831EOo(new C773160UEl(new InterfaceC803020VVh() { // from class: X.0UhN
                    @Override // X.InterfaceC803020VVh
                    public final String LIZ() {
                        return MiPushMessage.KEY_EXTRA;
                    }

                    @Override // X.InterfaceC803020VVh
                    public final String LIZIZ() {
                        return "tabs";
                    }
                }, new C2284251EMi(), LiveFeedContext.appContext().getApplicationContext(), new C805840VcZ()), new RemoteFeedTabDataSource((FeedTabApi) LiveClient.get().getService(FeedTabApi.class)));
            } else {
                LIZLLL = NewTabRepository.LIZLLL.getValue();
            }
        }
        return LIZLLL;
    }

    public C2284831EOo(C773160UEl c773160UEl, RemoteFeedTabDataSource remoteFeedTabDataSource) {
        super(c773160UEl, remoteFeedTabDataSource);
    }
}
