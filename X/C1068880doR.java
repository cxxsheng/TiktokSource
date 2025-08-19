package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;

/* renamed from: X.0doR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068880doR {
    public static final /* synthetic */ int LIZ = 0;

    public static Bundle LIZ(Aweme aweme, String str) {
        String uid;
        Bundle bundle = new Bundle();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        FragmentBundleDataDelegateKt.put(bundle, "enter_from", str);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        FragmentBundleDataDelegateKt.put(bundle, "group_id", aid);
        User author = aweme.getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str2 = uid;
        }
        FragmentBundleDataDelegateKt.put(bundle, "author_id", str2);
        FragmentBundleDataDelegateKt.put(bundle, "user_is_login", Boolean.FALSE);
        return bundle;
    }

    public static void LIZIZ(Integer num, String str, User user, LogPbBean logPbBean) {
        String str2;
        String uid;
        if (num != null && num.intValue() == 0) {
            str2 = "follow_cancel";
        } else {
            str2 = "follow";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilder.appendParam("enter_from", str);
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        eventMapBuilder.appendParam("to_user_id", uid);
        Object obj = logPbBean;
        if (logPbBean == null) {
            obj = "";
        }
        eventMapBuilder.appendParam("log_pb", obj);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilder.builder(), "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "mobFollowButtonClick", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/ss/android/ugc/aweme/feed/model/LogPbBean;)V", "0");
    }

    public static void LIZJ(int i, Throwable th, String str, boolean z) {
        int i2;
        String str2;
        int errorCode = 0;
        if (th == null) {
            i2 = 0;
        } else {
            i2 = 1;
            if (!NetworkStateManager.getInstance().LIZ()) {
                errorCode = -2;
            } else if (th instanceof ApiServerException) {
                errorCode = ((ApiException) th).getErrorCode();
            } else {
                errorCode = -1;
            }
        }
        Bundle bundle = new Bundle();
        FragmentBundleDataDelegateKt.put(bundle, "status", Integer.valueOf(i2));
        if (str == null) {
            str = "";
        }
        FragmentBundleDataDelegateKt.put(bundle, "enter_from", str);
        FragmentBundleDataDelegateKt.put(bundle, "error_code", Integer.valueOf(errorCode));
        FragmentBundleDataDelegateKt.put(bundle, "is_cancel", Integer.valueOf(z ? 1 : 0));
        if (i == 1) {
            str2 = "visitor_like";
        } else {
            str2 = "visitor_follow";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, bundle, "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "com.ss.ugc.aweme.visitor.impl.mob.VisitorModeReporter", "reportActionResult", "(ILjava/lang/String;Ljava/lang/Throwable;Z)V", "0");
    }
}
