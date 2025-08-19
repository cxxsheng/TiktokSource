package X;

import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642720sjz extends AbstractC21113717d6 implements C07VH {
    public final GiftPanelScope a;
    public final InterfaceC2309608uZ<BaseMVIViewModel<?, ?>> b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.AbstractC21113717d6
    public final Collection<BaseMVIViewModel<?, ?>> LIZJ() {
        return this.b;
    }

    @Override // X.AbstractC21113717d6
    public final <STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> BaseMVIViewModel<STATE, ACTION> LIZLLL(Class<? extends BaseMVIViewModel<STATE, ACTION>> type) {
        BaseMVIViewModel<?, ?> next;
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<BaseMVIViewModel<?, ?>> it = this.b.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (type.isInstance(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof BaseMVIViewModel)) {
            return null;
        }
        return next;
    }

    public C1642720sjz(GiftPanelScope scope, C1277710jFG viewModelList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(viewModelList, "viewModelList");
        this.a = scope;
        this.b = viewModelList;
    }
}
