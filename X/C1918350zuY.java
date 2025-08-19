package X;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0zuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918350zuY implements InterfaceC1918360zuZ {
    public final BaseDitoView<?> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;

    @Override // X.InterfaceC1918360zuZ
    public final InterfaceC1915310zpe LIZ() {
        return new InterfaceC1915310zpe() { // from class: X.0zrd
            @Override // X.InterfaceC1915310zpe
            public final Map<String, Object> LIZ() {
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nav_bar_change_icon_threshold", Integer.valueOf(UIUtils.px2dip(this.LIZ.LIZ.getContext(), this.LIZ.LJFF))));
            }

            @Override // X.InterfaceC1915310zpe
            public final Map<String, Object> getGlobalProps() {
                int i = C1918330zuW.LIZJ;
                if (i > 0) {
                    int iLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(i));
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("contentWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("cubeScreenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((iLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100))));
                }
                return MapsKt__MapsKt.emptyMap();
            }
        };
    }

    public C1918350zuY(PoiQuickPageNavigationBar ditoView) {
        Intrinsics.checkNotNullParameter(ditoView, "ditoView");
        this.LIZ = ditoView;
    }

    @Override // X.InterfaceC1918360zuZ
    public final void LIZIZ(BaseDitoModel<?> baseDitoModel) {
        PoiQuickPageNavigationBar poiQuickPageNavigationBar;
        PoiQuickPageNavigationBar poiQuickPageNavigationBar2;
        if (C1918330zuW.LJI == 0) {
            C1918330zuW.LJIIIIZZ();
        }
        int i = -C1918330zuW.LJI;
        this.LIZIZ = i;
        this.LIZJ = -i;
        int iLJFF = C1918330zuW.LJFF(this.LIZ.getContext());
        this.LIZLLL = iLJFF;
        this.LJ = iLJFF;
        int i2 = iLJFF / 2;
        this.LJFF = i2;
        this.LJI = i2;
        BaseDitoView<?> baseDitoView = this.LIZ;
        if ((baseDitoView instanceof PoiQuickPageNavigationBar) && (poiQuickPageNavigationBar2 = (PoiQuickPageNavigationBar) baseDitoView) != null) {
            poiQuickPageNavigationBar2.LJJJJL();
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
    @Override // X.InterfaceC1918360zuZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1907990zdq r7) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1918350zuY.LIZJ(X.0zdq):void");
    }
}
