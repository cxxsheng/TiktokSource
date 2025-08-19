package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711330uWe {
    public static final C1719280ujT LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        C1719280ujT.k.getClass();
        if (context instanceof ContextThemeWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof FragmentActivity) {
            try {
                InjectionAware injectionAwareClosestInjectionAware = RipsDslKt.closestInjectionAware(context, RipsScene.ChatRoom);
                if (injectionAwareClosestInjectionAware != null) {
                    return (C1719280ujT) injectionAwareClosestInjectionAware.LIZ(C1719280ujT.class, null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.rip", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
