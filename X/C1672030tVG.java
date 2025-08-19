package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0tVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672030tVG {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("scene_id", "1048");
        eventMapBuilderNewBuilder.appendParam("enter_from", "advertisement");
        eventMapBuilderNewBuilder.appendParam("to_user_id", lastPathSegment);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.utils.router.ProfilePage", "com.ss.android.ugc.aweme.commercialize.utils.router.ProfilePage", "logUserProfileEvent", "(Landroid/net/Uri;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String host = uri.getHost();
        String path = uri.getPath();
        if (host != null && host.length() != 0) {
            if (Intrinsics.areEqual(host, "profile")) {
                Intrinsics.checkNotNull(uri);
                LIZ(uri);
            } else {
                if (!Intrinsics.areEqual(host, "user") || path == null || !StringsKt__StringsJVMKt.startsWith$default(path, "/profile", false, 2, null)) {
                    return;
                }
                Intrinsics.checkNotNull(uri);
                LIZ(uri);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1672040tVH c1672040tVH = new C1672040tVH(context.hashCode());
        c1672040tVH.LIZJ = str;
        c1672040tVH.LIZIZ = z;
        C923530a20.LIZ(new C1404830mYI("homepage_hot", context instanceof IMainActivity), c1672040tVH);
    }
}
