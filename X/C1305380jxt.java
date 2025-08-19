package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.notice.api.INoticeUnreadCount;
import com.ss.android.ugc.aweme.teen.notice.api.ITeenNoticeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0jxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305380jxt implements InterfaceC1303640jv5, InterfaceC282510AvW {
    public boolean b;
    public TeenAmeBaseFragment c;
    public final INoticeUnreadCount a = ((ITeenNoticeService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ITeenNoticeService.class))).getNoticeCount();
    public final C1305370jxs d = new AbstractC1307960k23() { // from class: X.0jxs
        @Override // X.AbstractC1307960k23
        public final void LIZIZ() {
            this.LIZ.a.pullNoticeCount();
        }

        @Override // X.AbstractC1307960k23
        public final void LIZJ() {
            this.LIZ.a.clear();
        }
    };

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        C1305410jxw.onCreate(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        C1305410jxw.onPause(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        C1305410jxw.onResume(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        C1305410jxw.onStart(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        C1305410jxw.onStop(this);
    }

    @Override // X.InterfaceC282510AvW
    public final void onDestroy() {
        Lifecycle lifecycle;
        C1305410jxw.onDestroy(this);
        TeenAmeBaseFragment teenAmeBaseFragment = this.c;
        if (teenAmeBaseFragment != null && (lifecycle = teenAmeBaseFragment.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.d);
        this.a.clear();
        this.c = null;
    }

    @Override // X.InterfaceC1303640jv5
    public final void K3(String str, String str2) {
        if (Intrinsics.areEqual(str, "TEEN_TAB_MESSAGE") && !Intrinsics.areEqual(str, str2)) {
            this.a.clear();
        }
        if (Intrinsics.areEqual(str2, "TEEN_TAB_MESSAGE") && !Intrinsics.areEqual(str, str2)) {
            this.a.clearAllNoticeRedDot();
        }
    }
}
