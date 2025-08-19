package X;

import Y.AObjectS82S0200000_26;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359771HIu extends C1HJ4<C884030YfO> implements C1HJL {
    @Override // X.C1HJL
    public final BottomBarConfig LIZLLL() {
        return ((C884030YfO) this.LIZ).Yk1();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2359771HIu(C884030YfO vm) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
    }

    @Override // X.C1HJL
    public final void LIZIZ(LifecycleOwner owner, AObjectS82S0200000_26 observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C884030YfO c884030YfO = (C884030YfO) this.LIZ;
        c884030YfO.getClass();
        c884030YfO.e.observe(owner, observer);
    }
}
