package X;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.163a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207539163a implements InterfaceC207541163c {
    public final BaseDitoView<?> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;

    @Override // X.InterfaceC207541163c
    public final InterfaceC1915360zpj LIZ() {
        return new InterfaceC1915360zpj() { // from class: X.163b
            @Override // X.InterfaceC1915360zpj
            public final Map<String, Object> getGlobalProps() {
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1915360zpj
            public final Map<String, Object> LIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nav_bar_change_icon_threshold", Integer.valueOf(UIUtils.px2dip(this.LIZ.LIZ.getContext(), this.LIZ.LJFF))));
            }
        };
    }

    public C207539163a(PoiQuickPageNavigationBar ditoView) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.LIZ = ditoView;
    }

    @Override // X.InterfaceC207541163c
    public final void LIZJ(BaseDitoModel<?> baseDitoModel) {
        PoiQuickPageNavigationBar poiQuickPageNavigationBar;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar2;
        if (C1918340zuX.LJFF == 0) {
            C1918340zuX.LJI();
        }
        int i = -C1918340zuX.LJFF;
        this.LIZIZ = i;
        this.LIZJ = -i;
        int iLJ = C1918340zuX.LJ(this.LIZ.getContext());
        this.LIZLLL = iLJ;
        this.LJ = iLJ;
        int i2 = iLJ / 2;
        this.LJFF = i2;
        this.LJI = i2;
        BaseDitoView<?> baseDitoView = this.LIZ;
        if ((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView) != null) {
            poiQuickPageNavigationBar2.LJJJLZIJ();
        }
        BaseDitoView<?> baseDitoView2 = this.LIZ;
        if ((baseDitoView2 instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) baseDitoView2) != null) {
            poiQuickPageNavigationBar.setHeaderIconColor(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    @Override // X.InterfaceC207541163c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C1909810zgm r7) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207539163a.LIZIZ(X.0zgm):void");
    }
}
