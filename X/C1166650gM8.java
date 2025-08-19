package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0gM8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166650gM8 implements ByteXGenericLifecycleObserver {
    public static volatile boolean b;
    public static volatile boolean c;
    public static C1166630gM6 d;
    public static boolean e;
    public static boolean f;
    public static final C1166650gM8 a = new C1166650gM8();
    public static final CopyOnWriteArrayList<InterfaceC1166690gMC<C1166630gM6>> g = new CopyOnWriteArrayList<>();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        b = false;
        g.clear();
    }

    public static void LIZ(C1166630gM6 c1166630gM6, Integer num, boolean z) {
        int iIntValue;
        if (!b) {
            if (z) {
                if (!c) {
                    c = true;
                    AccountService.LIZLLL().addLoginOrLogoutListener(new C1166710gME());
                }
            } else {
                return;
            }
        }
        if ((!f || z) && c1166630gM6 != null) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            c1166630gM6.LJJII(iIntValue);
            d = c1166630gM6;
            EventBusWrapper.post(new C1166560gLz(c1166630gM6));
            f = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchGoldManager ");
            sb.append(d);
            CrashlyticsWrapper.log("fortune", StringBuilderCache.release(sb));
            while (true) {
                CopyOnWriteArrayList<InterfaceC1166690gMC<C1166630gM6>> copyOnWriteArrayList = g;
                if (!copyOnWriteArrayList.isEmpty()) {
                    copyOnWriteArrayList.remove(0).onDone();
                } else {
                    return;
                }
            }
        }
    }
}
