package X;

import android.webkit.WebView;
import com.bytedance.webx.seclink.base.ISecLinkStrategy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0peH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523860peH extends AbstractC1522570pcC<WebView> {
    public Pair<C1523870peI, ? extends C1524030peY<?>> LJI;
    public C1523870peI LJII;
    public C1523870peI LJIIIIZZ;
    public String LJIIIZ;
    public Pair<? extends ISecLinkStrategy, String> LJIIJ;
    public final C1522380pbt LJIIJJI = new C1522380pbt();
    public volatile boolean LJIIL;

    @Override // X.AbstractC1524090pee
    public final Object LJ(String key) {
        C1523870peI c1523870peI;
        C1523870peI c1523870peI2;
        C1523870peI c1523870peI3;
        Intrinsics.checkNotNullParameter(key, "key");
        int iHashCode = key.hashCode();
        if (iHashCode != -1575617922) {
            if (iHashCode != -1520009307) {
                if (iHashCode == -479038430 && key.equals("entry_url") && (c1523870peI3 = this.LJIIIIZZ) != null) {
                    return c1523870peI3.LIZIZ();
                }
                return null;
            }
            if (key.equals("entry_url_host") && (c1523870peI2 = this.LJIIIIZZ) != null) {
                return c1523870peI2.LJ;
            }
            return null;
        }
        if (key.equals("entry_url_is_inner") && (c1523870peI = this.LJIIIIZZ) != null) {
            return Boolean.valueOf(Intrinsics.areEqual(c1523870peI.LJIIIIZZ(), "white_inner"));
        }
        return null;
    }

    public final void LJIIJ(C1523870peI urlParams, C1524030peY<?> c1524030peY) {
        Intrinsics.checkNotNullParameter(urlParams, "urlParams");
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = urlParams;
            urlParams.LJIIIZ = true;
        }
        if (urlParams.LJII) {
            if (c1524030peY == null) {
                this.LJII = urlParams;
            } else {
                this.LJI = new Pair<>(urlParams, c1524030peY);
            }
        }
    }
}
