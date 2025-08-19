package X;

import android.app.Application;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618920O9f {
    public static FakeViewRoot LIZ;

    public static FakeViewRoot LIZ(FragmentActivity fragmentActivity) {
        ViewGroup viewGroup;
        if (fragmentActivity == null) {
            return null;
        }
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        FakeViewRoot fakeViewRoot = new FakeViewRoot(applicationLIZ, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fakeViewRoot, new FrameLayout.LayoutParams(-1, -1));
        fakeViewRoot.setFocusable(false);
        fakeViewRoot.setClickable(false);
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow());
        if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
            viewGroup.addView(fakeViewRoot);
        }
        fakeViewRoot.setBindActivity(fragmentActivity);
        LIZ = fakeViewRoot;
        return fakeViewRoot;
    }
}
