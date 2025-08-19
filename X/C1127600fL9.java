package X;

import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.pendant.config.PendantType;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;

/* renamed from: X.0fL9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127600fL9 extends AbstractC1127630fLC {
    public static final C1127600fL9 LIZLLL = new C1127600fL9();
    public static final Set<C1127460fKv> LJ = C1127640fLD.LIZ();
    public static final C1130450fPk LJFF = new C1130450fPk(0.0f, 0.0f, UIUtils.getStatusBarHeight(UGFileUtilsKt.getContext()) + UIUtils.dip2Px(UGFileUtilsKt.getContext(), 32.0f), UIUtils.dip2Px(UGFileUtilsKt.getContext(), 167.0f), true, false, 0.0f, 0.0f, 0.0f, 0.0f, 2, 0, true, false, 2, -1216352001);

    @Override // X.InterfaceC1129060fNV
    public final void getExtra() {
    }

    @Override // X.InterfaceC1129060fNV
    public final String getName() {
        return "shopping_allowance";
    }

    @Override // X.InterfaceC1129060fNV
    public final int getPriority() {
        return 1000;
    }

    @Override // X.InterfaceC1129060fNV
    public final void getType() {
    }

    @Override // X.InterfaceC1129060fNV
    public final Boolean LJ() {
        return Boolean.TRUE;
    }

    @Override // X.AbstractC1127610fLA, X.InterfaceC1129060fNV
    public final Set<C1127460fKv> LJFF() {
        return LJ;
    }

    @Override // X.InterfaceC1129060fNV
    public final C1130450fPk LJIIIIZZ() {
        return LJFF;
    }

    @Override // X.AbstractC1127630fLC, X.InterfaceC1128430fMU
    public final PendantType getPendantType() {
        return PendantType.SHOPPING_ALLOWANCE;
    }

    @Override // X.InterfaceC1129060fNV
    public final Pair<Float, Float> LJII() {
        return new Pair<>(Float.valueOf(0.0f), Float.valueOf(UIUtils.dip2Px(UGFileUtilsKt.getContext(), 128.0f)));
    }

    @Override // X.InterfaceC1129060fNV
    public final Set<String> LJIIIZ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("SceneEvent");
        linkedHashSet.add("TeenagerMode");
        linkedHashSet.add("SkylightEvent");
        linkedHashSet.add("VideoInfoEvent");
        linkedHashSet.add("PinchMode");
        return linkedHashSet;
    }
}
