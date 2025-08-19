package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0UxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793140UxB {
    public static String LIZ(Context context, double d) {
        if (d > 10.0d) {
            return String.format(context.getResources().getString(R.string.__res_0x7f11693b), Integer.valueOf((int) d));
        }
        if (d > 1.0d) {
            return String.format(context.getResources().getString(R.string.__res_0x7f116937), Double.valueOf(d));
        }
        if (d > 0.1d) {
            return String.format(context.getResources().getString(R.string.__res_0x7f11693d), Integer.valueOf((int) (d * 1000.0d)));
        }
        return String.format(context.getResources().getString(R.string.__res_0x7f116939), "<");
    }

    public static String LIZIZ(Context context, double d) {
        if (d > 10.0d) {
            return String.format(context.getResources().getString(R.string.__res_0x7f11693c), Integer.valueOf((int) d));
        }
        if (d > 1.0d) {
            return String.format(context.getResources().getString(R.string.__res_0x7f116938), Double.valueOf(d));
        }
        if (d > 0.1d) {
            return String.format(context.getResources().getString(R.string.__res_0x7f11693e), Integer.valueOf((int) (d * 1000.0d)));
        }
        return String.format(context.getResources().getString(R.string.__res_0x7f11693a), "<");
    }
}
