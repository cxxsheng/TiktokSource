package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16UD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16UD {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final DitoPage LIZLLL;
    public final IPoiLynxKitDelegate LJ;
    public final View LJFF;
    public final LynxView LJI;
    public final Map<String, Object> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16UD)) {
            return false;
        }
        C16UD c16ud = (C16UD) obj;
        return Intrinsics.areEqual(this.LIZ, c16ud.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16ud.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16ud.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16ud.LIZLLL) && Intrinsics.areEqual(this.LJ, c16ud.LJ) && Intrinsics.areEqual(this.LJFF, c16ud.LJFF) && Intrinsics.areEqual(this.LJI, c16ud.LJI) && Intrinsics.areEqual(this.LJII, c16ud.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        DitoPage ditoPage = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (ditoPage == null ? 0 : ditoPage.hashCode())) * 31;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LJ;
        int iHashCode4 = (iHashCode3 + (iPoiLynxKitDelegate == null ? 0 : iPoiLynxKitDelegate.hashCode())) * 31;
        View view = this.LJFF;
        int iHashCode5 = (iHashCode4 + (view == null ? 0 : view.hashCode())) * 31;
        LynxView lynxView = this.LJI;
        int iHashCode6 = (iHashCode5 + (lynxView == null ? 0 : lynxView.hashCode())) * 31;
        Map<String, Object> map = this.LJII;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsDetailViewWrapper(traceSessionId=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(", pageUrlBundle=");
        sb.append(this.LIZJ);
        sb.append(", ditoData=");
        sb.append(this.LIZLLL);
        sb.append(", lynxDelegate=");
        sb.append(this.LJ);
        sb.append(", rootContainerView=");
        sb.append(this.LJFF);
        sb.append(", lynxView=");
        sb.append(this.LJI);
        sb.append(", passParamMap=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16UD(String str, String str2, String pageUrlBundle, DitoPage ditoPage, IPoiLynxKitDelegate iPoiLynxKitDelegate, View view, LynxView lynxView, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(pageUrlBundle, "pageUrlBundle");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = pageUrlBundle;
        this.LIZLLL = ditoPage;
        this.LJ = iPoiLynxKitDelegate;
        this.LJFF = view;
        this.LJI = lynxView;
        this.LJII = map;
    }
}
