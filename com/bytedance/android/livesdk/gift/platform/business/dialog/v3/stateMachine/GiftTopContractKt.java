package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.AbstractC1652570szs;
import X.C1651970syu;
import X.InterfaceC21118517ds;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftTopContractKt {
    public static final boolean isGroupMode(GiftTopViewState.Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode != GiftTopViewState.Mode.Group && mode != GiftTopViewState.Mode.GroupContainer) {
            return false;
        }
        return true;
    }

    public static final String simpleStateString(C1651970syu<GiftTopViewState> c1651970syu, GiftTopViewState state) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftTopViewState{mode=");
        InterfaceC21118517ds<GiftTopViewState, GiftTopViewState.Mode> mode = state.getMode();
        c1651970syu.getClass();
        sb.append(AbstractC1652570szs.LIZIZ(mode));
        sb.append(",showDetail=");
        sb.append(((Boolean) AbstractC1652570szs.LIZIZ(state.getShowDetail())).booleanValue());
        sb.append(",visible=");
        sb.append(((Boolean) AbstractC1652570szs.LIZIZ(state.getVisibility())).booleanValue());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
