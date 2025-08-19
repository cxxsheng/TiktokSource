package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19298410Vf {
    public static void LIZ(String event, C19298510Vg param) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(param, "param");
        User user = param.LIZIZ;
        if (user == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", param.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
        if (param.LIZ) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("is_friend", ObjectExtKt.toInt(C1DCZ.LIZIZ.LIZ().LIZIZ("privacy_action", user.getUid())));
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.mate.PrivacyActionMobUtils", "com.ss.android.ugc.aweme.social.relation.mate.PrivacyActionMobUtils", "mobPrivacyAction", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/social/relation/mate/PrivacyActionMobParam;)V", "0");
    }
}
