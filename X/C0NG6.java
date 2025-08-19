package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NG6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NG6 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (!IPadCommonServiceDelegate.INSTANCE.LJFF()) {
            return false;
        }
        if (C0NG7.LIZ == null) {
            C0NG7.LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "ecom_mall_big_screen_break_adapter", 31744, 0));
        }
        Integer num = C0NG7.LIZ;
        if (num == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static Integer LIZLLL(Context context) {
        Configuration configuration;
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            return Integer.valueOf(configuration.screenWidthDp);
        }
        return null;
    }

    public static Integer LIZJ(Context context) {
        Integer numLIZLLL;
        int iIntValue;
        Integer numLIZIZ;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZ() || (numLIZLLL = LIZLLL(context)) == null || (numLIZIZ = LIZIZ((iIntValue = numLIZLLL.intValue()))) == null || iIntValue <= (iIntValue2 = numLIZIZ.intValue())) {
            return null;
        }
        return Integer.valueOf(iIntValue2);
    }

    public static Integer LIZIZ(int i) {
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return 390;
        }
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (!iPadCommonServiceDelegate.isPad()) {
            return null;
        }
        if (iPadCommonServiceDelegate.LIZIZ()) {
            if (i < 960) {
                return null;
            }
            if (i <= 1365) {
                return 390;
            }
            return 540;
        }
        if (i < 600) {
            return null;
        }
        if (i < 1024) {
            return 540;
        }
        return 620;
    }
}
