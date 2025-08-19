package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.Animator;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.exp.MSScaleResetOptExp;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265871Dfi extends ViewModel implements InterfaceC2265921Dfn {
    public final FragmentActivity a;
    public final Animator b;
    public final NextLiveData<C1681970tlI> c;
    public final NextLiveData<Float> d;
    public final NextLiveData<C0XZ0> e;
    public C1681970tlI f;
    public C776170UQa g;
    public String h;

    @Override // X.InterfaceC2265921Dfn
    public final void onActivityResume() {
    }

    @Override // X.InterfaceC2265921Dfn
    public final NextLiveData<C0XZ0> Zt() {
        return this.e;
    }

    @Override // X.InterfaceC2265921Dfn
    public final NextLiveData<Float> getCurrentOffset() {
        return this.d;
    }

    @Override // X.InterfaceC2265921Dfn
    public final NextLiveData<C1681970tlI> nT0() {
        return this.c;
    }

    @Override // X.InterfaceC2265921Dfn
    public final PadMultiScreenState state() {
        return this.f.LIZ;
    }

    @Override // X.InterfaceC2265921Dfn
    public final Boolean Rw0() {
        C1681970tlI value = this.c.getValue();
        if (value != null) {
            return Boolean.valueOf(value.LIZLLL);
        }
        return null;
    }

    @Override // X.InterfaceC2265921Dfn
    public final String Z91() {
        C1681970tlI c1681970tlI = this.f;
        if (c1681970tlI.LIZ != PadMultiScreenState.PAD_MULTI_STATE_CLOSED && c1681970tlI.LIZIZ != 0) {
            int i = c1681970tlI.LIZJ;
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (i != DuxWindowAdaptManager.LJI(null).LIZJ) {
                return this.h;
            }
        }
        return null;
    }

    public C2265871Dfi(FragmentActivity activity) {
        BaseListFragmentPanel baseListFragmentPanelLIZJ;
        VerticalViewPager viewPager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        List<InterfaceC1303530juu> list = C21645419gf.LIZ;
        for (InterfaceC1303530juu interfaceC1303530juu : C21645419gf.LIZ) {
            if (interfaceC1303530juu.LIZJ(activity)) {
                this.b = new Animator(activity, interfaceC1303530juu);
                this.c = new NextLiveData<>();
                this.d = new NextLiveData<>(Float.valueOf(0.0f));
                this.e = new NextLiveData<>();
                this.f = new C1681970tlI((PadMultiScreenState) null, 0, 0, false, 31);
                if (((Number) MSScaleResetOptExp.LIZ.getValue()).intValue() == 1 && (baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(this.a)) != null && (viewPager = baseListFragmentPanelLIZJ.getViewPager()) != null) {
                    viewPager.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.1Dfj
                        @Override // X.InterfaceC2287261EXx
                        public final /* synthetic */ void RR() {
                        }

                        @Override // X.InterfaceC2287261EXx
                        public final /* synthetic */ void onCurrentPageDataChanged() {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i) {
                        }

                        @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final /* synthetic */ void onPageSelected(int i) {
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i, float f, int i2) {
                            C2265871Dfi c2265871Dfi = this.a;
                            PadMultiScreenState padMultiScreenState = c2265871Dfi.f.LIZ;
                            if (padMultiScreenState != PadMultiScreenState.PAD_MULTI_STATE_OPENING && padMultiScreenState != PadMultiScreenState.PAD_MULTI_STATE_CLOSING) {
                                c2265871Dfi.h = null;
                            }
                        }
                    });
                    return;
                }
                return;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // X.InterfaceC2265921Dfn
    public final void Zp0(C1681970tlI splitStatus) {
        Intrinsics.checkNotNullParameter(splitStatus, "splitStatus");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSplitStatus ");
        sb.append(splitStatus);
        C109X.LIZLLL("LegacyMultiScreenControllerVM", StringBuilderCache.release(sb));
        PadMultiScreenState padMultiScreenState = this.f.LIZ;
        PadMultiScreenState padMultiScreenState2 = splitStatus.LIZ;
        if (padMultiScreenState != padMultiScreenState2) {
            String currentAwemeId = null;
            if (padMultiScreenState2 != PadMultiScreenState.PAD_MULTI_STATE_OPENING && padMultiScreenState2 != PadMultiScreenState.PAD_MULTI_STATE_CLOSING) {
                if (((Number) MSScaleResetOptExp.LIZ.getValue()).intValue() != 1) {
                    this.h = null;
                }
            } else {
                BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(this.a);
                if (baseListFragmentPanelLIZJ != null) {
                    currentAwemeId = baseListFragmentPanelLIZJ.getCurrentAwemeId();
                }
                this.h = currentAwemeId;
            }
        }
        this.f = splitStatus;
        this.c.postValue(splitStatus);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    @Override // X.InterfaceC2265921Dfn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H71(android.view.View r6, int r7, float r8, int r9, int r10, int r11, java.lang.String r12) {
        /*
            r5 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.PadMultiScreenScaleOptExperiment.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r3 = 0
            r1 = 1
            if (r0 != r1) goto L3a
            X.0UQa r0 = r5.g
            if (r0 == 0) goto L31
            float r0 = r0.LIZ
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto L33
            X.0UQa r2 = r5.g
            if (r2 == 0) goto L33
            int r0 = r2.LIZIZ
            if (r7 != r0) goto L33
            int r0 = r2.LIZJ
            if (r9 != r0) goto L33
            int r0 = r2.LIZLLL
            if (r10 != r0) goto L33
            return
        L31:
            r0 = 0
            goto L1a
        L33:
            X.0UQa r0 = new X.0UQa
            r0.<init>(r8, r7, r9, r10)
            r5.g = r0
        L3a:
            com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.utils.anim.Animator r4 = r5.b
            r4.getClass()
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 == 0) goto L4b
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 == 0) goto L4b
            r3 = 1
        L4b:
            int r0 = r4.LIZJ
            if (r0 != 0) goto L7e
            if (r3 != r1) goto L90
            kotlin.Lazy r0 = r4.LIZLLL
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L7c
            int r2 = r0.getMeasuredWidth()
        L5f:
            kotlin.Lazy r0 = r4.LIZLLL
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L6c
            X.C0ZN7.LIZ(r9, r0)
        L6c:
            X.0juu r1 = r4.LIZIZ
            androidx.fragment.app.FragmentActivity r0 = r4.LIZ
            java.util.List r0 = r1.LIZIZ(r9, r0)
            r4.LJ = r0
            r4.LIZ(r2)
        L79:
            r4.LIZJ = r3
            return
        L7c:
            r2 = -1
            goto L5f
        L7e:
            if (r0 != r1) goto L90
            if (r3 != r1) goto L90
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r1 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r4.LIZ
            boolean r0 = r1.LJIIJ(r0)
            if (r0 == 0) goto L79
            r4.LIZ(r7)
            goto L79
        L90:
            kotlin.Lazy r0 = r4.LIZLLL
            java.lang.Object r0 = r0.getValue()
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L9d
            X.C0ZN7.LIZ(r7, r0)
        L9d:
            java.util.List<X.0ZP2> r0 = r4.LJ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Laf
            X.0juu r1 = r4.LIZIZ
            androidx.fragment.app.FragmentActivity r0 = r4.LIZ
            java.util.List r0 = r1.LIZIZ(r9, r0)
            r4.LJ = r0
        Laf:
            java.util.List<X.0ZP2> r0 = r4.LJ
            java.util.Iterator r2 = r0.iterator()
        Lb5:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r2.next()
            X.0ZP2 r0 = (X.C0ZP2) r0
            kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r0.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.invoke(r0)
            goto Lb5
        Lcb:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r4.LJ = r0
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2265871Dfi.H71(android.view.View, int, float, int, int, int, java.lang.String):void");
    }
}
