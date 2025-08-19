package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866400Xs3 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j <= 0) {
            String string = context.getString(R.string.just_now);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String strLIZJ = C207520162h.LIZJ(j, context);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "formatCreateTimeDescForSearch(...)");
        return strLIZJ;
    }
}
