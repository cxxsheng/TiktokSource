package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Anx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277820Anx {
    public static void LIZ(Bundle bundle, FeedItem feedItem) {
        String string;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        String str = feedItem.itemLogPb;
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.length() == 0) {
                    return;
                }
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    map.put(next, string);
                }
                bundle.putSerializable("item_log_pb", map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ut.liv591", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
