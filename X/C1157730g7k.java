package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.lynx.ui.LuckyCatLynxView;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157730g7k implements AppStatusCallback {
    public static WeakReference<LuckyCatLynxView> a = null;
    public static final String b;

    static {
        LifecycleSDK.registerAppLifecycleCallbackWithoutPost(new C1157730g7k());
        b = "LynxAppStatusNotifier";
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        LuckyCatLynxView luckyCatLynxView;
        WeakReference<LuckyCatLynxView> weakReference = a;
        if (weakReference != null && (luckyCatLynxView = weakReference.get()) != null && Intrinsics.areEqual(luckyCatLynxView.k, LifecycleSDK.getTopActivity())) {
            if (luckyCatLynxView.l.isTab()) {
                if (luckyCatLynxView.l.isThisFragmentSelected()) {
                    luckyCatLynxView.sendEvent("appResignActive", null);
                    String str = b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appResignActive  ");
                    sb.append(luckyCatLynxView);
                    C1160410gC4.LIZJ(str, StringBuilderCache.release(sb));
                    return;
                }
                C1160410gC4.LIZJ(b, "not send appResignActive. is tab, but not selected");
                return;
            }
            luckyCatLynxView.sendEvent("appResignActive", null);
            String str2 = b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appResignActive  ");
            sb2.append(luckyCatLynxView);
            C1160410gC4.LIZJ(str2, StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        LuckyCatLynxView luckyCatLynxView;
        WeakReference<LuckyCatLynxView> weakReference = a;
        if (weakReference != null && (luckyCatLynxView = weakReference.get()) != null && Intrinsics.areEqual(luckyCatLynxView.k, LifecycleSDK.getTopActivity())) {
            if (luckyCatLynxView.l.isTab()) {
                if (luckyCatLynxView.l.isThisFragmentSelected()) {
                    luckyCatLynxView.sendEvent("appBecomeActive", null);
                    String str = b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("appBecomeActive  ");
                    sb.append(luckyCatLynxView);
                    C1160410gC4.LIZJ(str, StringBuilderCache.release(sb));
                    return;
                }
                C1160410gC4.LIZJ(b, "not send appBecomeActive. is tab, but not selected");
                return;
            }
            luckyCatLynxView.sendEvent("appBecomeActive", null);
            String str2 = b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appBecomeActive  ");
            sb2.append(luckyCatLynxView);
            C1160410gC4.LIZJ(str2, StringBuilderCache.release(sb2));
        }
    }
}
