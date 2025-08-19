package X;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabViewCreator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1BVV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVV implements C1BV7 {
    public final C2207911BMs LIZ;
    public final ViewGroup LIZIZ;
    public final ViewGroup LIZJ;
    public final HomeTopTabViewCreator LIZLLL;
    public final Map<String, WeakReference<C1BVU>> LJ;
    public int LJFF;
    public int LJI;
    public Boolean LJII;
    public Boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final List<InterfaceC2210551BWw> LJIIJ;
    public String LJIIJJI;
    public Float LJIIL;
    public Float LJIILIIL;
    public Integer LJIILJJIL;

    @Override // X.C1BV7
    public final int LIZ() {
        return this.LJFF;
    }

    @Override // X.C1BV7
    public final Float LJJZZI() {
        return this.LJIILIIL;
    }

    @Override // X.C1BV7
    public final Integer LJL() {
        return this.LJIILJJIL;
    }

    public final float LIZLLL() {
        return this.LIZIZ.getAlpha();
    }

    @Override // X.C1BV7
    public final boolean LJJLJ() {
        Boolean bool = this.LJII;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.C1BV7
    public final List<C1BVU> LJJLIIJ() {
        ArrayList arrayList = new ArrayList();
        Iterator<C2207911BMs> it = this.LIZ.LIZJ.iterator();
        while (it.hasNext()) {
            C1BVU c1bvuLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(it.next().LIZ);
            if (c1bvuLJJLIIIJLLLLLLLZ != null) {
                arrayList.add(c1bvuLJJLIIIJLLLLLLLZ);
            }
        }
        return arrayList;
    }

    @Override // X.C1BV7
    public final List<View> LJJLJLI() {
        ArrayList arrayList = new ArrayList();
        Iterator<C2207911BMs> it = this.LIZ.LIZJ.iterator();
        while (it.hasNext()) {
            View tabView = getTabView(it.next().LIZ);
            if (tabView != null) {
                arrayList.add(tabView);
            }
        }
        return arrayList;
    }

    @Override // X.C1BV7
    public final void LJLI() {
        boolean zBooleanValue;
        Iterator it = ((LinkedHashMap) this.LJ).entrySet().iterator();
        while (it.hasNext()) {
            C1BVU c1bvu = (C1BVU) ((Reference) ((Map.Entry) it.next()).getValue()).get();
            if (c1bvu != null) {
                Boolean bool = this.LJIIIIZZ;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                c1bvu.E4(zBooleanValue);
            }
        }
    }

    @Override // X.C1BV7
    public final void LJJZ() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        float fFloatValue;
        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
        Boolean bool = this.LJIIIIZZ;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        float fLIZIZ = C2308821FIv.LIZIZ(zBooleanValue, true);
        Boolean bool2 = this.LJIIIIZZ;
        if (bool2 != null) {
            zBooleanValue2 = bool2.booleanValue();
        } else {
            zBooleanValue2 = true;
        }
        float fLIZIZ2 = C2308821FIv.LIZIZ(zBooleanValue2, false);
        for (Map.Entry entry : ((LinkedHashMap) this.LJ).entrySet()) {
            C1BVU c1bvu = (C1BVU) ((Reference) entry.getValue()).get();
            if (c1bvu != null) {
                if (!c1bvu.j4()) {
                    if (Intrinsics.areEqual(entry.getKey(), this.LJIIJJI)) {
                        Float f = this.LJIIL;
                        if (f != null) {
                            fFloatValue = f.floatValue();
                        } else {
                            fFloatValue = fLIZIZ;
                        }
                    } else {
                        Float f2 = this.LJIILIIL;
                        if (f2 != null) {
                            fFloatValue = f2.floatValue();
                        } else {
                            fFloatValue = fLIZIZ2;
                        }
                    }
                    DuxTextView titleView = c1bvu.getTitleView();
                    if (fFloatValue == 1.0f && this.LJIIIZ) {
                        titleView.setAlpha(fFloatValue);
                        this.LJIIIZ = false;
                    } else if (titleView.getAlpha() != fFloatValue) {
                        titleView.setPivotY(titleView.getHeight() / 2.0f);
                        if (!c1bvu.LJIIJJI()) {
                            titleView.setAlpha(fFloatValue);
                        }
                    }
                }
                IHomePageDiffAbility iHomePageDiffAbilityLJJIJIIJIL = HomePageDiffAbilityDefaultImpl.LJJIJIIJIL();
                Intrinsics.areEqual(entry.getKey(), this.LJIIJJI);
                iHomePageDiffAbilityLJJIJIIJIL.LJIJ(c1bvu);
            }
        }
    }

    @Override // X.C1BV7
    public final void LJJLIL(Float f) {
        this.LJIILIIL = f;
    }

    public final void LJFF(String str) {
        this.LJIIJJI = str;
        this.LIZIZ.setAlpha(1.0f);
        LJJZ();
    }

    public final void LJI(String str) {
        TypeIntrinsics.asMutableMap(this.LJ).remove(str);
    }

    @Override // X.C1BV7
    public final TextView LJJLIIIJLJLI(String str) {
        C1BVU c1bvuLJJLIIIJLLLLLLLZ = LJJLIIIJLLLLLLLZ(str);
        if (c1bvuLJJLIIIJLLLLLLLZ != null) {
            return c1bvuLJJLIIIJLLLLLLLZ.getTitleView();
        }
        return null;
    }

    @Override // X.C1BV7
    public final void LJJZZIII(C2210091BVc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIIJ).add(listener);
    }

    @Override // X.C1BV7
    public final void LJLIIIL(C2210091BVc listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJIIJ).remove(listener);
    }

    @Override // X.C1BV7
    public final C1BVU LJJLIIIJLLLLLLLZ(String str) {
        Reference reference = (Reference) ((LinkedHashMap) this.LJ).get(str);
        if (reference != null) {
            return (C1BVU) reference.get();
        }
        return null;
    }

    @Override // X.C1BV7
    public final View getTabView(String str) {
        C1BVU c1bvu;
        Reference reference = (Reference) ((LinkedHashMap) this.LJ).get(str);
        if (reference != null && (c1bvu = (C1BVU) reference.get()) != null) {
            return c1bvu.getView();
        }
        return null;
    }

    @Override // X.C1BV7
    public final void LIZJ(Integer num) {
        this.LJIILJJIL = num;
        Iterator it = ((LinkedHashMap) this.LJ).entrySet().iterator();
        while (it.hasNext()) {
            C1BVU c1bvu = (C1BVU) ((Reference) ((Map.Entry) it.next()).getValue()).get();
            if (c1bvu != null) {
                c1bvu.LIZJ(num);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r26) {
        /*
            Method dump skipped, instructions count: 1243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BVV.LJII(boolean):void");
    }

    public final void LJ(final InterfaceC2210451BWm interfaceC2210451BWm, final boolean z) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            this.LJII = Boolean.valueOf(interfaceC2210451BWm.LIZLLL());
            if (((ArrayList) this.LJIIJ).size() > 0) {
                for (InterfaceC2210551BWw interfaceC2210551BWw : this.LJIIJ) {
                    if (interfaceC2210551BWw != null) {
                        interfaceC2210551BWw.LIZ(interfaceC2210451BWm, z);
                    }
                }
                return;
            }
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BWV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ(interfaceC2210451BWm, z);
            }
        });
    }

    public final void LJIIIIZZ(InterfaceC2210451BWm interfaceC2210451BWm, boolean z) {
        C1BVT c1bvtLIZ;
        this.LJI = interfaceC2210451BWm.LIZJ();
        Iterator it = ((LinkedHashMap) this.LJ).values().iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            C1BVU c1bvu = (C1BVU) ((Reference) it.next()).get();
            if (c1bvu != null) {
                if (z) {
                    c1bvu.m4(this.LJI);
                    c1bvu.q4(this.LJFF, true);
                } else {
                    int i = this.LJFF;
                    int width = c1bvu.getWidth();
                    int iLJIIIIZZ = c1bvu.LJIIIIZZ(false) + i;
                    if (width > 0 && width != iLJIIIIZZ) {
                        c1bvu.m4(this.LJI);
                        c1bvu.q4(i, true);
                    }
                }
                z2 = true;
            }
        }
        if (z2 && (c1bvtLIZ = C1BWF.LIZ()) != null) {
            c1bvtLIZ.LJ();
        }
    }

    @Override // X.C1BV7
    public final void LJJLL(Float f, boolean z) {
        if (f != null) {
            this.LIZIZ.setAlpha(f.floatValue());
        }
        Iterator it = ((LinkedHashMap) this.LJ).values().iterator();
        while (it.hasNext()) {
            C1BVU c1bvu = (C1BVU) ((Reference) it.next()).get();
            if (c1bvu != null && !c1bvu.j4()) {
                c1bvu.x4(z);
                c1bvu.n4(Boolean.valueOf(z));
            }
        }
        this.LJIIIIZZ = Boolean.valueOf(z);
    }

    public C1BVV(C2207911BMs rootNode, ViewGroup parentView, C1BW8 rootView) {
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootNode;
        this.LIZIZ = parentView;
        this.LIZJ = rootView;
        this.LIZLLL = HomeTopTabViewCreator.LIZ;
        this.LJ = new LinkedHashMap();
        this.LJIIIZ = true;
        this.LJIIJ = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C2207911BMs r12, android.view.View.OnTouchListener r13, android.view.View.OnClickListener r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BVV.LIZIZ(X.1BMs, android.view.View$OnTouchListener, android.view.View$OnClickListener, android.os.Bundle):void");
    }
}
