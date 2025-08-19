package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.CheckOrderTriggerOrigin;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.CheckStatus;
import com.bytedance.android.shopping.skubuy.constant.PageStartupStatus;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355260DpZ implements InterfaceC355890Dqa, InterfaceC355460Dpt, InterfaceC355000Dp9, InterfaceC356060Dqr, InterfaceC356410DrQ, InterfaceC355760DqN, InterfaceC355900Dqb, InterfaceC354660Dob {
    public final InterfaceC355890Dqa LIZ;
    public final InterfaceC355460Dpt LIZIZ;
    public final InterfaceC355000Dp9 LIZJ;
    public final InterfaceC356060Dqr LIZLLL;
    public final InterfaceC356410DrQ LJ;
    public final InterfaceC355760DqN LJFF;
    public final InterfaceC355900Dqb LJI;
    public final InterfaceC354660Dob LJII;

    public C355260DpZ() {
        this(0);
    }

    @Override // X.InterfaceC355900Dqb
    public final void LIZ(C356150Dr0 c356150Dr0) {
        this.LJI.LIZ(c356150Dr0);
    }

    @Override // X.InterfaceC355890Dqa
    public final C356730Drw<C354960Dp5> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC355460Dpt
    public final CheckStatus LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC355890Dqa
    public final void LIZLLL(AbstractC356510Dra abstractC356510Dra) {
        this.LIZ.LIZLLL(abstractC356510Dra);
    }

    @Override // X.InterfaceC355900Dqb
    public final AtomicLong LJ() {
        return this.LJI.LJ();
    }

    @Override // X.InterfaceC355460Dpt
    public final void LJFF(boolean z) {
        this.LIZIZ.LJFF(z);
    }

    @Override // X.InterfaceC355460Dpt
    public final C356730Drw<AbstractC354730Doi> LJI() {
        return this.LIZIZ.LJI();
    }

    @Override // X.InterfaceC355900Dqb
    public final C355940Dqf LJII() {
        return this.LJI.LJII();
    }

    @Override // X.InterfaceC355760DqN
    public final Map<String, C354870Dow> LJIIIIZZ() {
        return this.LJFF.LJIIIIZZ();
    }

    @Override // X.InterfaceC355760DqN
    public final void LJIIIZ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJFF.LJIIIZ(map);
    }

    @Override // X.InterfaceC355900Dqb
    public final C356150Dr0 LJIIJ() {
        return this.LJI.LJIIJ();
    }

    @Override // X.InterfaceC355460Dpt
    public final Map<String, Object> LJIIJJI() {
        return this.LIZIZ.LJIIJJI();
    }

    @Override // X.InterfaceC355890Dqa
    public final C356730Drw<C354970Dp6> LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // X.InterfaceC355000Dp9
    public final PageStartupStatus LJIILIIL() {
        return this.LIZJ.LJIILIIL();
    }

    @Override // X.InterfaceC355000Dp9
    public final void LJIILJJIL(PageStartupStatus pageStartupStatus) {
        Intrinsics.checkNotNullParameter(pageStartupStatus, "<set-?>");
        this.LIZJ.LJIILJJIL(pageStartupStatus);
    }

    @Override // X.InterfaceC355460Dpt
    public final void LJIILL(Map<String, ? extends Object> map) {
        this.LIZIZ.LJIILL(map);
    }

    @Override // X.InterfaceC355760DqN
    public final void LJIILLIIL(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LJFF.LJIILLIIL(map);
    }

    @Override // X.InterfaceC355460Dpt
    public final void LJIIZILJ(boolean z) {
        this.LIZIZ.LJIIZILJ(z);
    }

    @Override // X.InterfaceC356410DrQ
    public final void LJIJ(String str) {
        this.LJ.LJIJ(str);
    }

    @Override // X.InterfaceC355460Dpt
    public final C356730Drw<C356040Dqp<CheckOrderTriggerOrigin>> LJIJI() {
        return this.LIZIZ.LJIJI();
    }

    @Override // X.InterfaceC355460Dpt
    public final boolean LJIJJ() {
        return this.LIZIZ.LJIJJ();
    }

    @Override // X.InterfaceC355460Dpt
    public final boolean LJIJJLI() {
        return this.LIZIZ.LJIJJLI();
    }

    @Override // X.InterfaceC355000Dp9
    public final long LJIL() {
        return this.LIZJ.LJIL();
    }

    @Override // X.InterfaceC355460Dpt
    public final void LJJ(CheckStatus checkStatus) {
        Intrinsics.checkNotNullParameter(checkStatus, "<set-?>");
        this.LIZIZ.LJJ(checkStatus);
    }

    @Override // X.InterfaceC355460Dpt
    public final C355440Dpr LJJI() {
        return this.LIZIZ.LJJI();
    }

    @Override // X.InterfaceC356410DrQ
    public final String LJJIFFI() {
        return this.LJ.LJJIFFI();
    }

    @Override // X.InterfaceC355460Dpt
    public final void LJJII(C355440Dpr c355440Dpr) {
        this.LIZIZ.LJJII(c355440Dpr);
    }

    @Override // X.InterfaceC355900Dqb
    public final void LJJIII(C355940Dqf c355940Dqf) {
        this.LJI.LJJIII(c355940Dqf);
    }

    public final Object[] LJJIIJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C355260DpZ) {
            return CheckNpe.checkEqual(((C355260DpZ) obj).LJJIIJ(), LJJIIJ());
        }
        return false;
    }

    @Override // X.InterfaceC355000Dp9
    public final String getCloseMethod() {
        return this.LIZJ.getCloseMethod();
    }

    @Override // X.InterfaceC356060Dqr
    public final Map<String, RecyclerView> getPopup() {
        return this.LIZLLL.getPopup();
    }

    public final int hashCode() {
        return Objects.hash(LJJIIJ());
    }

    @Override // X.InterfaceC355000Dp9
    public final void setCloseMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ.setCloseMethod(str);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SkuBuyState:%s,%s,%s,%s,%s,%s,%s,%s", LJJIIJ());
    }

    public C355260DpZ(int i) {
        final int i2 = 0;
        InterfaceC355890Dqa interfaceC355890Dqa = new InterfaceC355890Dqa(i2) { // from class: X.0DqH
            public final C356730Drw<C354970Dp6> LIZ;
            public final C356730Drw<C354960Dp5> LIZIZ;

            @Override // X.InterfaceC355890Dqa
            public final void LIZLLL(AbstractC356510Dra abstractC356510Dra) {
            }

            @Override // X.InterfaceC355890Dqa
            public final C356730Drw<C354960Dp5> LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC355890Dqa
            public final C356730Drw<C354970Dp6> LJIIL() {
                return this.LIZ;
            }

            {
                C356730Drw<C354970Dp6> c356730Drw = new C356730Drw<>(new C354970Dp6(false, false, false, false, 15));
                C356730Drw<C354960Dp5> c356730Drw2 = new C356730Drw<>(new C354960Dp5(NitaOptAB.OPEN_ALL));
                this.LIZ = c356730Drw;
                this.LIZIZ = c356730Drw2;
            }
        };
        InterfaceC355460Dpt interfaceC355460Dpt = new InterfaceC355460Dpt() { // from class: X.0Dpv
            public C355440Dpr LIZ;
            public Map<String, ? extends Object> LIZJ;
            public boolean LIZLLL;
            public CheckStatus LIZIZ = CheckStatus.INIT;
            public final C356730Drw<C356040Dqp<CheckOrderTriggerOrigin>> LJ = new C356730Drw<>(new C356040Dqp(null));
            public boolean LJFF = true;
            public final C356730Drw<AbstractC354730Doi> LJI = new C356730Drw<>(new AbstractC354730Doi() { // from class: X.0Dor
            });

            @Override // X.InterfaceC355460Dpt
            public final CheckStatus LIZJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC355460Dpt
            public final C356730Drw<AbstractC354730Doi> LJI() {
                return this.LJI;
            }

            @Override // X.InterfaceC355460Dpt
            public final Map<String, Object> LJIIJJI() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC355460Dpt
            public final C356730Drw<C356040Dqp<CheckOrderTriggerOrigin>> LJIJI() {
                return this.LJ;
            }

            @Override // X.InterfaceC355460Dpt
            public final boolean LJIJJ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC355460Dpt
            public final boolean LJIJJLI() {
                return this.LJFF;
            }

            @Override // X.InterfaceC355460Dpt
            public final C355440Dpr LJJI() {
                return this.LIZ;
            }

            @Override // X.InterfaceC355460Dpt
            public final void LJFF(boolean z) {
                this.LJFF = z;
            }

            @Override // X.InterfaceC355460Dpt
            public final void LJIILL(Map<String, ? extends Object> map) {
                this.LIZJ = map;
            }

            @Override // X.InterfaceC355460Dpt
            public final void LJIIZILJ(boolean z) {
                this.LIZLLL = z;
            }

            @Override // X.InterfaceC355460Dpt
            public final void LJJII(C355440Dpr c355440Dpr) {
                this.LIZ = c355440Dpr;
            }

            @Override // X.InterfaceC355460Dpt
            public final void LJJ(CheckStatus checkStatus) {
                Intrinsics.checkNotNullParameter(checkStatus, "<set-?>");
                this.LIZIZ = checkStatus;
            }
        };
        InterfaceC355000Dp9 interfaceC355000Dp9 = new InterfaceC355000Dp9() { // from class: X.0DpA
            public final long LIZ;
            public PageStartupStatus LIZIZ;
            public String LIZJ;

            @Override // X.InterfaceC355000Dp9
            public final PageStartupStatus LJIILIIL() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC355000Dp9
            public final long LJIL() {
                return this.LIZ;
            }

            @Override // X.InterfaceC355000Dp9
            public final String getCloseMethod() {
                return this.LIZJ;
            }

            {
                long jCurrentTimeMillis = System.currentTimeMillis();
                PageStartupStatus pageStartupStatus = PageStartupStatus.LOADING;
                Intrinsics.checkNotNullParameter(pageStartupStatus, "pageStartupStatus");
                this.LIZ = jCurrentTimeMillis;
                this.LIZIZ = pageStartupStatus;
                this.LIZJ = "others";
            }

            @Override // X.InterfaceC355000Dp9
            public final void LJIILJJIL(PageStartupStatus pageStartupStatus) {
                Intrinsics.checkNotNullParameter(pageStartupStatus, "<set-?>");
                this.LIZIZ = pageStartupStatus;
            }

            @Override // X.InterfaceC355000Dp9
            public final void setCloseMethod(String str) {
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                this.LIZJ = str;
            }
        };
        InterfaceC356060Dqr interfaceC356060Dqr = new InterfaceC356060Dqr(i2) { // from class: X.0Dqg
            public final Map<String, RecyclerView> LIZ = new LinkedHashMap();

            @Override // X.InterfaceC356060Dqr
            public final Map<String, RecyclerView> getPopup() {
                return this.LIZ;
            }
        };
        InterfaceC356410DrQ interfaceC356410DrQ = new InterfaceC356410DrQ() { // from class: X.0DrV
            public String LIZ = null;

            @Override // X.InterfaceC356410DrQ
            public final String LJJIFFI() {
                return this.LIZ;
            }

            @Override // X.InterfaceC356410DrQ
            public final void LJIJ(String str) {
                this.LIZ = str;
            }
        };
        InterfaceC355760DqN interfaceC355760DqN = new InterfaceC355760DqN(i2) { // from class: X.0DqL
            public final Map<String, C354870Dow> LIZ;
            public Map<String, ? extends Object> LIZIZ;
            public Map<String, ? extends Object> LIZJ;

            @Override // X.InterfaceC355760DqN
            public final Map<String, C354870Dow> LJIIIIZZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC355760DqN
            public final void LJIIIZ(Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(map, "<set-?>");
                this.LIZJ = map;
            }

            @Override // X.InterfaceC355760DqN
            public final void LJIILLIIL(Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(map, "<set-?>");
                this.LIZIZ = map;
            }

            {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                this.LIZ = linkedHashMap;
                this.LIZIZ = linkedHashMap2;
                this.LIZJ = linkedHashMap3;
            }
        };
        InterfaceC355900Dqb interfaceC355900Dqb = new InterfaceC355900Dqb() { // from class: X.0Dqt
            public final AtomicLong LIZ = new AtomicLong(0);
            public C356150Dr0 LIZIZ = null;
            public C355940Dqf LIZJ = null;

            @Override // X.InterfaceC355900Dqb
            public final AtomicLong LJ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC355900Dqb
            public final C355940Dqf LJII() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC355900Dqb
            public final C356150Dr0 LJIIJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC355900Dqb
            public final void LIZ(C356150Dr0 c356150Dr0) {
                this.LIZIZ = c356150Dr0;
            }

            @Override // X.InterfaceC355900Dqb
            public final void LJJIII(C355940Dqf c355940Dqf) {
                this.LIZJ = c355940Dqf;
            }
        };
        InterfaceC354660Dob interfaceC354660Dob = new InterfaceC354660Dob(i2) { // from class: X.0Daq
            {
                new C345970Daa<K, V>() { // from class: X.0Dap
                };
            }
        };
        this.LIZ = interfaceC355890Dqa;
        this.LIZIZ = interfaceC355460Dpt;
        this.LIZJ = interfaceC355000Dp9;
        this.LIZLLL = interfaceC356060Dqr;
        this.LJ = interfaceC356410DrQ;
        this.LJFF = interfaceC355760DqN;
        this.LJI = interfaceC355900Dqb;
        this.LJII = interfaceC354660Dob;
    }
}
