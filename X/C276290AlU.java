package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.live.experiments.MallGulEnterFromMergeExp;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0AlU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276290AlU {
    public static boolean LIZ(Bundle bundle) {
        List listAsList = Arrays.asList(((String) MallGulEnterFromMergeExp.LIZ.getValue()).split(Constants.ACCEPT_TIME_SEPARATOR_SP));
        String strLIZJ = C2266661Dgz.LIZJ(bundle);
        String strLIZLLL = C2266661Dgz.LIZLLL(bundle);
        if (!TextUtils.isEmpty(strLIZJ) && !TextUtils.isEmpty(strLIZLLL) && TextUtils.equals("h5", strLIZLLL) && listAsList.size() > 0 && listAsList.contains(strLIZJ)) {
            return true;
        }
        return false;
    }
}
