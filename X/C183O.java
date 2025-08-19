package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.183O, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C183O extends C1627510sLS implements C1HOY {
    public static final /* synthetic */ int j = 0;
    public C903060ZOb b;
    public C903220ZOr c;
    public Pair<Integer, Integer> d;
    public C903220ZOr e;
    public C903060ZOb f;
    public Function0<Unit> g;
    public C903270ZOw h;
    public final NextLiveData<Boolean> i = new NextLiveData<>();

    public final void cl1(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HOY
    public final void li0(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HOY
    public final void pk() {
        this.h = null;
    }

    public final C903220ZOr al1() {
        C903220ZOr c903220ZOr = this.c;
        if (c903220ZOr == null) {
            return this.e;
        }
        return c903220ZOr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Integer, Integer> Zk1() {
        AnonymousClass1011 anonymousClass1011;
        boolean z;
        Pair<Integer, Integer> pair = this.d;
        NextLiveData nextLiveDataLJIIIZ = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService().LJIIIZ();
        if (nextLiveDataLJIIIZ != null) {
            anonymousClass1011 = (AnonymousClass1011) nextLiveDataLJIIIZ.getValue();
        } else {
            anonymousClass1011 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFoldScreenOutputParam gameParams:");
        boolean z2 = true;
        if (pair != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" revParams:");
        if (anonymousClass1011 == null) {
            z2 = false;
        }
        sb.append(z2);
        ALogger.d("GameStickerContext", StringBuilderCache.release(sb));
        Pair<Integer, Integer> pair2 = this.d;
        if (pair2 == null) {
            if (anonymousClass1011 == null) {
                return null;
            }
            return new Pair<>(Integer.valueOf((int) anonymousClass1011.LIZ.LIZJ), Integer.valueOf((int) anonymousClass1011.LIZ.LIZLLL));
        }
        return pair2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C903060ZOb bl1() {
        AnonymousClass1011 anonymousClass1011;
        boolean z;
        C903060ZOb c903060ZOb = this.b;
        NextLiveData nextLiveDataLJIIIZ = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevLinkControlService().LJIIIZ();
        if (nextLiveDataLJIIIZ != null) {
            anonymousClass1011 = (AnonymousClass1011) nextLiveDataLJIIIZ.getValue();
        } else {
            anonymousClass1011 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLandscapeOutputParam gameParams:");
        boolean z2 = true;
        if (c903060ZOb != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" revParams:");
        if (anonymousClass1011 == null) {
            z2 = false;
        }
        sb.append(z2);
        ALogger.d("GameStickerContext", StringBuilderCache.release(sb));
        if (c903060ZOb == null) {
            if (anonymousClass1011 == null) {
                return null;
            }
            C1758790vlC c1758790vlC = anonymousClass1011.LIZIZ;
            float f = c1758790vlC.LIZ;
            float f2 = c1758790vlC.LIZIZ;
            float f3 = c1758790vlC.LIZJ;
            float f4 = c1758790vlC.LIZLLL;
            C1758790vlC c1758790vlC2 = anonymousClass1011.LIZ;
            return new C903060ZOb(f, f2, f3, f4, c1758790vlC2.LIZ, c1758790vlC2.LIZIZ, c1758790vlC2.LIZJ, c1758790vlC2.LIZLLL);
        }
        return c903060ZOb;
    }

    @Override // X.C1HOY
    public final void Ir0(Function0<Unit> function0) {
        this.g = function0;
    }

    @Override // X.C1HOY
    public final void jQ0(C903220ZOr c903220ZOr) {
        this.c = c903220ZOr;
    }

    @Override // X.C1HOY
    public final void B81(C903060ZOb c903060ZOb) {
        if (FoldScreenUtils.LJFF()) {
            this.f = c903060ZOb;
            Function0<Unit> function0 = this.g;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // X.C1HOY
    public final void JZ0(C903060ZOb c903060ZOb) {
        Function0<Unit> function0;
        this.b = c903060ZOb;
        if (FoldScreenUtils.LJFF() && (function0 = this.g) != null) {
            function0.invoke();
        }
    }

    public final void dl1(C903220ZOr c903220ZOr) {
        if (FoldScreenUtils.LJFF()) {
            this.e = c903220ZOr;
        }
    }

    public final void el1(Pair<Integer, Integer> pair) {
        if (FoldScreenUtils.LJFF()) {
            this.d = pair;
            Function0<Unit> function0 = this.g;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // X.C1HOY
    public final void th0(boolean z) {
        this.i.setValue(Boolean.valueOf(z));
    }
}
