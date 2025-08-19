package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ReportType;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dON, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052720dON {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(AbsFragment absFragment, String str, String state, String name) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" log LifeCycle ");
        FragmentActivity activity = null;
        C1046610dEW c1046610dEW = new C1046610dEW(StringBuilderCache.release(sb), null);
        c1046610dEW.LIZ.put("state", state);
        Map<String, String> map = c1046610dEW.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        if (absFragment != null) {
            activity = absFragment.getActivity();
        }
        sb2.append(C1053000dOp.LIZJ(activity));
        sb2.append(" isTaskRoot ");
        sb2.append(AppMonitor.INSTANCE.isHomeActivityTop());
        map.put("activity_info", StringBuilderCache.release(sb2));
        c1046610dEW.LIZ.put("fragment_info", C1053000dOp.LIZ(absFragment, name));
        C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
        ReportType reportType = ReportType.NORMAL;
        c1064290dh2.getClass();
        C1064290dh2.LIZLLL("commentlog", c1046610dEW, reportType);
    }
}
