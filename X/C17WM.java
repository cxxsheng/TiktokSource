package X;

import android.net.Uri;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.profit.fansclub.FansClubRepository;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17WM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17WM implements C07VH {
    public final InterfaceC1642330sjM a;
    public final FansClubRepository b;
    public final InterfaceC1605870rmY c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri LIZJ() {
        String strLIZLLL;
        C17WX c17wx = (C17WX) C17SV.LIZIZ.getValue(null, C17SV.LIZ[0]);
        String str = "";
        if (this.a.isAnchor()) {
            if (!c17wx.LIZIZ()) {
                return null;
            }
            String strLIZJ = c17wx.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            return LIZIZ(str);
        }
        if (!c17wx.LJ()) {
            return null;
        }
        if (((C17X2) this.b.k.c).LIZJ()) {
            strLIZLLL = c17wx.LIZ();
        } else {
            strLIZLLL = c17wx.LIZLLL();
        }
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        return LIZIZ(str);
    }

    public static Uri LIZIZ(String str) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        String strLIZ = new C1641610siC(uri).LIZ("url");
        if (strLIZ == null || strLIZ.length() == 0) {
            return null;
        }
        return uri;
    }

    public final Uri LIZ(FansClubEntranceParams.Page page) {
        Boolean boolValueOf;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        C1584160rDX value;
        Intrinsics.checkNotNullParameter(page, "page");
        ReadOnlyProperty readOnlyProperty = C17SV.LIZJ;
        KProperty<?>[] kPropertyArr = C17SV.LIZ;
        C17WY c17wy = (C17WY) readOnlyProperty.getValue(null, kPropertyArr[1]);
        C21084217Wb c21084217Wb = (C21084217Wb) C17SV.LIZLLL.getValue(null, kPropertyArr[2]);
        InterfaceC1576830r1i interfaceC1576830r1iLIZIZ = C1635710sYg.LIZ(this.c).LIZIZ();
        if (interfaceC1576830r1iLIZIZ != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLIZIZ.sQ0()) != null && (value = interfaceC1162204ZtSQ0.getValue()) != null) {
            boolValueOf = Boolean.valueOf(value.LJFF);
        } else {
            boolValueOf = null;
        }
        int i = C17WT.LIZ[page.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    return LIZJ();
                }
                String str = "";
                if (this.a.isAnchor()) {
                    String strLIZIZ = c17wy.LIZIZ();
                    if (strLIZIZ != null || (strLIZIZ = c17wy.LIZ()) != null) {
                        str = strLIZIZ;
                    }
                    return LIZIZ(str);
                }
                String strLIZLLL = c17wy.LIZLLL();
                if (strLIZLLL != null || (strLIZLLL = c17wy.LIZJ()) != null) {
                    str = strLIZLLL;
                }
                return LIZIZ(str);
            }
            return LIZJ();
        }
        if (this.a.isAnchor()) {
            return LIZIZ(c21084217Wb.LIZ());
        }
        return LIZIZ(c21084217Wb.LIZIZ());
    }

    public C17WM(InterfaceC1642330sjM roomDataService, FansClubRepository repo, InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = roomDataService;
        this.b = repo;
        this.c = inst;
    }
}
