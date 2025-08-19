package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163990gHq {
    @JvmStatic
    public static TabFeedManager LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        TabFeedManager tabFeedManager = (TabFeedManager) ViewModelProviders.of(fragmentActivity).get(TabFeedManager.class);
        ((C1170430gSE) tabFeedManager.c.getValue()).LIZ = fragmentActivity;
        return tabFeedManager;
    }
}
