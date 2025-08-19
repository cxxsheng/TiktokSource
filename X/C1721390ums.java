package X;

import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ums, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721390ums {
    public final NestedRipsUI LIZ;
    public final InterfaceC1728110uxi LIZIZ;

    public C1721390ums(NestedRipsUI<?, ?> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        this.LIZIZ = param.getRipsContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void LIZ(T ui, int i, Class<T> uiClazz, Class<L> logicClazz, Class<S> stateClazz) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        NestedRipsUI nestedRipsUI = this.LIZ;
        if (nestedRipsUI instanceof InterfaceC1721500un3) {
            ((InterfaceC1721500un3) nestedRipsUI).getRipsContext().bindInternal(ui, i, uiClazz, logicClazz, stateClazz);
        } else {
            if (!(nestedRipsUI instanceof NestedRipsUI)) {
                return;
            }
            nestedRipsUI.linkToParent(ui);
            this.LIZ.getRipsContext().bindInternal(ui, i, uiClazz, logicClazz, stateClazz);
        }
    }
}
