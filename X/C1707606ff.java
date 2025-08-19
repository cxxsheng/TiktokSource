package X;

import Y.AConsumerS91S0100000_3;
import Y.AFunctionS11S1400000_3;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1707606ff {
    public static Observable LIZIZ(Activity activity, String str, Runnable runnable, LiveFollowScene liveFollowScene) {
        return C1696306dq.LIZ().LJIIIZ(str, activity, liveFollowScene).compose(new C2397161Ilz(C1706506fU.LIZ().LJJIIZ(), Collections.singletonMap("author_id", str))).doOnSubscribe(new AConsumerS91S0100000_3(runnable, 0));
    }

    public final Observable LIZ(Activity activity, String str, DataCenter dataCenter, String str2, String str3, Map map, RunnableC1696106do runnableC1696106do, LiveFollowScene liveFollowScene) {
        HashMap map2 = new HashMap();
        map2.put("to_user_id", str);
        map2.put("vs_click_relation_type", str3);
        map2.put("vs_follow_position", str2);
        if (map != null) {
            map2.putAll(map);
        }
        C1721806hx.LIZ(dataCenter).LIZLLL("follow", map2, new Object[0]);
        if (activity != null && !TextUtils.isEmpty(str)) {
            if (!C1696306dq.LIZ().isLogin()) {
                return C1696306dq.LIZ().LIZLLL(activity, C1696306dq.LIZ().LJIIJJI(), "replay", "follow", C1696306dq.LIZ().LJII(), null, 0).flatMap(new AFunctionS11S1400000_3(this, activity, str, runnableC1696106do, liveFollowScene, 0));
            }
            return LIZIZ(activity, str, runnableC1696106do, liveFollowScene);
        }
        return Observable.error(new IllegalArgumentException("activity or user id is null"));
    }
}
