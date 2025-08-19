package X;

import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182510gli implements InterfaceC1181780gkX {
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
    public int LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public NetworkUtils.NetworkType LJIILJJIL;
    public ConnectionQuality LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public final Map<String, Object> LJIJI;

    @Override // X.InterfaceC1181780gkX
    public final /* bridge */ /* synthetic */ InterfaceC1181780gkX LIZJ() {
        LJ();
        return this;
    }

    @Override // X.InterfaceC1181780gkX
    public final InterfaceC1181780gkX LIZ() {
        if (!Intrinsics.areEqual(this, C1182600glr.LIZ)) {
            this.LJIIL = 2;
        }
        return this;
    }

    public final void LIZLLL() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C1182600glr.LIZ)) {
            return;
        }
        if (this.LJ != 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.LJ);
        } else {
            iCurrentTimeMillis = 0;
        }
        this.LJIIIIZZ = iCurrentTimeMillis;
    }

    public final void LJ() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C1182600glr.LIZ)) {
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

    public final void LJFF() {
        int iCurrentTimeMillis;
        if (Intrinsics.areEqual(this, C1182600glr.LIZ)) {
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

    @Override // X.InterfaceC1181780gkX
    public final InterfaceC1181780gkX LIZIZ(int i) {
        if (!Intrinsics.areEqual(this, C1182600glr.LIZ)) {
            this.LJIILIIL = i;
        }
        return this;
    }

    public C1182510gli(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        this.LIZ = searchParam;
        this.LJIIJ = 10;
        this.LJIIJJI = "";
        this.LJIIL = -1;
        this.LJIILIIL = -1;
        this.LJIILLIIL = "";
        this.LJIIZILJ = -1;
        this.LJIJI = new LinkedHashMap();
    }
}
