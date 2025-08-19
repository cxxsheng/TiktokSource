package X;

import android.R;
import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.scene.utlity.SceneInstanceUtility;

/* renamed from: X.1DsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273661DsH {
    public final Activity LIZ;
    public final Class<? extends AbstractC2274651Dts> LIZIZ;
    public boolean LIZLLL;
    public InterfaceC709770Rm0 LJ;
    public int LIZJ = R.id.content;
    public String LJFF = "LifeCycleFragment";

    public final InterfaceC761530TnI LIZ() {
        final AbstractC2274651Dts abstractC2274651Dts;
        Activity activity = this.LIZ;
        int i = this.LIZJ;
        Class<? extends AbstractC2274651Dts> cls = this.LIZIZ;
        InterfaceC709770Rm0 interfaceC709770Rm0 = this.LJ;
        boolean z = this.LIZLLL;
        String str = this.LJFF;
        C20342614c1.LIZ();
        if (str != null) {
            C13KM.LIZ(activity, str);
            FragmentC2273631DsE fragmentC2273631DsE = null;
            if (interfaceC709770Rm0 == null || (abstractC2274651Dts = (AbstractC2274651Dts) interfaceC709770Rm0.LIZ(activity.getClass().getClassLoader(), cls.getName(), null)) == null) {
                abstractC2274651Dts = (AbstractC2274651Dts) SceneInstanceUtility.LIZ(cls, null);
            }
            if (!C2273811DsW.LJ(activity)) {
                return new InterfaceC761530TnI(abstractC2274651Dts) { // from class: X.1DsJ
                    public final AbstractC2274651Dts LIZ;

                    @Override // X.InterfaceC761530TnI
                    public final AbstractC2274651Dts LIZ() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = abstractC2274651Dts;
                    }
                };
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            FragmentC2273631DsE fragmentC2273631DsE2 = (FragmentC2273631DsE) fragmentManager.findFragmentByTag(str);
            if (fragmentC2273631DsE2 != null && !z) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentC2273631DsE2);
                C2273811DsW.LIZ(fragmentManager, fragmentTransactionBeginTransaction, true);
            } else {
                fragmentC2273631DsE = fragmentC2273631DsE2;
            }
            C1228590hy2 c1228590hy2 = new C1228590hy2(activity);
            if (fragmentC2273631DsE != null) {
                fragmentC2273631DsE.b = new C2273731DsO(i, c1228590hy2, abstractC2274651Dts, FragmentC2273551Ds6.LIZ(activity, str, false, true), z);
            } else {
                FragmentC2273631DsE fragmentC2273631DsE3 = new FragmentC2273631DsE();
                FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentTransactionBeginTransaction2, i, fragmentC2273631DsE3, str);
                fragmentC2273631DsE3.b = new C2273731DsO(i, c1228590hy2, abstractC2274651Dts, FragmentC2273551Ds6.LIZ(activity, str, !z, true), z);
                C2273811DsW.LIZ(fragmentManager, fragmentTransactionBeginTransaction2, true);
            }
            return new InterfaceC761530TnI() { // from class: X.1DsL
                @Override // X.InterfaceC761530TnI
                public final AbstractC2274651Dts LIZ() {
                    return abstractC2274651Dts;
                }
            };
        }
        throw new IllegalArgumentException("tag cant be null");
    }

    public C2273661DsH(Activity activity, Class cls) {
        C2273811DsW.LJI(activity, "Activity can't be null");
        this.LIZ = activity;
        C2273811DsW.LJI(cls, "Root Scene class can't be null");
        this.LIZIZ = cls;
    }
}
