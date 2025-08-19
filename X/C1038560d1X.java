package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.log.ReportTool;
import com.ss.android.ugc.aweme.log.ReportType;
import java.util.Map;

/* renamed from: X.0d1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038560d1X {
    public static final /* synthetic */ int LIZ = 0;

    public static C2033807rB LIZ(LifecycleOwner lifecycleOwner) {
        String simpleName;
        if (lifecycleOwner instanceof Fragment) {
            Fragment fragment = (Fragment) lifecycleOwner;
            if (C1044620dBJ.LJJJJJ(fragment)) {
                return (C2033807rB) ViewModelProviders.of(fragment).get(C2033807rB.class);
            }
            C1046610dEW c1046610dEW = new C1046610dEW("dataStore getDataViewModel error ", null);
            c1046610dEW.LIZ.put("isAdd", String.valueOf(fragment.isAdded()));
            c1046610dEW.LIZ.put("isDetach", String.valueOf(fragment.isDetached()));
            Map<String, String> map = c1046610dEW.LIZ;
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                simpleName = activity.getClass().getSimpleName();
            } else {
                simpleName = "null";
            }
            map.put("activity", simpleName);
            c1046610dEW.LIZJ(ReportTool.CUSTOM_EXCEPTION);
            C1064290dh2 c1064290dh2 = C1064340dh7.LIZIZ;
            ReportType reportType = ReportType.NORMAL;
            c1064290dh2.getClass();
            C1064290dh2.LIZLLL("commentlog_data_store", c1046610dEW, reportType);
            return null;
        }
        if (lifecycleOwner instanceof FragmentActivity) {
            return (C2033807rB) ViewModelProviders.of((FragmentActivity) lifecycleOwner).get(C2033807rB.class);
        }
        throw new IllegalArgumentException("argument lifecycleOwner should be Fragment or FragmentActivity");
    }
}
