package X;

import android.content.Context;
import com.bytedance.commerce.base.number.NumberFormatUtilKt;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.poi.ui.PoiPageService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.162j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207522162j {
    public static final String LIZ(long j) {
        long j2 = 100;
        if (j % j2 == 0) {
            return String.valueOf(j / j2);
        }
        if (j % 10 == 0) {
            return NumberFormatUtilKt.LIZ(j / 100, 1);
        }
        return NumberFormatUtilKt.LIZ(j / 100, 2);
    }

    public static final void LIZIZ(int i, Context context, String realUri) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(realUri, "realUri");
        if (i == 2) {
            C0YT7.LIZ(context, realUri, null, null, null);
        } else if (StringsKt__StringsJVMKt.startsWith$default(realUri, "aweme://lynxview_popup", false, 2, null)) {
            PoiPageService.LJ(context, realUri);
        } else {
            SmartRouter.buildRoute(context, realUri).open();
        }
    }
}
