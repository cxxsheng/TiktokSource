package X;

import Y.ACallableS15S1300000_28;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TabHost;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import bolts.Task;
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

/* renamed from: X.0jv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303610jv2 extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public FragmentTabHost a;
    public String b;
    public String c;
    public int d;
    public FragmentManager e;
    public final List<InterfaceC1303640jv5> f = new CopyOnWriteArrayList();
    public Function1<? super String, Unit> g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a = null;
        ((CopyOnWriteArrayList) this.f).clear();
    }

    public final void Yk1(final InterfaceC1303640jv5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.f).add(listener);
        if (listener instanceof LifecycleOwner) {
            ((LifecycleOwner) listener).getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: X.0jv3
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        ((CopyOnWriteArrayList) this.a.f).remove(listener);
                    }
                }
            });
        }
    }

    public final void Zk1(String tag, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        int i = this.d + 1;
        this.d = i;
        al1(i, tag, z);
    }

    public final void Of(Bundle bundle, String str, Class cls) {
        String str2;
        FragmentTabHost fragmentTabHost = this.a;
        if (fragmentTabHost == null) {
            Task.call(new ACallableS15S1300000_28(this, str, cls, bundle, 6), Task.UI_THREAD_EXECUTOR);
            return;
        }
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        TabHost.TabSpec tabSpecNewTabSpec = fragmentTabHost.newTabSpec(str2);
        Intrinsics.checkNotNullExpressionValue(tabSpecNewTabSpec, "newTabSpec(...)");
        tabSpecNewTabSpec.setIndicator(str);
        try {
            fragmentTabHost.addTab(tabSpecNewTabSpec, cls, bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.bot16.tab25", "a", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final void al1(final int i, final String str, final boolean z) {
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
            Function1<? super String, Unit> function1 = this.g;
            if (function1 != null) {
                function1.invoke(str);
            }
            Iterator it = ((CopyOnWriteArrayList) this.f).iterator();
            while (it.hasNext()) {
                ((InterfaceC1303640jv5) it.next()).K3(this.c, this.b);
            }
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0jv4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.al1(i, str, z);
            }
        });
    }
}
