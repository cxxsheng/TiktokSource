package X;

import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.108T, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108T {
    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity, User user, String str, String str2) {
        String string;
        if (fragmentActivity != null && user != null && str != null && str.length() != 0) {
            Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("from", str2);
            Long lLIZ = AnonymousClass1086.LIZ(user);
            if (lLIZ != null && (string = lLIZ.toString()) != null && string.length() != 0) {
                builderAppendQueryParameter.appendQueryParameter("dec_id", string);
            }
            builderAppendQueryParameter.appendQueryParameter("author_id", user.getUid());
            C2264041Dcl.LIZIZ.LJ(fragmentActivity, builderAppendQueryParameter.toString());
            EventBusWrapper.post(new C819420VyT());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_setting_decoration", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", str2), TuplesKt.to("author_id", user.getUid())), "com.ss.android.ugc.aweme.commercialize.utils.FirstAvatarDecoUtils", "com.ss.android.ugc.aweme.commercialize.utils.FirstAvatarDecoUtils", "openWebUrl", "(Landroid/content/Context;Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }
}
