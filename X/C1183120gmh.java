package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183120gmh implements InterfaceC1181780gkX {
    public final SearchResultParam LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public NetworkUtils.NetworkType LJIILLIIL;
    public ConnectionQuality LJIIZILJ;
    public int LJIJ;
    public String LJIJI;
    public final Map<String, Object> LJIJJ;

    @Override // X.InterfaceC1181780gkX
    public final /* bridge */ /* synthetic */ InterfaceC1181780gkX LIZJ() {
        LJI();
        return this;
    }

    @Override // X.InterfaceC1181780gkX
    public final /* bridge */ /* synthetic */ InterfaceC1181780gkX LIZ() {
        LJFF(2);
        return this;
    }

    public final InterfaceC1181780gkX LJII() {
        if (!Intrinsics.areEqual(this, C1183140gmj.LIZ)) {
            this.LIZJ = System.currentTimeMillis();
        }
        return this;
    }

    public final void LJ() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C1183140gmj.LIZ)) {
            return;
        }
        if (this.LJ != 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LJ);
        } else {
            iCurrentTimeMillis = 0;
        }
        this.LJIIIIZZ = iCurrentTimeMillis;
    }

    public final void LJI() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C1183140gmj.LIZ)) {
            return;
        }
        if (this.LIZJ != 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LIZJ);
        } else {
            iCurrentTimeMillis = 0;
        }
        this.LJI = iCurrentTimeMillis;
        this.LIZJ = 0L;
    }

    public final void LJIIIIZZ() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C1183140gmj.LIZ)) {
            return;
        }
        if (this.LIZLLL != 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LIZLLL);
        } else {
            iCurrentTimeMillis = 0;
        }
        this.LJII = iCurrentTimeMillis;
        this.LIZLLL = 0L;
    }

    public final void LIZLLL() {
        final C1183120gmh c1183120gmhLIZ;
        if (Intrinsics.areEqual(this, C1183140gmj.LIZ)) {
            return;
        }
        C1183110gmg c1183110gmg = C1183110gmg.LIZ;
        final SearchResultParam searchResultParam = this.LIZ;
        if (searchResultParam != null && (c1183120gmhLIZ = C1183110gmg.LIZJ.LIZ(searchResultParam)) != null && c1183120gmhLIZ.LIZIZ != 0 && c1183120gmhLIZ.LJIIJJI != -1) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C1183110gmg.LIZJ(c1183120gmhLIZ, searchResultParam);
            } else {
                C1182980gmT.LJFF.post(new Runnable() { // from class: X.0gml
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1183110gmg c1183110gmg2 = C1183110gmg.LIZ;
                        C1183110gmg.LIZJ(this.a, searchResultParam);
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1181780gkX
    public final InterfaceC1181780gkX LIZIZ(int i) {
        if (!Intrinsics.areEqual(this, C1183140gmj.LIZ)) {
            this.LJIIL = i;
        }
        return this;
    }

    public final void LJFF(int i) {
        if (Intrinsics.areEqual(this, C1183140gmj.LIZ)) {
            return;
        }
        this.LJIIJJI = i;
    }

    public C1183120gmh(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        this.LIZ = searchParam;
        this.LJIIJ = "";
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILL = 10;
        this.LJIJ = 999;
        this.LJIJI = "";
        this.LJIJJ = new LinkedHashMap();
    }
}
