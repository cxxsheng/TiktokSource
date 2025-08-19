package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.matelist.MateListManageFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FFP extends C0FFN implements InterfaceC19394510nU {
    public boolean e;
    public int f;

    @Override // X.InterfaceC19394510nU
    public final boolean LJJJZ() {
        return true;
    }

    @Override // X.InterfaceC19394510nU
    public final void LJIILLIIL() {
        LifecycleOwner lifecycleOwner = this.c;
        if (lifecycleOwner != null && lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLazyData, isLazyMode:");
            sb.append(this.e);
            sb.append(", count:");
            sb.append(this.f);
            LIZLLL(StringBuilderCache.release(sb));
            if (this.e && this.f == 0) {
                LIZJ("setLazyData");
            }
            this.f++;
            return;
        }
        LIZLLL("setLazyData, view not valid");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0FFP(MateListManageFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.C0FFK
    public final void LIZIZ(Bundle bundle) {
        if (!this.e) {
            LIZJ("create");
        }
    }

    @Override // X.InterfaceC19394510nU
    public final void Mw(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLazyMode ");
        sb.append(z);
        LIZLLL(StringBuilderCache.release(sb));
        this.e = z;
    }
}
