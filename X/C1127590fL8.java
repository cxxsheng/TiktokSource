package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fL8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127590fL8 extends AbstractC1127610fLA {
    public final String LIZIZ;
    public final Pair<Float, Float> LIZJ;
    public final Boolean LIZLLL;
    public final C1130450fPk LJ;

    @Override // X.InterfaceC1129060fNV
    public final void getExtra() {
    }

    @Override // X.InterfaceC1129060fNV
    public final int getPriority() {
        return 100;
    }

    @Override // X.InterfaceC1129060fNV
    public final void getType() {
    }

    @Override // X.InterfaceC1129060fNV
    public final Boolean LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1129060fNV
    public final Pair<Float, Float> LJII() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1129060fNV
    public final C1130450fPk LJIIIIZZ() {
        return this.LJ;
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

    @Override // X.InterfaceC1129060fNV
    public final String getName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nearby_pendant_");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1127610fLA, X.InterfaceC1129060fNV
    public final Set<C1127460fKv> LJFF() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (Intrinsics.areEqual(this.LIZIZ, "dual_idpt")) {
            linkedHashSet.add(new C1127460fKv("groupbuy", "nearby_groupbuy_idpt", (String) null, 12));
            return linkedHashSet;
        }
        if (Intrinsics.areEqual(this.LIZIZ, "life")) {
            linkedHashSet.add(new C1127460fKv("homepage", "nearby_groupbuy", (String) null, 12));
            return linkedHashSet;
        }
        linkedHashSet.add(new C1127460fKv("homepage", "nearby", (String) null, 12));
        return linkedHashSet;
    }

    public C1127590fL8(String style, Pair<Float, Float> initPosition) {
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(initPosition, "initPosition");
        this.LIZIZ = style;
        this.LIZJ = initPosition;
        this.LIZLLL = Boolean.FALSE;
        this.LJ = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, false, 0, -134217729);
    }
}
