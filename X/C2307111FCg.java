package X;

import Y.AObjectS7S1101000_50;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1FCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307111FCg {
    public final SparseArray<C2307091FCe> LIZ;
    public final C2307191FCo LIZIZ;

    public C2307111FCg(FragmentActivity fragmentActivity, ObjectContainer objectContainer, InterfaceC700130RRo interfaceC700130RRo, C700750RTy c700750RTy, Function2 function2, Function1 function1, DiyPropMobHelper diyPropMobHelper) {
        SparseArray<C2307091FCe> sparseArray = new SparseArray<>();
        this.LIZ = sparseArray;
        sparseArray.put(0, new C2307091FCe(fragmentActivity, c700750RTy) { // from class: X.1FCc
            @Override // X.C2307091FCe
            public final void LIZJ(C1457905gU c1457905gU) {
                this.LIZ = c1457905gU;
                c1457905gU.setEffectTextChangeListener(new InterfaceC1457805gT() { // from class: X.1FCl
                    @Override // X.InterfaceC1457805gT
                    public final void LIZ(String str) {
                    }

                    @Override // X.InterfaceC1457805gT
                    public final void LIZIZ(String str) {
                        C2307071FCc c2307071FCc = this.LIZ;
                        if (c2307071FCc.LJI) {
                            c2307071FCc.LJ(str);
                        }
                    }
                });
            }

            @Override // X.C2307091FCe
            public final void LIZLLL(int i, String str) {
                this.LIZJ.LIZ(new AObjectS7S1101000_50(this, i, str, 0));
            }
        });
        sparseArray.put(1, new C2307091FCe(fragmentActivity, c700750RTy) { // from class: X.1FCd
            @Override // X.C2307091FCe
            public final void LIZIZ() {
                InterfaceC2307151FCk interfaceC2307151FCk;
                C2307141FCj c2307141FCj;
                if (!TextUtils.isEmpty(this.LJIIIIZZ) && (interfaceC2307151FCk = this.LIZJ) != null && (c2307141FCj = this.LIZLLL) != null) {
                    interfaceC2307151FCk.LJIJJ(c2307141FCj.LIZIZ, c2307141FCj.LIZJ, this.LJIIIIZZ, c2307141FCj.LIZLLL);
                    this.LIZJ.LJIJI();
                }
            }

            @Override // X.C2307091FCe
            public final void LIZJ(C1457905gU c1457905gU) {
                c1457905gU.setEffectTextChangeListener(new InterfaceC1457805gT() { // from class: X.1FCf
                    @Override // X.InterfaceC1457805gT
                    public final void LIZIZ(String str) {
                        C2307081FCd c2307081FCd = this.LIZ;
                        if (c2307081FCd.LJI) {
                            c2307081FCd.LJ(str);
                        }
                    }

                    @Override // X.InterfaceC1457805gT
                    public final void LIZ(String str) {
                        C2307081FCd c2307081FCd = this.LIZ;
                        c2307081FCd.LJIIIIZZ = str;
                        c2307081FCd.LIZJ.LJIJI();
                        C2307081FCd c2307081FCd2 = this.LIZ;
                        InterfaceC2307151FCk interfaceC2307151FCk = c2307081FCd2.LIZJ;
                        C2307141FCj c2307141FCj = c2307081FCd2.LIZLLL;
                        interfaceC2307151FCk.LJIJJ(c2307141FCj.LIZIZ, c2307141FCj.LIZJ, str, c2307141FCj.LIZLLL);
                    }
                });
                super.LIZJ(c1457905gU);
            }

            @Override // X.C2307091FCe
            public final void LIZLLL(int i, String str) {
                this.LIZJ.LIZ(new AObjectS7S1101000_50(this, i, str, 1));
            }
        });
        sparseArray.put(2, new C2307061FCb(fragmentActivity, c700750RTy, function2, diyPropMobHelper));
        this.LIZIZ = new C2307191FCo(interfaceC700130RRo, objectContainer, sparseArray, fragmentActivity, function1);
    }
}
