package com.bytedance.android.livesdk.ktvimpl.base.karaokestation;

import X.AbstractC1443570nYm;
import X.C0PS0;
import X.C0PV9;
import X.C0PWP;
import X.C269530Aaa;
import X.C270860Acj;
import X.C307620Buv;
import X.C654810PfY;
import X.C654850Pfc;
import X.C655000Pfr;
import X.C655200PgB;
import X.InterfaceC1162704Zy;
import X.InterfaceC1429805bx;
import X.InterfaceC271390Ada;
import X.InterfaceC654820PfZ;
import X.InterfaceC654830Pfa;
import X.InterfaceC654860Pfd;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC659110PmU;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class BaseFirstLevelTabManager implements InterfaceC654830Pfa, InterfaceC1429805bx {
    public Integer a;
    public String b;
    public final Context c;
    public final InterfaceC271390Ada d;
    public final InterfaceC655600Pgp e;
    public final InterfaceC655010Pfs f;
    public final InterfaceC659110PmU g;
    public TabLayout l;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(52));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(150));
    public final Map<FirstLevelTab, Integer> j = new LinkedHashMap();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(148));

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleRegistry f6682m = new LifecycleRegistry(this);
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(149));

    public abstract C654810PfY LJIIL();

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.f6682m;
    }

    public final Function1<List<InterfaceC654820PfZ>, Unit> LJFF() {
        return new ALambdaS899S0100000_15(this, 418);
    }

    public final Function3<String, TabLayout, Context, Unit> LJII() {
        return new ALambdaS1002S0100000_15(this, 5);
    }

    public final Function0<Unit> LJIIIIZZ() {
        return new ALambdaS846S0100000_15(this, 272);
    }

    public final Function3<Integer, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> LJIIIZ() {
        return new ALambdaS1002S0100000_15(this, 6);
    }

    public final Function5<HSImageView, Function0<Unit>, FragmentActivity, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> LJIILL() {
        return new BaseFirstLevelTabManager$initBusinessEntryAction$1(this);
    }

    public final Function0<Unit> LJIIZILJ() {
        return new ALambdaS846S0100000_15(this, 273);
    }

    public final Function0<Unit> LJIJJ() {
        return new ALambdaS846S0100000_15(this, 274);
    }

    public final Function3<View, TabLayout, List<InterfaceC654820PfZ>, Unit> LJIJJLI() {
        return new ALambdaS1002S0100000_15(this, 7);
    }

    public final Function3<Integer, HSImageView, List<? extends InterfaceC654820PfZ>, Unit> LJJ() {
        return new ALambdaS1002S0100000_15(this, 8);
    }

    public final Function0<Unit> LJJI() {
        return new ALambdaS846S0100000_15(this, 275);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public final List<String> LJIIJJI() {
        return (List) this.h.getValue();
    }

    public final List<InterfaceC654820PfZ> LJIILIIL() {
        return (List) this.i.getValue();
    }

    public final boolean LJIILJJIL() {
        InterfaceC659110PmU interfaceC659110PmU = this.g;
        if (interfaceC659110PmU == null || !interfaceC659110PmU.Im()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC654830Pfa
    public final void clearData() {
        this.f6682m.setCurrentState(Lifecycle.State.DESTROYED);
        ((CompositeDisposable) this.k.getValue()).clear();
        this.l = null;
        LJIILIIL().clear();
    }

    public void LJ() {
        long j;
        int iIntValue;
        this.f6682m.setCurrentState(Lifecycle.State.STARTED);
        FirstLevelTab firstLevelTab = FirstLevelTab.MySongTab;
        if (LJIILJJIL()) {
            j = 1L;
        } else {
            j = 0L;
        }
        LJIJI(firstLevelTab, j);
        FirstLevelTab firstLevelTab2 = FirstLevelTab.OrderedSongTab;
        Integer numLJ = KSongOrderSongUtilKt.LJ(this.f);
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        LJIJ(firstLevelTab2, iIntValue);
    }

    public void LJIILLIIL() {
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0PS0 c0ps0Ij1;
        Disposable disposableLl1;
        this.f6682m.setCurrentState(Lifecycle.State.CREATED);
        InterfaceC655010Pfs interfaceC655010Pfs = this.f;
        if (interfaceC655010Pfs != null && (c0ps0Ij1 = interfaceC655010Pfs.ij1()) != null && (disposableLl1 = c0ps0Ij1.ll1(null, false, new AConsumerS102S0100000_15(this, 183))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, (CompositeDisposable) this.k.getValue());
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null && (observableOnValueChanged = interfaceC1162704ZyAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 419), 184))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.k.getValue());
        }
        KtvContext.L1.getClass();
        Disposable disposableSubscribe2 = C0PWP.LJI().hl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 420), 184));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, (CompositeDisposable) this.k.getValue());
        }
    }

    @Override // X.InterfaceC654830Pfa
    public C654850Pfc LIZIZ(Function0<Unit> function0) {
        return new C654850Pfc(new C655000Pfr(this.d, new ALambdaS1002S0100000_15(this, 5), new ALambdaS846S0100000_15(this, 272), new ALambdaS899S0100000_15(this, 418)), new C655200PgB(new ALambdaS846S0100000_15(this, 273), new ALambdaS1002S0100000_15(this, 7), new ALambdaS846S0100000_15(this, 274), new ALambdaS846S0100000_15(this, 275), new ALambdaS1002S0100000_15(this, 6), new ALambdaS1002S0100000_15(this, 8), new BaseFirstLevelTabManager$initBusinessEntryAction$1(this), null, false, null, null, null, null, null, null, 65408));
    }

    @Override // X.InterfaceC654830Pfa
    public final void LIZLLL(Integer num, String str) {
        this.a = num;
        this.b = str;
    }

    public Pair<Integer, String> LJIIJ(int i, String secondLevelTabName) {
        Intrinsics.checkNotNullParameter(secondLevelTabName, "secondLevelTabName");
        Integer num = this.a;
        if (num != null) {
            i = num.intValue();
        }
        String str = this.b;
        if (str != null) {
            secondLevelTabName = str;
        }
        return new Pair<>(Integer.valueOf(i), secondLevelTabName);
    }

    public final void LJIJI(FirstLevelTab firstLevelTab, Long l) {
        long jLongValue;
        InterfaceC654860Pfd interfaceC654860Pfd;
        InterfaceC654860Pfd interfaceC654860Pfd2;
        Intrinsics.checkNotNullParameter(firstLevelTab, "firstLevelTab");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        int iIntValue = -1;
        KeyEvent.Callback customView = null;
        if (jLongValue > 0) {
            TabLayout tabLayout = this.l;
            if (tabLayout != null) {
                Integer num = (Integer) ((LinkedHashMap) this.j).get(firstLevelTab);
                if (num != null) {
                    iIntValue = num.intValue();
                }
                TabLayout.Tab tabAt = tabLayout.getTabAt(iIntValue);
                if (tabAt != null) {
                    customView = tabAt.getCustomView();
                }
            }
            if ((customView instanceof InterfaceC654860Pfd) && (interfaceC654860Pfd2 = (InterfaceC654860Pfd) customView) != null) {
                interfaceC654860Pfd2.LLZZLLIL(0);
                return;
            }
            return;
        }
        TabLayout tabLayout2 = this.l;
        if (tabLayout2 != null) {
            Integer num2 = (Integer) ((LinkedHashMap) this.j).get(firstLevelTab);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            TabLayout.Tab tabAt2 = tabLayout2.getTabAt(iIntValue);
            if (tabAt2 != null) {
                customView = tabAt2.getCustomView();
            }
        }
        if (!(customView instanceof InterfaceC654860Pfd) || (interfaceC654860Pfd = (InterfaceC654860Pfd) customView) == null) {
            return;
        }
        interfaceC654860Pfd.LLZZLLIL(8);
    }

    @Override // X.InterfaceC654830Pfa
    public final void LIZ(int i, String secondLevelTabName) {
        FirstLevelTab firstLevelTab;
        ModeType modeTypeN41;
        String strEj;
        C270860Acj c270860AcjTj;
        Object next;
        Intrinsics.checkNotNullParameter(secondLevelTabName, "secondLevelTabName");
        Iterator<T> it = LJIILIIL().iterator();
        while (it.hasNext()) {
            ((InterfaceC654820PfZ) it.next()).resetData();
        }
        Pair<Integer, String> pairLJIIJ = LJIIJ(i, secondLevelTabName);
        int iIntValue = pairLJIIJ.getFirst().intValue();
        String second = pairLJIIJ.getSecond();
        FirstLevelTab[] firstLevelTabArrValues = FirstLevelTab.values();
        int length = firstLevelTabArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                firstLevelTab = firstLevelTabArrValues[i2];
                if (iIntValue == firstLevelTab.getValue()) {
                    break;
                } else {
                    i2++;
                }
            } else {
                firstLevelTab = FirstLevelTab.OrderSongTab;
                break;
            }
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.f;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        InterfaceC271390Ada interfaceC271390Ada = this.d;
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.f;
        if (interfaceC655010Pfs2 != null) {
            strEj = interfaceC655010Pfs2.ej();
        } else {
            strEj = null;
        }
        KSongOrderSongUtilKt.LJIILJJIL(modeTypeN41, interfaceC271390Ada, firstLevelTab, strEj, false, second, 16);
        InterfaceC271390Ada interfaceC271390Ada2 = this.d;
        if (interfaceC271390Ada2 != null) {
            interfaceC271390Ada2.Vb1(firstLevelTab.getValue(), UpdateTabType.DEFAULT);
        }
        InterfaceC271390Ada interfaceC271390Ada3 = this.d;
        if (interfaceC271390Ada3 == null || (c270860AcjTj = interfaceC271390Ada3.ra0(firstLevelTab.getValue(), second)) == null) {
            InterfaceC271390Ada interfaceC271390Ada4 = this.d;
            if (interfaceC271390Ada4 != null) {
                c270860AcjTj = interfaceC271390Ada4.Tj(firstLevelTab.getValue());
            } else {
                c270860AcjTj = null;
            }
        }
        Iterator<T> it2 = LJIILIIL().iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((InterfaceC654820PfZ) next).getFirstLevelTab().getValue() == firstLevelTab.getValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC654820PfZ interfaceC654820PfZ = (InterfaceC654820PfZ) next;
        if (interfaceC654820PfZ != null) {
            interfaceC654820PfZ.onSecondLevelTabViewSelected(c270860AcjTj, SecondLevelTabViewSelectedType.Default);
        }
        if (this.a != null) {
            this.a = null;
        }
        if (this.b != null) {
            this.b = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(int r7, java.util.List<? extends X.InterfaceC654820PfZ> r8) {
        /*
            r6 = this;
            kotlin.properties.ReadOnlyProperty r2 = X.C668970Q5s.LJLJJI
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C668970Q5s.LIZ
            r0 = 81
            r1 = r1[r0]
            r0 = 0
            java.lang.Object r0 = r2.getValue(r0, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r5 = r0.intValue()
            java.lang.Object r0 = r8.get(r7)
            X.0PfZ r0 = (X.InterfaceC654820PfZ) r0
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = r0.getFirstLevelTab()
            int r1 = r0.getValue()
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab.OrderedSongTab
            int r0 = r0.getValue()
            r4 = 0
            if (r1 == r0) goto La0
            java.lang.Object r0 = r8.get(r7)
            X.0PfZ r0 = (X.InterfaceC654820PfZ) r0
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = r0.getFirstLevelTab()
            int r1 = r0.getValue()
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab.OrderSongTab
            int r0 = r0.getValue()
            if (r1 == r0) goto La0
            r3 = 0
        L41:
            com.bytedance.android.live.ktv.common.model.KtvMode r1 = X.C269880Ab9.LIZ()
            com.bytedance.android.live.ktv.common.model.KtvMode r0 = com.bytedance.android.live.ktv.common.model.KtvMode.LIVE_KTV
            if (r1 != r0) goto L7a
            boolean r0 = X.C270760AcZ.LJIIIIZZ()
            if (r0 != 0) goto L7a
            kotlin.Lazy r0 = r6.n
            java.lang.Object r2 = r0.getValue()
            com.bytedance.ies.sdk.widgets.DataCenter r2 = (com.bytedance.ies.sdk.widgets.DataCenter) r2
            if (r2 == 0) goto L7b
            java.lang.String r1 = "data_link_state"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L7b
            int r2 = r0.intValue()
            r0 = 4
            boolean r1 = X.C270180Abd.LIZ(r2, r0)
            r0 = 64
            boolean r0 = X.C270180Abd.LIZ(r2, r0)
            if (r1 != 0) goto L7a
            if (r0 == 0) goto L7b
        L7a:
            return r4
        L7b:
            if (r5 <= 0) goto L7a
            if (r3 == 0) goto L7a
            X.0PQa r0 = X.C311420C2n.c
            r0.getClass()
            boolean r0 = X.C648770PQa.LJI()
            if (r0 != 0) goto L7a
            X.04V9 r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Integer>() { // from class: X.04V9
                static {
                    /*
                        X.04V9 r0 = new X.04V9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.04V9) X.04V9.LIZ X.04V9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C04V9.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        r0 = 0
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                        java.lang.String r1 = "live_personal_karaoke_entrance_scene"
                        java.lang.String r0 = "是否开启点歌台面板顶部横幅"
                        r3.<init>(r1, r0, r2, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C04V9.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L7a
            boolean r0 = X.C310600Bzj.LIZJ()
            if (r0 != 0) goto L7a
            r4 = 1
            return r4
        La0:
            r3 = 1
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager.LJI(int, java.util.List):boolean");
    }

    public final void LJIJ(FirstLevelTab firstLevelTab, int i) {
        KeyEvent.Callback customView;
        Object next;
        String strRelease;
        InterfaceC654860Pfd interfaceC654860Pfd;
        int iIntValue;
        Intrinsics.checkNotNullParameter(firstLevelTab, "firstLevelTab");
        Iterator<T> it = LJIILIIL().iterator();
        while (true) {
            customView = null;
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC654820PfZ) next).getFirstLevelTab().getValue() == firstLevelTab.getValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC654820PfZ interfaceC654820PfZ = (InterfaceC654820PfZ) next;
        if (interfaceC654820PfZ == null || (strRelease = interfaceC654820PfZ.getFirstLevelTabFragmentName()) == null) {
            strRelease = "";
        }
        if (i != 0) {
            C0PV9.LIZ.getClass();
            if (!C0PV9.LJIIIIZZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(' ');
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            }
        }
        TabLayout tabLayout = this.l;
        if (tabLayout != null) {
            Integer num = (Integer) ((LinkedHashMap) this.j).get(firstLevelTab);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            TabLayout.Tab tabAt = tabLayout.getTabAt(iIntValue);
            if (tabAt != null) {
                customView = tabAt.getCustomView();
            }
        }
        if ((customView instanceof InterfaceC654860Pfd) && (interfaceC654860Pfd = (InterfaceC654860Pfd) customView) != null) {
            interfaceC654860Pfd.setTabName(strRelease);
        }
    }

    public BaseFirstLevelTabManager(Integer num, String str, Context context, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655600Pgp interfaceC655600Pgp, InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC659110PmU interfaceC659110PmU) {
        this.a = num;
        this.b = str;
        this.c = context;
        this.d = interfaceC271390Ada;
        this.e = interfaceC655600Pgp;
        this.f = interfaceC655010Pfs;
        this.g = interfaceC659110PmU;
    }
}
