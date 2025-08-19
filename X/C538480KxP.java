package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538480KxP {
    public static final void LIZ(FragmentActivity fragmentActivity, Intent intent, InterfaceC538280Kx5 interfaceC538280Kx5) {
        int iUV;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkExpressionValueIsNotNull(supportFragmentManager, "supportFragmentManager");
        C540270L0s c540270L0sLIZ = C538490KxQ.LIZ(supportFragmentManager, false);
        synchronized (c540270L0sLIZ) {
            iUV = c540270L0sLIZ.uV();
            c540270L0sLIZ.d.put(Integer.valueOf(iUV), interfaceC538280Kx5);
        }
        try {
            c540270L0sLIZ.startActivityForResult(intent, iUV);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.res.TimonResultFragment", "startActivityForResultInner", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
