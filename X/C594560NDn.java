package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.api.preconnect.PreConnectAbilityExt;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594560NDn implements InterfaceC589320MxD {
    public final LifecycleOwner a;
    public final InterfaceC415770GBw b;

    @Override // X.InterfaceC589320MxD
    public final int E() {
        return 4;
    }

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 1;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        return false;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        PreConnectAbilityExt.INSTANCE.preConnectHost(PreConnectAbility.LIZ, this.a, C415740GBt.LIZ, this.b);
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }

    public C594560NDn(LifecycleOwner lifecycleOwner, InterfaceC415770GBw preConnectController) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(preConnectController, "preConnectController");
        this.a = lifecycleOwner;
        this.b = preConnectController;
    }
}
