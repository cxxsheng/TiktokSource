package X;

import android.os.Looper;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PagePlayEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dtn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072200dtn extends ViewModel implements InterfaceC1072110dte {
    public boolean c;
    public Boolean d;
    public boolean e;
    public InterfaceC1052840dOZ h;
    public int i;
    public final C1072130dtg<Boolean> a = new C1072130dtg<>();
    public final C1072130dtg<PlayStateEvent> b = new C1072130dtg<>();
    public final C1072130dtg<PagePlayEvent> f = new C1072130dtg<>();
    public final C1072130dtg<PagePlayEvent> g = new C1072130dtg<>();

    @Override // X.InterfaceC1072110dte
    public final C1072130dtg LLLILZLLLI() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.h = null;
    }

    public final void Yk1(boolean z) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            this.a.LJIIIIZZ(Boolean.valueOf(z));
        } else {
            this.a.LJII(Boolean.valueOf(z));
        }
    }
}
