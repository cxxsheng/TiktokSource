package X;

import com.bytedance.android.dynamic.TabItemKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947860afF {
    public final C948390ag6 LIZ;
    public final int LIZIZ;
    public final Function0<? extends TabItemKey> LIZJ;
    public final Function1<? super C948390ag6, Unit> LIZLLL;

    public C947860afF(C948390ag6 tab, int i, Function0<? extends TabItemKey> selectedTab, Function1<? super C948390ag6, Unit> onSelect) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        this.LIZ = tab;
        this.LIZIZ = i;
        this.LIZJ = selectedTab;
        this.LIZLLL = onSelect;
    }
}
