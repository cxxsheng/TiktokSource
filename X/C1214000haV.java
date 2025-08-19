package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotSharePanelFragmentImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0haV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214000haV {
    @JvmStatic
    public static ScreenshotSharePanelFragmentImpl LIZ(FragmentActivity activity, String ssKey, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(ssKey, "ssKey");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        if (supportFragmentManager == null) {
            return null;
        }
        ScreenshotSharePanelFragmentImpl screenshotSharePanelFragmentImpl = new ScreenshotSharePanelFragmentImpl();
        Bundle bundle = new Bundle();
        bundle.putString("ss_key", ssKey);
        screenshotSharePanelFragmentImpl.setArguments(bundle);
        screenshotSharePanelFragmentImpl.onlyShareInside = z;
        screenshotSharePanelFragmentImpl.outerEventListener = C1213990haU.LIZ;
        screenshotSharePanelFragmentImpl.show(supportFragmentManager, ssKey);
        return screenshotSharePanelFragmentImpl;
    }
}
