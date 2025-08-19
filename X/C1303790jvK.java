package X;

import Y.ACallableS15S1300000_28;
import android.os.Bundle;
import android.view.View;
import android.widget.TabHost;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1303790jvK extends C1BUZ implements C1BQI {
    @Override // X.C1BQI
    public final void bY(Class<?> cls) {
        try {
            FragmentTabHost fragmentTabHost = this.a;
            if (fragmentTabHost != null) {
                fragmentTabHost.removeFragment(cls);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.TabChangeManagerProxy", "remfr", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // X.C1BQI
    public final void eX0(Class<?> cls) {
        try {
            FragmentTabHost fragmentTabHost = this.a;
            if (fragmentTabHost != null) {
                fragmentTabHost.removeTabInfo(cls);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.TabChangeManagerProxy", "removeTab", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // X.C1BQI
    public final void Of(Bundle bundle, String str, Class cls) {
        String str2;
        FragmentTabHost fragmentTabHost = this.a;
        if (fragmentTabHost != null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            TabHost.TabSpec tabSpecNewTabSpec = fragmentTabHost.newTabSpec(str2);
            Intrinsics.checkNotNullExpressionValue(tabSpecNewTabSpec, "newTabSpec(...)");
            if (C159800cb.LIZ) {
                tabSpecNewTabSpec.setIndicator(new View(this.a.getContext()));
            } else {
                tabSpecNewTabSpec.setIndicator(str);
            }
            try {
                this.a.addTab(tabSpecNewTabSpec, cls, bundle);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.TabChangeManagerProxy", "a", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                return;
            }
        }
        Task.call(new ACallableS15S1300000_28(this, str, cls, bundle, 5), Task.UI_THREAD_EXECUTOR);
    }
}
