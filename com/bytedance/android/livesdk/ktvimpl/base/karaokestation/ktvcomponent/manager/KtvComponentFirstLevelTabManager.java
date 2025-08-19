package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.manager;

import X.C0PV9;
import X.C0PWW;
import X.C1621630sBy;
import X.C268680AYd;
import X.C270760AcZ;
import X.C271010Acy;
import X.C307640Bux;
import X.C650330PWa;
import X.C654810PfY;
import X.C654850Pfc;
import X.C654930Pfk;
import X.C655000Pfr;
import X.C655200PgB;
import X.C668970Q5s;
import X.InterfaceC1162704Zy;
import X.InterfaceC271390Ada;
import X.InterfaceC654820PfZ;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC659110PmU;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.google.android.material.tabs.TabLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS477S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public final class KtvComponentFirstLevelTabManager extends BaseFirstLevelTabManager {
    public static final /* synthetic */ int p = 0;
    public final C654810PfY o;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager
    public final C654810PfY LJIIL() {
        return this.o;
    }

    public final void LJJII() {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        InterfaceC655010Pfs interfaceC655010Pfs = this.f;
        if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataFe1, new ALambdaS899S0100000_15(this, 424));
        }
    }

    public static long LJJIFFI() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Long> mutableLiveData;
        Long value2;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.f) != null && (value2 = mutableLiveData.getValue()) != null) {
            return value2.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager
    public final void LJ() {
        Long l;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        C271010Acy value;
        super.LJ();
        if (!C270760AcZ.LJIIIIZZ()) {
            FirstLevelTab firstLevelTab = FirstLevelTab.OrderedSongTab;
            C0PV9.LIZ.getClass();
            if (C0PV9.LJIIIIZZ()) {
                l = 0L;
            } else {
                InterfaceC655010Pfs interfaceC655010Pfs = this.f;
                if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                    l = value.LIZ;
                } else {
                    l = null;
                }
            }
            LJIJI(firstLevelTab, l);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager
    public final void LJIILLIIL() {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Integer> nextLiveData;
        MutableLiveData<C271010Acy> mutableLiveDataFe12;
        MutableLiveData<C271010Acy> mutableLiveDataFe13;
        MutableLiveData<C271010Acy> mutableLiveDataFe14;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl12;
        C0PWW value2;
        MutableLiveData<Long> mutableLiveData;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl13;
        C0PWW value3;
        NextLiveData<Long> nextLiveData2;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl14;
        C0PWW value4;
        NextLiveData<Long> nextLiveData3;
        super.LJIILLIIL();
        if (C270760AcZ.LJIIIIZZ()) {
            LJJII();
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl14 = c650330PWaLIZ.el1()) != null && (value4 = interfaceC1162704ZyEl14.getValue()) != null && (nextLiveData3 = value4.e) != null) {
                nextLiveData3.observe(this, new AObjectS153S0100000_15(this, 96));
            }
            C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
            if (c650330PWaLIZ2 != null && (interfaceC1162704ZyEl13 = c650330PWaLIZ2.el1()) != null && (value3 = interfaceC1162704ZyEl13.getValue()) != null && (nextLiveData2 = value3.d) != null) {
                nextLiveData2.observe(this, new AObjectS153S0100000_15(this, 97));
            }
            C650330PWa c650330PWaLIZ3 = C268680AYd.LIZ();
            if (c650330PWaLIZ3 != null && (interfaceC1162704ZyEl12 = c650330PWaLIZ3.el1()) != null && (value2 = interfaceC1162704ZyEl12.getValue()) != null && (mutableLiveData = value2.f) != null) {
                mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 98));
            }
            InterfaceC655010Pfs interfaceC655010Pfs = this.f;
            if (interfaceC655010Pfs != null && (mutableLiveDataFe14 = interfaceC655010Pfs.fe1()) != null) {
                C307640Bux.LIZ(mutableLiveDataFe14, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.manager.KtvComponentFirstLevelTabManager$initData$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C271010Acy) obj).LIZIZ;
                    }
                }, new AObjectS153S0100000_15(this, 92));
            }
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.f;
            if (interfaceC655010Pfs2 != null && (mutableLiveDataFe13 = interfaceC655010Pfs2.fe1()) != null) {
                C307640Bux.LIZ(mutableLiveDataFe13, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.manager.KtvComponentFirstLevelTabManager$initData$3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C271010Acy) obj).LJFF;
                    }
                }, new AObjectS153S0100000_15(this, 93));
                return;
            }
            return;
        }
        InterfaceC655010Pfs interfaceC655010Pfs3 = this.f;
        if (interfaceC655010Pfs3 != null && (mutableLiveDataFe12 = interfaceC655010Pfs3.fe1()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataFe12, AFLambdaS357S0000000_5.get$arr$(74));
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ4 = C268680AYd.LIZ();
        if (c650330PWaLIZ4 != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ4.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.j) != null) {
            nextLiveData.observe(this, new AObjectS153S0100000_15(this, 95));
        }
        InterfaceC655010Pfs interfaceC655010Pfs4 = this.f;
        if (interfaceC655010Pfs4 == null || (mutableLiveDataFe1 = interfaceC655010Pfs4.fe1()) == null) {
            return;
        }
        C307640Bux.LIZ(mutableLiveDataFe1, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.manager.KtvComponentFirstLevelTabManager$initData$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C271010Acy) obj).LIZ;
            }
        }, new AObjectS153S0100000_15(this, 94));
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager, X.InterfaceC654830Pfa
    public final C654850Pfc LIZIZ(Function0<Unit> function0) {
        C655000Pfr c655000Pfr = new C655000Pfr(this.d, LJII(), LJIIIIZZ(), LJFF());
        Function0<Unit> function0LJIIZILJ = LJIIZILJ();
        Function3<View, TabLayout, List<InterfaceC654820PfZ>, Unit> function3LJIJJLI = LJIJJLI();
        Function0<Unit> function0LJIJJ = LJIJJ();
        Function0<Unit> function0LJJI = LJJI();
        Function3<Integer, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> function3LJIIIZ = LJIIIZ();
        Function5<HSImageView, Function0<Unit>, FragmentActivity, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> function5LJIILL = LJIILL();
        Function3<Integer, HSImageView, List<? extends InterfaceC654820PfZ>, Unit> function3LJJ = LJJ();
        int iLIZJ = C1621630sBy.LIZJ(541.0f);
        return new C654850Pfc(c655000Pfr, new C655200PgB(function0LJIIZILJ, function3LJIJJLI, function0LJIJJ, function0LJJI, function3LJIIIZ, function3LJJ, function5LJIILL, Integer.valueOf(iLIZJ), true, AFLambdaS369S0000000_15.get$arr$(151), AFLambdaS477S0000000_15.get$arr$(8), null, null, null, null, 61568));
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0100 A[PHI: r1
      0x0100: PHI (r1v11 int) = (r1v9 int), (r1v14 int) binds: [B:75:0x00fe, B:78:0x010d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0115 A[PHI: r1
      0x0115: PHI (r1v10 int) = (r1v9 int), (r1v14 int) binds: [B:73:0x00fa, B:80:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0161  */
    @Override // com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.String> LJIIJ(int r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.manager.KtvComponentFirstLevelTabManager.LJIIJ(int, java.lang.String):kotlin.Pair");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KtvComponentFirstLevelTabManager(Integer num, String str, Context context, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC659110PmU interfaceC659110PmU) {
        List<C654810PfY> listLIZ;
        super(num, str, context, interfaceC271390Ada, interfaceC655600Pgp, interfaceC655010Pfs, interfaceC659110PmU);
        C654930Pfk c654930PfkLJIIL = C668970Q5s.LJIIL();
        C654810PfY c654810PfY = null;
        if (c654930PfkLJIIL != null && (listLIZ = c654930PfkLJIIL.LIZ()) != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C654810PfY) next).LIZIZ(), ModeType.KTV_COMPONENT.getValue())) {
                    c654810PfY = next;
                    break;
                }
            }
            c654810PfY = c654810PfY;
        }
        this.o = c654810PfY;
    }
}
