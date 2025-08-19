package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.search.dynamic.core.DocumentStatusManager;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893390YuU {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function1<DynamicDocument, InterfaceC890160YpH> LIZLLL;
    public final InterfaceC893620Yur LJ;
    public final Set<String> LJFF;
    public final Set<String> LJI;
    public final C893570Yum LJII;
    public final boolean LJIIIIZZ;
    public final Fragment LJIIIZ;
    public final LifecycleOwner LJIIJ;
    public final InterfaceC892650YtI LJIIJJI;
    public final Function1<DynamicDocument, DocumentStatusManager> LJIIL;
    public boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final InterfaceC892010YsG LJIILL;
    public final C319010CVs LJIILLIIL;
    public final boolean LJIIZILJ;
    public final Function1<DynamicDocument, InterfaceC893320YuN> LJIJ;
    public final Integer LJIJI;
    public final String LJIJJ;

    public C893390YuU(String str, String str2, String str3, Function1 supplier, InterfaceC893620Yur dataProvider, Set set, Set set2, C893570Yum c893570Yum, boolean z, Fragment fragment, LifecycleOwner lifecycleOwner, InterfaceC889500YoD interfaceC889500YoD, Function1 function1, boolean z2, C891890Ys4 c891890Ys4, C319010CVs c319010CVs, boolean z3, Integer num, int i) {
        AFLambdaS379S0000000_21 layoutInfoProvider;
        String bid;
        String str4 = str3;
        LifecycleOwner lifecycleOwner2 = lifecycleOwner;
        Fragment fragment2 = fragment;
        boolean z4 = z;
        C893570Yum c893570Yum2 = c893570Yum;
        Set basicAbilityBlackList = set2;
        Set supportAbilityList = set;
        Integer num2 = num;
        C891890Ys4 c891890Ys42 = c891890Ys4;
        C319010CVs c319010CVs2 = c319010CVs;
        boolean z5 = z2;
        AFLambdaS379S0000000_21 statusManager = function1;
        boolean z6 = z3;
        InterfaceC889500YoD interfaceC889500YoD2 = interfaceC889500YoD;
        String str5 = (i & 1) != 0 ? "business" : str;
        String businessName = (i & 2) == 0 ? str2 : "business";
        str4 = (i & 4) != 0 ? null : str4;
        supportAbilityList = (i & 32) != 0 ? new LinkedHashSet() : supportAbilityList;
        basicAbilityBlackList = (i & 64) != 0 ? new LinkedHashSet() : basicAbilityBlackList;
        c893570Yum2 = (i & 128) != 0 ? null : c893570Yum2;
        z4 = (i & 256) != 0 ? true : z4;
        fragment2 = (i & 512) != 0 ? null : fragment2;
        lifecycleOwner2 = (i & 1024) != 0 ? null : lifecycleOwner2;
        interfaceC889500YoD2 = (i & 2048) != 0 ? null : interfaceC889500YoD2;
        statusManager = (i & 4096) != 0 ? AFLambdaS379S0000000_21.get$arr$(100) : statusManager;
        z5 = (i & 16384) != 0 ? false : z5;
        c891890Ys42 = (32768 & i) != 0 ? null : c891890Ys42;
        c319010CVs2 = (65536 & i) != 0 ? null : c319010CVs2;
        z6 = (131072 & i) != 0 ? true : z6;
        if ((262144 & i) != 0) {
            layoutInfoProvider = AFLambdaS379S0000000_21.get$arr$(101);
        } else {
            layoutInfoProvider = null;
        }
        num2 = (524288 & i) != 0 ? null : num2;
        if ((i & 1048576) != 0) {
            bid = "dy_search";
        } else {
            bid = null;
        }
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(supportAbilityList, "supportAbilityList");
        Intrinsics.checkNotNullParameter(basicAbilityBlackList, "basicAbilityBlackList");
        Intrinsics.checkNotNullParameter(statusManager, "statusManager");
        Intrinsics.checkNotNullParameter(layoutInfoProvider, "layoutInfoProvider");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = str5;
        this.LIZIZ = businessName;
        this.LIZJ = str4;
        this.LIZLLL = supplier;
        this.LJ = dataProvider;
        this.LJFF = supportAbilityList;
        this.LJI = basicAbilityBlackList;
        this.LJII = c893570Yum2;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = fragment2;
        this.LJIIJ = lifecycleOwner2;
        this.LJIIJJI = interfaceC889500YoD2;
        this.LJIIL = statusManager;
        this.LJIILIIL = false;
        this.LJIILJJIL = z5;
        this.LJIILL = c891890Ys42;
        this.LJIILLIIL = c319010CVs2;
        this.LJIIZILJ = z6;
        this.LJIJ = layoutInfoProvider;
        this.LJIJI = num2;
        this.LJIJJ = bid;
    }
}
