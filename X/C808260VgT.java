package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808260VgT {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZIZ(UrlModel urlModel) {
        List<String> urlList;
        String str;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.first((List) urlList)) == null) {
            return "";
        }
        return str;
    }

    @JvmStatic
    public static final String LIZJ(C01YJ c01yj) {
        String[] strArrLIZIZ;
        String str;
        if (c01yj == null || (strArrLIZIZ = c01yj.LIZIZ()) == null || (str = (String) ArraysKt___ArraysKt.first(strArrLIZIZ)) == null) {
            return "";
        }
        return str;
    }

    public static boolean LIZLLL(C01YK[] c01ykArr) {
        if (c01ykArr == null || c01ykArr.length == 0) {
            return false;
        }
        for (C01YK c01yk : c01ykArr) {
            String strLIZIZ = c01yk.LIZIZ();
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final String LIZ(Context context) {
        String string;
        if (context == null || (string = context.getString(R.string.__res_0x7f113989)) == null) {
            string = "";
        }
        try {
            String appName = C01Z8.LIZIZ.LIZ.getVcdV1ConfigInfo().getAppName();
            Intrinsics.checkNotNullExpressionValue(appName, "getAppName(...)");
            return appName;
        } catch (NullValueException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.vc.vcd", "gappna", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            return string;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.vc.vcd", "gappna", "java/lang/NullPointerException", ProfileManager.VERSION);
            return string;
        }
    }
}
