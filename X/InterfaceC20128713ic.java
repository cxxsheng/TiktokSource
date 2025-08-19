package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import org.json.JSONObject;

/* renamed from: X.13ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20128713ic {
    InterfaceC202373140i getAdapter();

    String getContentSource();

    String getEnterFrom(boolean z);

    String getEnterFromRequestId();

    String getEventType();

    String getLikeEnterMethod();

    JSONObject getMobBaseJsonObject();

    int getPageType();

    FeedParam getParam();

    String getPlayListIdKey();

    String getPlayListIdValue();

    String getPlayListType();

    String getPoiId();

    String getPreviousPage();

    String getPreviousPagePosition();

    String getSearchKeyword();

    String getShareUserId();

    String getTabName();

    String getTickerIconType();

    String getTracker();

    int getVideoPlayAction();

    EventJsonBuilder getVideoPlayFinishJsonBuilder(Aweme aweme);

    EventJsonBuilder getVideoPlayJsonBuilder(Aweme aweme);

    void handleMobShowEvent();

    void postRequestId();
}
