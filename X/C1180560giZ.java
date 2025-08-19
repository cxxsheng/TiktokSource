package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.tabguide.TabImageViewModel;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.TabGuideType;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0giZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180560giZ {
    @JvmStatic
    public static TabImageViewModel LIZIZ() {
        Activity activity;
        WeakReference<Activity> weakReferenceQ = C1IUN.LIZJ.Q();
        if (weakReferenceQ == null || (activity = weakReferenceQ.get()) == null || !(activity instanceof FragmentActivity)) {
            return null;
        }
        return LIZ((FragmentActivity) activity);
    }

    @JvmStatic
    public static TabImageViewModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (TabImageViewModel) ViewModelProviders.of(activity).get(TabImageViewModel.class);
    }

    @JvmStatic
    public static IconInfo LIZJ(C1180550giY tabImageInfo) {
        Intrinsics.checkNotNullParameter(tabImageInfo, "tabImageInfo");
        IconInfo iconInfo = new IconInfo();
        iconInfo.setTabType(tabImageInfo.LJIIIZ());
        iconInfo.setType(TabGuideType.ALIENATION.getValue());
        iconInfo.setText(tabImageInfo.LJIIJ());
        iconInfo.setClickable(true);
        return iconInfo;
    }
}
