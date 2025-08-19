package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030560cod {
    public static final String LIZ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
        String str2 = null;
        if (feedEventCardInfo != null) {
            str = feedEventCardInfo.feData;
        } else {
            str = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(str)) {
            return "";
        }
        try {
            FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
            if (feedEventCardInfo2 != null) {
                str2 = feedEventCardInfo2.feData;
            }
            String string = JSONObjectProtectorUtils.getString(new JSONObject(str2), "card_key");
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.com90.fee319", "gcarkffed", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("FeedTaskCardCallback", "fe_data parse failed " + aweme.feedEventCardInfo + "?.feData, exception:" + e.getMessage());
            return "";
        }
    }
}
