package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvEnterAlbumAction;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gt6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433890Gt6 {
    public static void LIZ(Activity activity, MvThemeData mvThemeData, ShortVideoContext shortVideoContext, Bundle extra) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (mvThemeData == null || mvThemeData.c < 0 || !FileUtils.LIZJ(mvThemeData.LIZ())) {
            return;
        }
        C0RK2 c0rk2 = C0RK2.LIZ;
        MvEnterAlbumAction mvEnterAlbumAction = new MvEnterAlbumAction(activity, mvThemeData, shortVideoContext, extra);
        c0rk2.getClass();
        mvEnterAlbumAction.LIZ();
    }
}
