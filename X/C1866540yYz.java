package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImageLoadSampleSetting;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImImageLoaderMonitorVM;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Random;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866540yYz {
    @JvmStatic
    public static final ImImageLoaderMonitorVM LIZ() {
        FragmentActivity fragmentActivity;
        ImImageLoaderMonitorVM imImageLoaderMonitorVM;
        String str;
        boolean z;
        Activity activityLIZ = C1728540uyP.LIZ();
        if (activityLIZ instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityLIZ;
        } else {
            fragmentActivity = null;
        }
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) || fragmentActivity == null || (imImageLoaderMonitorVM = (ImImageLoaderMonitorVM) C1754270vdu.LIZIZ().LJJJLZIJ(fragmentActivity, ImImageLoaderMonitorVM.class)) == null) {
            return null;
        }
        String simpleName = fragmentActivity.getClass().getSimpleName();
        if (!Intrinsics.areEqual(simpleName, "ChatRoomActivity") && !Intrinsics.areEqual(simpleName, "SelectChatMsgActivity")) {
            str = "other";
        } else {
            str = "chat";
        }
        imImageLoaderMonitorVM.b = str;
        if (new Random(System.currentTimeMillis()).nextFloat() <= ((Number) ImageLoadSampleSetting.LIZ.getValue()).floatValue()) {
            z = true;
        } else {
            z = false;
        }
        imImageLoaderMonitorVM.a = z;
        return imImageLoaderMonitorVM;
    }
}
