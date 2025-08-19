package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575670MbC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) throws Resources.NotFoundException {
        if (i != 2) {
            if (i != 3) {
                String string = ApplicationHolder.getResources().getString(R.string.__res_0x7f1149cf);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = ApplicationHolder.getResources().getString(R.string.__res_0x7f114033);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = ApplicationHolder.getResources().getString(R.string.__res_0x7f1149cf);
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    public static int LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i != 2) {
            if (i != 3) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060180);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060180);
    }
}
