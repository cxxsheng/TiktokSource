package X;

import O.O;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19FS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19FS {
    public static String LIZ(String str, Bundle bundle) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        if (Intrinsics.areEqual(bundle.getString("open_from"), "game_promote")) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                str = LiveAdUtilsKt.LIZIZ(uri, "chengziscene", "star_atlas").toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.lan5.liv54", "apptur", "java/lang/Exception", ProfileManager.VERSION);
                AdALogHelper.LIZIZ("LiveAdLandingPageDelegate", O.C("append url error: ", e.getMessage()));
            }
        }
        String string = bundle.getString("enter_from", "");
        if (StringUtilKt.isNotNullOrEmpty(string)) {
            try {
                Uri uri2 = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                str = LiveAdUtilsKt.LIZIZ(uri2, "enter_from", string).toString();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv9.lan5.liv54", "apptur", "java/lang/Exception", ProfileManager.VERSION);
                AdALogHelper.LIZIZ("LiveAdLandingPageDelegate", O.C("append url enter_from error: ", e2.getMessage()));
            }
        }
        long j = bundle.getLong("anchor_id");
        if (j != 0) {
            try {
                Uri uri3 = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                str = LiveAdUtilsKt.LIZIZ(uri3, "anchor_id", String.valueOf(j)).toString();
                return str;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.liv9.lan5.liv54", "apptur", "java/lang/Exception", ProfileManager.VERSION);
                AdALogHelper.LIZIZ("LiveAdLandingPageDelegate", O.C("append url anchor_id error: ", e3.getMessage()));
            }
        }
        return str;
    }

    public static void LIZIZ(String str, Bundle bundle, Bundle bundle2) {
        String string = bundle2.getString(str);
        if (string != null && string.length() > 0) {
            bundle.putString(str, string);
        }
    }
}
