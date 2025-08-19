package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575410Mam {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, FrescoLoadParams params, C1746200vQt c1746200vQt) {
        Intrinsics.checkNotNullParameter(params, "params");
        MediaViewSizeHelper.LIZ.getClass();
        Pair pairLIZ = MediaViewSizeHelper.LIZ(view);
        if (pairLIZ == null) {
            return;
        }
        params.LJFF = ((Number) pairLIZ.getFirst()).intValue();
        params.LJI = ((Number) pairLIZ.getSecond()).intValue();
        if (c1746200vQt != null) {
            c1746200vQt.LIZJ = Integer.valueOf(params.LJFF);
            c1746200vQt.LIZLLL = Integer.valueOf(params.LJI);
        }
    }
}
