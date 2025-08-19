package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMI, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MMI {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) throws Resources.NotFoundException {
        if (i == 2) {
            String string = ApplicationHolder.getResources().getString(R.string.__res_0x7f114033);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = ApplicationHolder.getResources().getString(R.string.__res_0x7f11402f);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public static int LIZIZ(Context context, int i, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i == 2) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, MessageCellStyleHelper.LIZ(z).LJIIL);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060180);
    }
}
