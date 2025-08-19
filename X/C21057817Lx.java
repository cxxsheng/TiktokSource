package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.filter.IMiddlewareFollowFilter;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.Map;

/* renamed from: X.17Lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21057817Lx extends AbstractC1816306xC<FollowLog> implements IMiddlewareFollowFilter {
    @Override // X.AbstractC1816306xC, com.bytedance.android.livesdk.log.filter.ILiveLogFilter
    public final void filter(Map map, Object obj) {
        FollowLog.Scene followScene;
        FollowLog followLog = (FollowLog) obj;
        super.filter(map, followLog);
        if (followLog != null) {
            if (followLog.getTargetIsAnchor() != -1) {
                map.put("is_anchor", String.valueOf(followLog.getTargetIsAnchor()));
            }
            if (!TextUtils.isEmpty(followLog.getFollowSource())) {
                map.put("request_page", followLog.getFollowSource());
            }
            if (!TextUtils.isEmpty(followLog.getFollowUserIdStr()) && !TextUtils.equals(followLog.getFollowUserIdStr(), "0") && !TextUtils.equals(followLog.getFollowUserIdStr(), GeckoXAdapter.INVALID_BUCKET_ID)) {
                map.put("to_user_id", followLog.getFollowUserIdStr());
            }
            if (!TextUtils.isEmpty(followLog.getFollowType())) {
                map.put("type", followLog.getFollowType());
            }
            if (!TextUtils.isEmpty(followLog.getPreviewSource())) {
                map.put("preview_source", followLog.getPreviewSource());
            }
            String followSceneString = followLog.getFollowSceneString();
            if (followSceneString == null && (followScene = followLog.getFollowScene()) != null) {
                followSceneString = followScene.getFollowEntrancePage();
            }
            IMiddlewareFollowFilter.Companion.injectFollowSceneParams(map, followSceneString, followLog.getFollowTarget(), followLog.getIsCurrentAnchor());
        }
    }
}
