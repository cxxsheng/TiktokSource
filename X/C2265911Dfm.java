package X;

import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265911Dfm extends ViewModel implements InterfaceC2265921Dfn {
    public static final /* synthetic */ int b = 0;
    public final InterfaceC2265921Dfn a;

    @Override // X.InterfaceC2265921Dfn
    public final Boolean Rw0() {
        return this.a.Rw0();
    }

    @Override // X.InterfaceC2265921Dfn
    public final String Z91() {
        return this.a.Z91();
    }

    @Override // X.InterfaceC2265921Dfn
    public final NextLiveData<C0XZ0> Zt() {
        return this.a.Zt();
    }

    @Override // X.InterfaceC2265921Dfn
    public final NextLiveData<Float> getCurrentOffset() {
        return this.a.getCurrentOffset();
    }

    @Override // X.InterfaceC2265921Dfn
    public final NextLiveData<C1681970tlI> nT0() {
        return this.a.nT0();
    }

    @Override // X.InterfaceC2265921Dfn
    public final void onActivityResume() {
        this.a.onActivityResume();
    }

    @Override // X.InterfaceC2265921Dfn
    public final PadMultiScreenState state() {
        return this.a.state();
    }

    public C2265911Dfm(C2265871Dfi proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.a = proxy;
    }

    @Override // X.InterfaceC2265921Dfn
    public final void Zp0(C1681970tlI splitStatus) {
        Intrinsics.checkNotNullParameter(splitStatus, "splitStatus");
        this.a.Zp0(splitStatus);
    }

    @Override // X.InterfaceC2265921Dfn
    public final void H71(View view, int i, float f, int i2, int i3, int i4, String str) {
        this.a.H71(view, i, f, i2, i3, i4, str);
    }
}
