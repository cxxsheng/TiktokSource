package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import org.json.JSONObject;

/* renamed from: X.0Apt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279020Apt {
    public static boolean LIZ;
    public static CompositeDisposable LIZIZ;

    public static Bundle LIZIZ(FeedItem feedItem, FeedExtra feedExtra) {
        C0B2E c0b2e;
        String str = null;
        if (feedItem == null || (c0b2e = feedItem.item) == null || !(c0b2e instanceof Room)) {
            return null;
        }
        Bundle bundleLIZJ = ArgumentsBuilder.LIZJ((Room) c0b2e);
        if (feedExtra != null) {
            try {
                bundleLIZJ.putString("live.intent.extra.LOG_PB", String.valueOf(feedExtra.LIZ()));
                bundleLIZJ.putString("log_pb", String.valueOf(feedExtra.LIZ()));
                if (TextUtils.isEmpty(feedExtra.i) && !TextUtils.isEmpty(String.valueOf(feedExtra.LIZ()))) {
                    feedExtra.i = JSONObjectProtectorUtils.getString(new JSONObject(feedExtra.LIZ().toString()), "impr_id");
                }
                bundleLIZJ.putString("live.intent.extra.REQUEST_ID", feedExtra.i);
                bundleLIZJ.putString("request_id", feedExtra.i);
                if (feedItem.isRecommendCard) {
                    str = "pop_card";
                }
                bundleLIZJ.putString("enter_from_merge_recommend", str);
                if (!TextUtils.isEmpty(feedItem.liveReason)) {
                    bundleLIZJ.putString("live_reason", feedItem.liveReason);
                }
                if (!TextUtils.isEmpty(feedItem.adRawString)) {
                    bundleLIZJ.putString("data_live_effect_ad_log_extra_string", feedItem.adRawString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.new34", "rotbun", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("NewFeedStyleEntranceUtils", e);
            }
        }
        C277820Anx.LIZ(bundleLIZJ, feedItem);
        return bundleLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final java.util.Map r37, final X.C279150Aq6 r38, final X.C1422940n1V r39) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 863
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279020Apt.LIZ(java.util.Map, X.0Aq6, X.0n1V):void");
    }
}
