package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.push.ActivityLifecycleAdapter;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.ThreadPlus;

/* renamed from: X.0HZT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZT implements InterfaceC447360HZj {
    public final Context LIZ;
    public final C0HZL LIZIZ = new ActivityLifecycleAdapter() { // from class: X.0HZL
        @Override // com.bytedance.common.push.ActivityLifecycleAdapter, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (ActivityLifecycleObserver.getIns().isBackGround()) {
                C0HZT c0hzt = this.a;
                c0hzt.getClass();
                ThreadPlus.submitRunnable(new C0HZJ(c0hzt));
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HZL] */
    public C0HZT(Context context) {
        this.LIZ = context;
    }
}
