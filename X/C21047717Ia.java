package X;

import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.17Ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21047717Ia implements InterfaceC21054417Kp, C17KY {
    public final InterfaceC903340ZPd LIZ;
    public final C17L1 LIZIZ;
    public C17JS LIZJ;

    @Override // X.InterfaceC21054417Kp
    public final C672110QHu LIZIZ(InterfaceC21050617Jd windowFrame) {
        Integer numValueOf;
        Double dValueOf;
        Intrinsics.checkNotNullParameter(windowFrame, "windowFrame");
        C17JS c17js = this.LIZJ;
        if (c17js == null) {
            return null;
        }
        windowFrame.isPortrait();
        windowFrame.LJIILL();
        Integer numLIZ = C21049117Io.LIZ(c17js.LIZJ, c17js.LIZIZ, windowFrame.LJIIIZ());
        if (numLIZ != null) {
            int iIntValue = numLIZ.intValue();
            windowFrame.isPortrait();
            windowFrame.LJIILL();
            int i = c17js.LIZJ;
            int i2 = c17js.LIZIZ;
            List<MediaMultiAnchorWindowV2> windows = windowFrame.LJIIIZ();
            Intrinsics.checkNotNullParameter(windows, "windows");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = windows.iterator();
            while (it.hasNext()) {
                SeiRegion mSeiRegion = ((InterfaceC21052517Jw) it.next()).getMSeiRegion();
                if (mSeiRegion != null && mSeiRegion.getWidth() != 0.0d && mSeiRegion.getHeight() != 0.0d && (dValueOf = Double.valueOf(mSeiRegion.getY() + mSeiRegion.getHeight())) != null) {
                    arrayList.add(dValueOf);
                }
            }
            Double d = (Double) CollectionsKt___CollectionsKt.lastOrNull(CollectionsKt___CollectionsKt.sorted(arrayList));
            if (d != null && (numValueOf = Integer.valueOf((int) ((d.doubleValue() * i2) + i))) != null) {
                int iIntValue2 = numValueOf.intValue();
                C672110QHu c672110QHu = new C672110QHu();
                c672110QHu.LJII = windowFrame.LJIILIIL();
                c672110QHu.LJ = 1;
                c672110QHu.LJI = iIntValue;
                c672110QHu.LJFF = iIntValue2;
                return c672110QHu;
            }
        }
        return null;
    }

    public C21047717Ia(DataCenter dataCenter, InterfaceC903340ZPd transfer) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        this.LIZ = transfer;
        this.LIZIZ = new C17L1(this);
    }

    @Override // X.C17KY
    public final void LIZLLL(InterfaceC21050617Jd windowFrame, C17JP layoutData) {
        Integer num;
        Integer num2;
        Intrinsics.checkNotNullParameter(windowFrame, "windowFrame");
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        C1355220lGH c1355220lGHLJII = windowFrame.LJII();
        Integer num3 = null;
        if (c1355220lGHLJII != null) {
            num = c1355220lGHLJII.LIZJ;
            num2 = c1355220lGHLJII.LIZLLL;
            num3 = c1355220lGHLJII.LJ;
        } else {
            num = null;
            num2 = null;
        }
        windowFrame.LJIILLIIL(layoutData, num, num2, num3);
    }

    @Override // X.InterfaceC21054417Kp
    public final void LIZJ(InterfaceC21050617Jd windowFrame, String sei) throws JSONException {
        C17JO c17jo;
        Intrinsics.checkNotNullParameter(windowFrame, "windowFrame");
        Intrinsics.checkNotNullParameter(sei, "sei");
        JSONArray jSONArrayLIZIZ = C0ZPR.LIZIZ(sei);
        if (jSONArrayLIZIZ != null && jSONArrayLIZIZ.length() >= 2) {
            C17D8 c17d8LIZ = this.LIZ.LIZ(new C0ZPT(C1621630sBy.LJJI(), C1621630sBy.LJIL(), sei, new C0ZPX(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJ().LIZ(windowFrame.isPortrait(), windowFrame.LJIILL(), true), C1621630sBy.LJJII()), new C0ZPU(new C0ZPV(0))));
            if (c17d8LIZ == null) {
                return;
            }
            int i = c17d8LIZ.LIZ;
            int i2 = c17d8LIZ.LIZIZ;
            C902410ZLo c902410ZLoLIZ = C0ZPR.LIZ(sei);
            JSONArray jSONArrayLIZIZ2 = C0ZPR.LIZIZ(sei);
            if (jSONArrayLIZIZ2 != null) {
                if (c902410ZLoLIZ == null) {
                    double dLJFF = C0ZPR.LJFF(jSONArrayLIZIZ2);
                    double dLIZJ = C0ZPR.LIZJ(jSONArrayLIZIZ2);
                    if (dLJFF > 0.0d && dLIZJ > 0.0d) {
                        int i3 = (int) (i / dLJFF);
                        int i4 = (int) (i2 / dLIZJ);
                        double dLJFF2 = C0ZPR.LJFF(jSONArrayLIZIZ2);
                        double dLIZJ2 = C0ZPR.LIZJ(jSONArrayLIZIZ2);
                        if (dLJFF2 > 0.0d && dLIZJ2 > 0.0d) {
                            double d = i3;
                            double d2 = i4;
                            c17jo = new C17JO(i3, i4, (int) (C0ZPR.LIZLLL(jSONArrayLIZIZ2) * d), (int) (C0ZPR.LJ(jSONArrayLIZIZ2) * d2), (int) (d * dLJFF2), (int) (d2 * dLIZJ2));
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    double dLJFF3 = C0ZPR.LJFF(jSONArrayLIZIZ2);
                    double dLIZJ3 = C0ZPR.LIZJ(jSONArrayLIZIZ2);
                    if (dLJFF3 > 0.0d && dLIZJ3 > 0.0d) {
                        int i5 = (int) (((i / dLJFF3) * c902410ZLoLIZ.LJ) / c902410ZLoLIZ.LIZJ);
                        int i6 = (int) (((i2 / dLIZJ3) * c902410ZLoLIZ.LJFF) / c902410ZLoLIZ.LIZLLL);
                        double dLJFF4 = C0ZPR.LJFF(jSONArrayLIZIZ2);
                        double dLIZJ4 = C0ZPR.LIZJ(jSONArrayLIZIZ2);
                        if (dLJFF4 > 0.0d && dLIZJ4 > 0.0d) {
                            float f = i5;
                            float f2 = c902410ZLoLIZ.LJ;
                            int i7 = (int) ((c902410ZLoLIZ.LIZJ * f) / f2);
                            float f3 = i6;
                            float f4 = c902410ZLoLIZ.LJFF;
                            int i8 = (int) ((c902410ZLoLIZ.LIZLLL * f3) / f4);
                            int i9 = (int) ((f3 * c902410ZLoLIZ.LIZIZ) / f4);
                            double d3 = i7;
                            double d4 = i8;
                            c17jo = new C17JO(i5, i6, (int) (((int) ((f * c902410ZLoLIZ.LIZ) / f2)) + (C0ZPR.LIZLLL(jSONArrayLIZIZ2) * d3)), (int) (i9 + (C0ZPR.LJ(jSONArrayLIZIZ2) * d4)), (int) (d3 * dLJFF4), (int) (d4 * dLIZJ4));
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                C17JS c17js = new C17JS(c17jo.LIZ, c17jo.LIZIZ, c17d8LIZ.LIZJ - c17jo.LIZLLL, c17d8LIZ.LIZLLL - c17jo.LIZJ);
                C902410ZLo c902410ZLoLIZ2 = C0ZPR.LIZ(sei);
                if (c902410ZLoLIZ2 != null) {
                    float f5 = c17js.LIZ;
                    float f6 = c902410ZLoLIZ2.LJ;
                    float f7 = c17js.LIZIZ;
                    float f8 = c902410ZLoLIZ2.LJFF;
                    c17js = new C17JS((int) ((c902410ZLoLIZ2.LIZJ * f5) / f6), (int) ((c902410ZLoLIZ2.LIZLLL * f7) / f8), ((int) ((f7 * c902410ZLoLIZ2.LIZIZ) / f8)) + c17js.LIZJ, ((int) ((f5 * c902410ZLoLIZ2.LIZ) / f6)) + c17js.LIZLLL);
                }
                C17L1 c17l1 = this.LIZIZ;
                C17JL c17jl = new C17JL(windowFrame, c17js.LIZJ, (C1621630sBy.LJJI() - c17js.LIZ) / 2, c17js.LIZ, c17js.LIZIZ);
                c17l1.getClass();
                C1355220lGH c1355220lGHLJII = c17jl.LIZ.LJII();
                if (c1355220lGHLJII != null) {
                    c17jl.LIZ.isPortrait();
                    c17jl.LIZ.LJIILL();
                    int i10 = c17jl.LIZIZ;
                    int i11 = c17jl.LJ;
                    InterfaceC21050617Jd windowFrame2 = c17jl.LIZ;
                    Intrinsics.checkNotNullParameter(windowFrame2, "windowFrame");
                    Integer numLIZ = C21049117Io.LIZ(i10, i11, windowFrame2.LJIIIZ());
                    if (numLIZ != null) {
                        int iIntValue = numLIZ.intValue();
                        if (c1355220lGHLJII.LIZ) {
                            c17l1.LIZ.LIZLLL(c17jl.LIZ, new C17JP(-2, -2, iIntValue + c1355220lGHLJII.LIZIZ, 0, 1));
                        } else {
                            c17l1.LIZ.LIZLLL(c17jl.LIZ, new C17JP(-2, -2, iIntValue, 0, 1));
                        }
                    }
                }
                InterfaceC21050617Jd windowFrame3 = c17jl.LIZ;
                Intrinsics.checkNotNullParameter(windowFrame3, "windowFrame");
                for (InterfaceC21052517Jw interfaceC21052517Jw : windowFrame3.LJIIIZ()) {
                    SeiRegion mSeiRegion = interfaceC21052517Jw.getMSeiRegion();
                    if (mSeiRegion != null) {
                        c17l1.LIZ.LIZ(c17jl.LIZ, interfaceC21052517Jw, new C17JP((int) (c17jl.LIZLLL * mSeiRegion.getWidth()), (int) (c17jl.LJ * mSeiRegion.getHeight()), (int) ((c17jl.LJ * mSeiRegion.getY()) + c17jl.LIZIZ), (int) ((c17jl.LIZLLL * mSeiRegion.getX()) + c17jl.LIZJ), 51));
                    }
                }
                this.LIZJ = c17js;
            }
        }
    }

    @Override // X.C17KY
    public final void LIZ(InterfaceC21050617Jd windowFrame, InterfaceC21052517Jw window, C17JP layoutData) {
        Intrinsics.checkNotNullParameter(windowFrame, "windowFrame");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        C21049117Io.LIZIZ(window.getView(), layoutData);
        Integer mPosition = window.getMPosition();
        if (mPosition != null) {
            window.onLayoutEvent(windowFrame.isPortrait(), mPosition.intValue(), windowFrame.LJIILIIL());
        }
    }
}
