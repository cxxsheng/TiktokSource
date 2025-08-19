package X;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.LayoutManagerHelper;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896420YzN extends C900730ZFc implements InterfaceC896430YzO {
    public final Function1<Integer, C896400YzL> LIZIZ;
    public boolean LIZJ;

    @Override // X.C900730ZFc, X.InterfaceC898430Z6g
    public final void LIZ(Map<String, String> map) {
    }

    public C896420YzN(Function1 getGridConfigByWidth) {
        Intrinsics.checkNotNullParameter(getGridConfigByWidth, "getGridConfigByWidth");
        this.LIZIZ = getGridConfigByWidth;
        this.LIZJ = true;
    }

    @Override // X.InterfaceC896430YzO
    public final void LIZIZ(CachalotLayoutManager layoutManager, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (i2 == i) {
            return;
        }
        clear(layoutManager);
        C896400YzL c896400YzLInvoke = this.LIZIZ.invoke(Integer.valueOf(i));
        if (c896400YzLInvoke == null) {
            return;
        }
        setLane(c896400YzLInvoke.LIZ);
        setGap(c896400YzLInvoke.LIZIZ);
        C896410YzM c896410YzM = c896400YzLInvoke.LIZJ;
        setPadding(c896410YzM.LIZ, c896410YzM.LIZIZ, c896410YzM.LIZJ, c896410YzM.LIZLLL);
    }

    @Override // com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper, com.alibaba.android.vlayout.layout.BaseLayoutHelper, com.alibaba.android.vlayout.LayoutHelper
    public final void beforeLayout(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutManagerHelper layoutManagerHelper) {
        if (this.LIZJ) {
            if (layoutManagerHelper != null) {
                int contentWidth = layoutManagerHelper.getContentWidth();
                clear(layoutManagerHelper);
                C896400YzL c896400YzLInvoke = this.LIZIZ.invoke(Integer.valueOf(contentWidth));
                if (c896400YzLInvoke != null) {
                    setLane(c896400YzLInvoke.LIZ);
                    setGap(c896400YzLInvoke.LIZIZ);
                    C896410YzM c896410YzM = c896400YzLInvoke.LIZJ;
                    setPadding(c896410YzM.LIZ, c896410YzM.LIZIZ, c896410YzM.LIZJ, c896410YzM.LIZLLL);
                }
            }
            this.LIZJ = false;
        }
        super.beforeLayout(recycler, state, layoutManagerHelper);
    }
}
