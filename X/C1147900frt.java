package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0frt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147900frt {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(FragmentActivity activity, String parent) {
        int iJ6;
        InterfaceC1009270cGI interfaceC1009270cGI;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        String strLIZJ = C2209211BRs.LIZ(activity).d.LIZJ(parent);
        if (strLIZJ != null) {
            String strLIZ = LIZ(activity, strLIZJ);
            if (strLIZ != null) {
                strLIZJ = strLIZ;
            }
        } else {
            strLIZJ = null;
        }
        if (Intrinsics.areEqual(strLIZJ, "IFeedListType.XTAB")) {
            IMFPageAbility.LLZ.getClass();
            ActivityResultCaller activityResultCallerLIZ = IMFPageAbility.Companion.LIZ(activity);
            if ((activityResultCallerLIZ instanceof InterfaceC1009270cGI) && (interfaceC1009270cGI = (InterfaceC1009270cGI) activityResultCallerLIZ) != null) {
                iJ6 = interfaceC1009270cGI.j6();
            } else {
                iJ6 = -1;
            }
            String str = (String) ((HashMap) InterfaceC1147250fqq.LIZ).get(Integer.valueOf(iJ6));
            if (str == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xTab-");
                sb.append(iJ6);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        return strLIZJ;
    }
}
