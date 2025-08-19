package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0yUO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863690yUO {
    public static final C1863690yUO LIZ = new C1863690yUO();
    public static final C1863680yUN LIZIZ = new ActivityStack.OnAppBackGroundListener() { // from class: X.0yUN
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mInMessageTab:");
            sb.append(C1863670yUM.LIZ);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (C1863670yUM.LIZ()) {
                C1863670yUM.LIZIZ();
            }
            ImPlaneEntranceViewManager.LIZ("onAppBackground");
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inMessageList:");
            sb.append(C1863670yUM.LIZ());
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (C1863670yUM.LIZ()) {
                IMInternalProxy.get().getMobService().LIZJ();
            }
        }
    };
    public static boolean LIZJ;

    @Subscribe
    public final void onTabChangeEvent(C1008700cFN c1008700cFN) {
        if (c1008700cFN == null) {
            return;
        }
        if (TextUtils.equals("NOTIFICATION", c1008700cFN.LIZIZ)) {
            C1863670yUM.LIZJ(true);
        } else {
            C1863670yUM.LIZJ(false);
        }
    }
}
