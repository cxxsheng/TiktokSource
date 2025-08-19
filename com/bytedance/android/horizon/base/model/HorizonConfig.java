package com.bytedance.android.horizon.base.model;

import X.AbstractC1664000tIJ;
import X.C1660600tCp;
import X.C1660610tCq;
import X.C1664010tIK;
import X.C2286851EWi;
import X.InterfaceC1661310tDy;
import X.InterfaceC1661340tE1;
import X.InterfaceC1664060tIP;
import android.view.ViewGroup;
import com.bytedance.android.horizon.adapter.HorizonProviderConfig;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class HorizonConfig {
    public boolean LIZ;
    public final boolean LIZIZ;
    public Integer LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final boolean LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public HorizonScaleType LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public long LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public Function2<? super ViewGroup, ? super HorizonParams, ? extends InterfaceC1661340tE1> LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public long LJJIIZI;
    public final HorizonProviderConfig LJJIJ;
    public C1664010tIK LJJIJIIJI;
    public Function2<? super HorizonParams, ? super List<? extends InterfaceC1664060tIP>, ? extends AbstractC1664000tIJ> LJJIJIIJIL;
    public Function1<? super HorizonParams, ? extends InterfaceC1661310tDy> LJJIJIL;
    public final C1660610tCq LJJIJL;
    public final C2286851EWi LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJIZ;

    public HorizonConfig() {
        new LinkedHashMap();
        this.LIZIZ = true;
        this.LIZLLL = true;
        this.LJ = true;
        this.LJFF = true;
        this.LJI = true;
        this.LJII = true;
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
        this.LJIIJ = true;
        this.LJIIJJI = 300L;
        this.LJIIL = 1800L;
        this.LJIILIIL = 700L;
        this.LJIILJJIL = HorizonScaleType.AUTO_MODE;
        this.LJIJ = 300L;
        this.LJIJJ = true;
        this.LJIL = -1;
        this.LJJIIZI = -1L;
        this.LJJIJ = new HorizonProviderConfig();
        this.LJJIJIL = AFLambdaS391S0000000_33.get$arr$(16);
        this.LJJIJL = new C1660610tCq();
        this.LJJIJLIJ = new C2286851EWi();
    }

    public final void LIZ(Function1<? super C1660610tCq, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.invoke(this.LJJIJL);
    }

    public final void configProvider(Function1<? super HorizonProviderConfig, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.invoke(this.LJJIJ);
        this.LJJIJ.LIZIZ();
    }

    public final void LIZJ(Function1 builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1660600tCp c1660600tCp = new C1660600tCp();
        builder.invoke(c1660600tCp);
        this.LJJIFFI = new ALambdaS970S0100000_33(c1660600tCp, 0);
    }

    public final void LIZIZ(Function1<? super C1664010tIK, Unit> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LJJIJIIJI == null) {
            this.LJJIJIIJI = new C1664010tIK();
        }
        C1664010tIK c1664010tIK = this.LJJIJIIJI;
        if (c1664010tIK != null) {
            config.invoke(c1664010tIK);
        }
        if (this.LJJIJIIJIL == null) {
            this.LJJIJIIJIL = AFLambdaS446S0000000_33.get$arr$(8);
        }
    }
}
