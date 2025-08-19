package X;

import android.content.ComponentCallbacks2;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1168890gPk extends AbstractC1169740gR7<Unit> {
    public final String e;
    public final int[] f;
    public final int g;
    public final When h;
    public final boolean i;

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        return this.h;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return this.e;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.BACKGROUND;
    }

    @Override // X.AbstractC1169740gR7
    public /* bridge */ /* synthetic */ Unit LJFF() {
        LJI();
        return Unit.INSTANCE;
    }

    public void LJI() {
        InterfaceC1168880gPj interfaceC1168880gPj;
        ComponentCallbacks2 activity;
        C1169890gRM c1169890gRMLIZ;
        InterfaceC1168880gPj interfaceC1168880gPj2;
        C1168910gPm c1168910gPm = this.a;
        if (c1168910gPm != null && (interfaceC1168880gPj = c1168910gPm.LIZ) != null && (activity = interfaceC1168880gPj.getActivity()) != null) {
            if (activity instanceof C0QLV) {
                InterfaceC1017790cU2 inflater = ((C0QLV) activity).getInflater();
                if (inflater instanceof AbstractC673860QOn) {
                    C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                    int[] iArr = this.f;
                    if (iArr.length == 1) {
                        c673850QOmLJ.LIZ(iArr[0], this.g);
                    } else {
                        int i = this.g;
                        for (int i2 = 0; i2 < i; i2++) {
                            for (int i3 : this.f) {
                                c673850QOmLJ.LIZ(i3, 1);
                            }
                        }
                    }
                    C1168910gPm c1168910gPm2 = this.a;
                    if (c1168910gPm2 != null && (interfaceC1168880gPj2 = c1168910gPm2.LIZ) != null) {
                        c1169890gRMLIZ = interfaceC1168880gPj2.LIZ();
                    } else {
                        c1169890gRMLIZ = null;
                    }
                    if (inflater instanceof InterfaceC1168900gPl) {
                        if (this.i) {
                            ((InterfaceC1168900gPl) inflater).LIZJ(c673850QOmLJ, AFLambdaS324S0000000_26.get$arr$(829));
                            return;
                        } else if (c1169890gRMLIZ != null) {
                            ((InterfaceC1168900gPl) inflater).LIZIZ(c673850QOmLJ, c1169890gRMLIZ);
                            return;
                        } else {
                            c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                            return;
                        }
                    }
                    c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                    return;
                }
                return;
            }
            return;
        }
        throw new RuntimeException("Task context is null.");
    }

    public /* synthetic */ C1168890gPk(String str, int[] iArr, int i) {
        this(str, iArr, i, When.SEARCH_PAGE_BOOT_FINISH, false);
    }

    public /* synthetic */ C1168890gPk(String str, int i, int i2) {
        this(str, i, i2, When.SEARCH_PAGE_BOOT_FINISH, false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1168890gPk(String id, int i, int i2, When whenWillTrigger, boolean z) {
        this(id, new int[]{i}, i2, whenWillTrigger, z);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(whenWillTrigger, "whenWillTrigger");
    }

    public C1168890gPk(String id, int[] layouts, int i, When whenWillTrigger, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(layouts, "layouts");
        Intrinsics.checkNotNullParameter(whenWillTrigger, "whenWillTrigger");
        this.e = id;
        this.f = layouts;
        this.g = i;
        this.h = whenWillTrigger;
        this.i = z;
    }
}
