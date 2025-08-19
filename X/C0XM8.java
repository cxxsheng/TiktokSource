package X;

import O.O;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XM8, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XM8 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity, String enterFrom, User user, TokenCert tokenCert) {
        String strC;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tokenCert, "tokenCert");
        if (fragmentActivity == null || user == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("copy_dou_id", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.ProfileUtilsKt", "com.ss.android.ugc.aweme.social.ProfileUtilsKt", "onClickDouyinId", "(Landroid/content/Context;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Lcom/bytedance/bpea/cert/token/TokenCert;)V", ProfileManager.VERSION);
        try {
            C829170WXw.LIZ(fragmentActivity, C10W6.LIZLLL(user), tokenCert);
            if (AppContextManager.INSTANCE.isHotsoon()) {
                strC = O.C("已复制火山号：", C10W6.LIZLLL(user));
            } else {
                strC = O.C("已复制抖音号：", C10W6.LIZLLL(user));
            }
            DuxToast.showText(fragmentActivity, strC);
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.pro110", "ocldou2id", "java/lang/SecurityException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }
}
