package X;

import Y.ACallableS11S1000000_26;
import android.os.Handler;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.feed.helper.ProfilePreloadHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.api.ProfileApi;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19385110ly {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(Handler handler, String str) {
        C0B0H.LIZ(str);
        C1008460cEz.LIZIZ().LIZ(handler, new ACallableS11S1000000_26(str, 2), 0);
    }

    public static void LIZ(Handler handler, String str, String str2, String str3, int i, int i2, String str4) {
        LIZLLL(handler, ProfileApi.LJFF(str2, str, str3, i, i2, str4, 0, null, null, false));
    }

    public static void LIZIZ(WeakHandler handler, String str, int i, int i2, String str2, int i3, Integer num, C19346110fg c19346110fg) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        LIZLLL(handler, ProfileApi.LJFF(null, str, null, i, i2, str2, i3, num, c19346110fg, false));
    }

    public static void LIZJ(WeakHandler handler, String str, int i, int i2, String str2, int i3, Integer num, C19346110fg c19346110fg) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        LIZLLL(handler, ProfileApi.LJFF(str, null, null, i, i2, str2, i3, num, c19346110fg, false));
    }

    public static void LJ(WeakHandler weakHandler, final int i, final String str, final String str2, final int i2, final int i3, final String str3, final Integer num) {
        C1008460cEz.LIZIZ().LIZ(weakHandler, new Callable<UserResponse>() { // from class: X.10lx
            public final /* synthetic */ String d = null;

            @Override // java.util.concurrent.Callable
            public final UserResponse call() {
                String strLJFF;
                UserResponse userResponseLJ;
                int i4 = i;
                if (i4 != 1) {
                    if (i4 != 2) {
                        strLJFF = ProfileApi.LJFF(null, str2, this.d, i2, i3, str3, 0, num, null, false);
                    } else {
                        strLJFF = ProfileApi.LJFF(str, null, this.d, i2, i3, str3, 0, num, null, false);
                    }
                } else {
                    strLJFF = ProfileApi.LJFF(str, str2, this.d, i2, i3, str3, 0, num, null, false);
                }
                C0B0H.LIZ(strLJFF);
                if (C1975507hm.LIZ() && ProfilePreloadHelper.LJII(str, str2) && (userResponseLJ = ProfilePreloadHelper.LJ()) != null) {
                    CrashlyticsWrapper.log(4, "ProfileManager", "use preload data");
                    return userResponseLJ;
                }
                return ProfileApi.LIZLLL(strLJFF);
            }
        }, 0);
    }
}
