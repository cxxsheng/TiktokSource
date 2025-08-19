package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4B {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4 && i != 5) {
                    String string = context.getString(R.string.__res_0x7f111867);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                String string2 = context.getString(R.string.__res_0x7f111867);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            String string3 = context.getString(R.string.__res_0x7f111838);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        String string4 = context.getString(R.string.__res_0x7f111840);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }
}
