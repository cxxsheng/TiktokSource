package X;

import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupIdLogEventSetting;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0vEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738670vEk implements InterfaceC1866490yYu {
    public static final C1738670vEk a = new C1738670vEk();
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static Disposable f;

    public static void LIZ() {
        if (!ImGroupIdLogEventSetting.LIZ()) {
            return;
        }
        b = null;
        c = null;
        d = null;
        e = null;
    }

    public static String LIZIZ() {
        if (!ImGroupIdLogEventSetting.LIZ()) {
            return "";
        }
        if (Intrinsics.areEqual(b, "feed_tab_change")) {
            c = null;
            return d;
        }
        d = null;
        e = null;
        return c;
    }

    static {
        final FragmentActivity fragmentActivity;
        boolean z;
        if (ImGroupIdLogEventSetting.LIZ()) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) mainActivity;
            } else {
                fragmentActivity = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init, ");
            if (fragmentActivity != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            IMLog.i(StringBuilderCache.release(sb));
            if (fragmentActivity != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity, new Runnable() { // from class: X.0vEl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PlatformAbility.LIZIZ.getAwemeMain().B0(fragmentActivity, C1738670vEk.a);
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1866490yYu
    public final void onTabChange(String str, String str2) {
        Disposable disposable;
        String aid;
        try {
            if (ImGroupIdLogEventSetting.LIZ()) {
                IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                if (Intrinsics.areEqual(str, "NOTIFICATION") && (Intrinsics.areEqual(str2, "HOME") || Intrinsics.areEqual(str2, "FAMILIAR"))) {
                    f = Observable.timer(10L, TimeUnit.SECONDS).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(243), 96), new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(244), 96));
                    String authorUid = null;
                    c = null;
                    Pair<String, Aweme> lastPageAweme = proxy.getLastPageAweme(str2);
                    if (lastPageAweme != null) {
                        kotlin.Pair pair = new kotlin.Pair(lastPageAweme.first, lastPageAweme.second);
                        b = "feed_tab_change";
                        Aweme aweme = (Aweme) pair.getSecond();
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        d = aid;
                        Aweme aweme2 = (Aweme) pair.getSecond();
                        if (aweme2 != null) {
                            authorUid = aweme2.getAuthorUid();
                        }
                        e = authorUid;
                        return;
                    }
                    return;
                }
                Disposable disposable2 = f;
                if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = f) != null) {
                    disposable.dispose();
                }
                LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.ut.las2", "fetnot2", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
    }
}
