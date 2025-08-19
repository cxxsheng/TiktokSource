package X;

import android.graphics.Rect;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0F, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D0F implements C1D0J {
    public final List<C1D0C> LIZ;
    public final C2253281D1f LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;

    @Override // X.C1D0J
    public final InterfaceC2253461D1x LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.C1D0J
    public final String getTag() {
        return this.LIZJ;
    }

    @Override // X.C1D0J
    public final int LIZIZ() {
        return this.LIZ.size();
    }

    @Override // X.C1D0J
    public final int LIZ() {
        if (this.LIZ.isEmpty()) {
            return 0;
        }
        return this.LIZ.size() + 2;
    }

    public final boolean LIZLLL() {
        List<C1D0C> list = this.LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C1D0C) it.next()).LIZLLL) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1D1f] */
    public C1D0F(long j, List<C1D0C> postList) {
        Intrinsics.checkNotNullParameter(postList, "postList");
        this.LIZ = postList;
        this.LIZIZ = new InterfaceC2253461D1x(this) { // from class: X.1D1f
            public final C1D0F LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "section");
                this.LIZ = this;
            }

            @Override // X.InterfaceC2253461D1x
            public final int LIZ(C2253301D1h uiConfig, int i) {
                Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
                int iLIZ = this.LIZ.LIZ();
                if (iLIZ != 0 && i != iLIZ - 1) {
                    if (i == 0) {
                        return uiConfig.LIZLLL;
                    }
                    int i2 = uiConfig.LJFF;
                    if (i > i2 && i % i2 == 1) {
                        return uiConfig.LIZJ + uiConfig.LIZLLL;
                    }
                    return uiConfig.LIZJ;
                }
                return uiConfig.LIZIZ;
            }

            @Override // X.InterfaceC2253461D1x
            public final void LIZIZ(C2253301D1h uiConfig, int i, Rect targetRect) {
                int iLIZ;
                int i2;
                Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
                Intrinsics.checkNotNullParameter(targetRect, "targetRect");
                if (!this.LIZ.LIZ.isEmpty() && (iLIZ = this.LIZ.LIZ()) != 0 && i != iLIZ - 1) {
                    int i3 = uiConfig.LJFF;
                    if (i > i3 && i % i3 == 1) {
                        i2 = uiConfig.LJ + uiConfig.LJI;
                    } else {
                        i2 = uiConfig.LJI;
                    }
                    int i4 = uiConfig.LJI;
                    targetRect.set(i2, i4, i4, i4);
                }
            }
        };
        this.LIZJ = "post";
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        this.LIZLLL = calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j);
        this.LJ = calendar2.get(2);
    }
}
