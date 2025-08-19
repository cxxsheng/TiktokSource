package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.C06RW;
import X.C06TS;
import X.C1673506aA;
import X.C1792506tM;
import X.C18561078q;
import X.InterfaceC1792606tN;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AssembledSettingLoader extends C06RW {
    public final Lazy h;

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        if (!C18561078q.LIZ(this.b)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(ToolbarButton.ASSEMBLED_SETTING);
    }

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        C1673506aA.LIZJ().LIZJ((C06TS) this.h.getValue(), ToolbarButton.ASSEMBLED_SETTING);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssembledSettingLoader(C1792506tM env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(217));
    }
}
