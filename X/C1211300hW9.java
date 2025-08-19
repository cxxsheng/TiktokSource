package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211300hW9 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    public static boolean LIZLLL() {
        if (!LIZJ() && !LIZIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.isFoldDevice() && iFoldCommonServiceDelegate.getFoldType() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZLLL() && UIUtils.getScreenWidth(context) > C896300YzB.LIZ) {
            return true;
        }
        return false;
    }

    public static int LIZ(Context context, Integer num) {
        if (num != null) {
            num.intValue();
            if (num.intValue() > 0) {
                num.intValue();
                return num.intValue();
            }
        }
        return UIUtils.getScreenWidth(context);
    }
}
