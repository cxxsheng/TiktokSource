package X;

import android.text.TextUtils;
import android.widget.TabHost;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303560jux extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public FragmentTabHost a;
    public String b;
    public String c;
    public int d;
    public final List<InterfaceC1303590jv0> e = new CopyOnWriteArrayList();
    public Function1<? super String, Unit> f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a = null;
        ((CopyOnWriteArrayList) this.e).clear();
    }

    public final void Zk1(final InterfaceC1303590jv0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.e).add(listener);
        if (listener instanceof LifecycleOwner) {
            ((LifecycleOwner) listener).getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.0juy
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        ((CopyOnWriteArrayList) this.a.e).remove(listener);
                    }
                }
            });
        }
    }

    public static void al1(C1303560jux c1303560jux, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        int i = c1303560jux.d + 1;
        c1303560jux.d = i;
        c1303560jux.bl1(i, tag, false);
    }

    public static void Yk1(C1303560jux c1303560jux, Class cls, String str) {
        FragmentTabHost fragmentTabHost = c1303560jux.a;
        if (fragmentTabHost != null) {
            TabHost.TabSpec tabSpecNewTabSpec = fragmentTabHost.newTabSpec(str);
            if (tabSpecNewTabSpec != null) {
                tabSpecNewTabSpec.setIndicator(str);
            }
            if (fragmentTabHost != null) {
                try {
                    fragmentTabHost.addTab(tabSpecNewTabSpec, cls, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.ut.tab31", "a", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
    }

    public final void bl1(final int i, final String str, final boolean z) {
        if (this.a == null && this.c == null && TextUtils.equals("TEEN_TAB_HOME", str)) {
            this.b = null;
            this.c = str;
        }
        FragmentTabHost fragmentTabHost = this.a;
        if (fragmentTabHost != null) {
            if (this.d > i) {
                return;
            }
            Intrinsics.checkNotNull(fragmentTabHost);
            fragmentTabHost.setCurrentTabByTag(str);
            this.b = this.c;
            this.c = str;
            Function1<? super String, Unit> function1 = this.f;
            if (function1 != null) {
                function1.invoke(str);
            }
            Iterator it = ((CopyOnWriteArrayList) this.e).iterator();
            while (it.hasNext()) {
                ((InterfaceC1303590jv0) it.next()).K3(this.c, this.b);
            }
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0juz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.bl1(i, str, z);
            }
        });
    }
}
