package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209431BSo implements Observer<C1016980cSj> {
    public final InterfaceC2209471BSs a;

    public C2209431BSo(InterfaceC2209471BSs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        C1016980cSj nodeSwitchInfo = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(nodeSwitchInfo, "nodeSwitchInfo");
        Bundle bundle = nodeSwitchInfo.LIZJ;
        boolean z2 = false;
        if (bundle != null) {
            z = bundle.getBoolean("isForcedRefreshView", false);
        } else {
            z = false;
        }
        Bundle bundle2 = nodeSwitchInfo.LIZJ;
        if (bundle2 != null) {
            z2 = bundle2.getBoolean("isInit", false);
        }
        this.a.LJJLJLI(nodeSwitchInfo.LIZIZ, nodeSwitchInfo.LIZ, z, z2, nodeSwitchInfo.LIZJ);
    }
}
