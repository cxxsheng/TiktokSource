package X;

import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.HorizonItemViewModelOwner;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.view.RectListProgressBar;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1662000tF5 implements InterfaceC1662040tF9, HorizonItemViewModelOwner, InterfaceC1660310tCM, InterfaceC1660280tCJ {
    public final HorizonItemViewModel a;
    public final ViewGroup b;
    public final View c;
    public View d;
    public final ViewGroup e;
    public final RectListProgressBar f;
    public InterfaceC1661340tE1 g;
    public final C1662010tF6 h;
    public Integer i;
    public final C1657430t7i j;
    public final HorizonParams k;
    public final InterfaceC1662100tFF l;

    public boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC1662040tF9
    public void LLJLL() {
    }

    @Override // X.InterfaceC1662040tF9
    public void Qo() {
    }

    @Override // X.InterfaceC1660310tCM
    public String getTag() {
        return "ProgressController";
    }

    @Override // X.InterfaceC1660280tCJ, X.InterfaceC1657510t7q
    public final C1657430t7i LJJII() {
        return this.j;
    }

    @Override // X.InterfaceC1657510t7q
    public final InterfaceC1661380tE5 LJJII() {
        return this.j;
    }

    @Override // X.InterfaceC1662040tF9
    public final boolean isPaused() {
        return this.h.LJII;
    }

    @Override // X.InterfaceC1662040tF9
    public final boolean isStarted() {
        return this.h.LJI;
    }

    @Override // X.InterfaceC1662040tF9
    public final void reset() {
        this.h.LIZ();
    }

    public boolean LIZJ() {
        return this.k.LIZIZ().LJIJJLI;
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        String uniqueKey;
        IHorizonView iHorizonView = this.k.LJIIIZ;
        if (iHorizonView == null || (uniqueKey = iHorizonView.getUniqueKey()) == null) {
            return "";
        }
        return uniqueKey;
    }

    @Override // X.InterfaceC1662040tF9
    public void unBind() {
        this.h.LJFF(false);
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.reset();
        }
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1662040tF9
    public final void ky() {
        HorizonView progressCallback;
        InterfaceC1660950tDO interfaceC1660950tDO = this.k.LJIIJ;
        if (interfaceC1660950tDO != null && (progressCallback = interfaceC1660950tDO.getProgressCallback()) != null) {
            progressCallback.onPlayCompleted(this.a.getCurrentPosition());
        }
        IHorizonView iHorizonView = this.k.LJIIIZ;
        if (iHorizonView != null) {
            iHorizonView.setCurrentPosition(this.a.c, true, 0L);
        }
    }

    @Override // X.InterfaceC1662040tF9
    public final void pause() {
        C1662010tF6 c1662010tF6 = this.h;
        c1662010tF6.getClass();
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task-");
        sb.append(c1662010tF6.hashCode());
        sb.append("  pause() mIsStarted:");
        sb.append(c1662010tF6.LJI);
        sb.append(" mIsPaused:");
        sb.append(c1662010tF6.LJII);
        c1664120tIV.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb));
        if (c1662010tF6.LJI) {
            c1662010tF6.LIZJ(true, false);
            c1662010tF6.LJIIJ = 0L;
            QmiHandler.removeMessages2(c1662010tF6.LIZ, 10001);
        }
    }

    @Override // X.InterfaceC1662040tF9
    public void vi() {
        int clipCount;
        Boolean boolCheckNextEnabled;
        IHorizonView iHorizonView;
        IHorizonProgressEnable horizonProgressEnable;
        IHorizonProgressEnable horizonProgressEnable2;
        HorizonView progressCallback;
        InterfaceC1660950tDO interfaceC1660950tDO = this.k.LJIIJ;
        if (interfaceC1660950tDO != null && (progressCallback = interfaceC1660950tDO.getProgressCallback()) != null) {
            progressCallback.onPlayCompleted(this.a.getCurrentPosition());
        }
        IHorizonView iHorizonView2 = this.k.LJIIIZ;
        if (iHorizonView2 != null) {
            clipCount = iHorizonView2.getClipCount();
        } else {
            clipCount = 0;
        }
        int i = this.a.c + 1;
        if (clipCount > 1) {
            InterfaceC1660950tDO interfaceC1660950tDO2 = this.k.LJIIJ;
            if (interfaceC1660950tDO2 != null && (horizonProgressEnable2 = interfaceC1660950tDO2.getHorizonProgressEnable()) != null) {
                boolCheckNextEnabled = horizonProgressEnable2.checkNextEnabled();
            } else {
                boolCheckNextEnabled = null;
            }
            if (!Intrinsics.areEqual(boolCheckNextEnabled, Boolean.FALSE)) {
                if (LIZLLL(i, clipCount)) {
                    InterfaceC1660950tDO interfaceC1660950tDO3 = this.k.LJIIJ;
                    if ((interfaceC1660950tDO3 == null || (horizonProgressEnable = interfaceC1660950tDO3.getHorizonProgressEnable()) == null || horizonProgressEnable.checkRepeatEnabled()) && (iHorizonView = this.k.LJIIIZ) != null) {
                        iHorizonView.setCurrentPosition(0, false, 0L);
                        return;
                    }
                    return;
                }
                IHorizonView iHorizonView3 = this.k.LJIIIZ;
                if (iHorizonView3 == null) {
                    return;
                }
                iHorizonView3.setCurrentPosition(i, LIZIZ(), 0L);
            }
        }
    }

    @Override // X.InterfaceC1662040tF9
    public final void resume() {
        C1662010tF6 c1662010tF6 = this.h;
        c1662010tF6.getClass();
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task-");
        sb.append(c1662010tF6.hashCode());
        sb.append("   resume() mIsStarted:");
        sb.append(c1662010tF6.LJI);
        sb.append(" mIsPaused:");
        sb.append(c1662010tF6.LJII);
        sb.append(" mCurrentProgress:");
        sb.append(c1662010tF6.LJIIIIZZ);
        c1664120tIV.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb));
        InterfaceC1662100tFF interfaceC1662100tFF = c1662010tF6.LJFF;
        if (interfaceC1662100tFF != null && !interfaceC1662100tFF.checkTaskEnable()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Task-");
            sb2.append(c1662010tF6.hashCode());
            sb2.append("  resume() checkTaskEnable =false return  ");
            c1664120tIV.LIZJ("ScheduledProgressTask", StringBuilderCache.release(sb2));
            return;
        }
        if (!c1662010tF6.LJI || !c1662010tF6.LJII) {
            return;
        }
        c1662010tF6.LIZJ(false, false);
        QmiHandler.removeMessages2(c1662010tF6.LIZ, 10001);
        Message messageObtain = Message.obtain();
        messageObtain.what = 10001;
        messageObtain.obj = Float.valueOf(c1662010tF6.LJIIIIZZ);
        c1662010tF6.LIZ.sendMessage(messageObtain);
    }

    @Override // X.InterfaceC1662040tF9
    public final void h0(int i) {
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.setPosition(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.onPageScrollStateChanged(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.onPageSelected(i);
        }
    }

    @Override // X.InterfaceC1662040tF9
    public final void stop(boolean z) {
        this.h.LJFF(z);
    }

    @Override // X.InterfaceC1662040tF9
    public final void FE(long j) {
        C1662010tF6 c1662010tF6 = this.h;
        c1662010tF6.LIZIZ = j;
        c1662010tF6.LIZLLL = (c1662010tF6.LIZJ / j) * 100.0f;
    }

    @Override // X.InterfaceC1662040tF9
    public final void zD(long j) {
        C1662010tF6 c1662010tF6 = this.h;
        c1662010tF6.LIZJ = j;
        c1662010tF6.LIZLLL = (j / c1662010tF6.LIZIZ) * 100.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    @Override // X.InterfaceC1662040tF9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bind(com.bytedance.android.horizon.base.model.HorizonModel r6) {
        /*
            r5 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.view.ViewGroup r0 = r5.b
            r4 = 0
            if (r0 == 0) goto Ld
            r0.setVisibility(r4)
        Ld:
            com.bytedance.android.horizon.base.model.HorizonParams r0 = r5.k
            com.bytedance.android.horizon.base.model.HorizonConfig r0 = r0.LIZIZ()
            boolean r0 = r0.LJJI
            if (r0 != 0) goto L39
            com.bytedance.android.horizon.progress.view.RectListProgressBar r0 = r5.f
            r1 = 8
            if (r0 == 0) goto L20
            r0.setVisibility(r1)
        L20:
            android.view.ViewGroup r0 = r5.b
            if (r0 == 0) goto L27
            r0.setVisibility(r1)
        L27:
            X.0tE1 r1 = r5.g
            if (r1 == 0) goto L38
            com.bytedance.android.horizon.base.model.HorizonParams r0 = r5.k
            com.bytedance.android.horizon.api.IHorizonView r0 = r0.LJIIIZ
            if (r0 == 0) goto L35
            int r4 = r0.getClipCount()
        L35:
            r1.show(r4)
        L38:
            return
        L39:
            android.view.ViewGroup r3 = r5.e
            r2 = 0
            if (r3 == 0) goto L92
            com.bytedance.android.horizon.base.model.HorizonParams r0 = r5.k
            com.bytedance.android.horizon.base.model.HorizonConfig r0 = r0.LIZIZ()
            kotlin.jvm.functions.Function2<? super android.view.ViewGroup, ? super com.bytedance.android.horizon.base.model.HorizonParams, ? extends X.0tE1> r1 = r0.LJJIFFI
            int r0 = r3.getChildCount()
            if (r0 > 0) goto L27
            if (r1 == 0) goto L92
            com.bytedance.android.horizon.base.model.HorizonParams r0 = r5.k
            java.lang.Object r1 = r1.invoke(r3, r0)
            X.0tE1 r1 = (X.InterfaceC1661340tE1) r1
            r5.g = r1
            if (r1 == 0) goto L67
            com.bytedance.android.horizon.base.model.HorizonParams r0 = r5.k
            com.bytedance.android.horizon.api.IHorizonView r0 = r0.LJIIIZ
            if (r0 == 0) goto L87
            int r0 = r0.getClipCount()
        L64:
            r1.show(r0)
        L67:
            X.0tE1 r0 = r5.g
            if (r0 == 0) goto L89
            android.view.View r2 = r0.getRealView()
            if (r2 == 0) goto L89
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto L89
            android.view.ViewParent r0 = r2.getParent()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L84
            r3.setVisibility(r4)
        L84:
            r5.d = r2
            goto L27
        L87:
            r0 = 0
            goto L64
        L89:
            r3.addView(r2)
            r3.setVisibility(r4)
            r5.d = r2
            goto L27
        L92:
            com.bytedance.android.horizon.progress.view.RectListProgressBar r0 = r5.f
            r5.g = r0
            if (r0 == 0) goto L9c
            r0.getRealView()
            r2 = r0
        L9c:
            r5.d = r2
            if (r2 == 0) goto L27
            r2.setVisibility(r4)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1662000tF5.bind(com.bytedance.android.horizon.base.model.HorizonModel):void");
    }

    @Override // X.InterfaceC1662040tF9
    public void seek(float f, boolean z) {
        this.h.LIZIZ(f, z);
    }

    public final boolean LIZLLL(int i, int i2) {
        if (i < i2 || this.k.LIZIZ().LJIJI) {
            if (this.k.LIZIZ().LJIJI && i >= 10000) {
                return true;
            }
            return false;
        }
        return true;
    }

    public long LIZ(long j, boolean z) {
        InterfaceC1662160tFL videoModel;
        InterfaceC20076613aD interfaceC20076613aDLIZ;
        Function0<Boolean> function0 = this.a.b;
        if (function0 != null && function0.invoke().booleanValue()) {
            HorizonStruct horizonStructYk1 = this.a.Yk1();
            if (horizonStructYk1 != null && (videoModel = horizonStructYk1.getVideoModel()) != null && (interfaceC20076613aDLIZ = videoModel.LIZ()) != null) {
                return interfaceC20076613aDLIZ.getDuration();
            }
            return 0L;
        }
        return j;
    }

    @Override // X.InterfaceC1662040tF9
    public final void mQ(float f, int i) {
        HorizonView progressCallback;
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.hB(i, f / 100.0f, false, 0L);
        }
        InterfaceC1661340tE1 interfaceC1661340tE12 = this.g;
        if (interfaceC1661340tE12 != null) {
            interfaceC1661340tE12.hB(i, f / 100.0f, false, 0L);
        }
        InterfaceC1660950tDO interfaceC1660950tDO = this.k.LJIIJ;
        if (interfaceC1660950tDO != null && (progressCallback = interfaceC1660950tDO.getProgressCallback()) != null) {
            progressCallback.onProgressChanged(i, f, f, 0L, false, 0L);
        }
    }

    public C1662000tF5(HorizonParams params, C1662050tFA progressTaskCallback) {
        Object objCreateFailure;
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2;
        InterfaceC1660950tDO interfaceC1660950tDO;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressTaskCallback, "progressTaskCallback");
        this.k = params;
        this.l = progressTaskCallback;
        try {
            String name = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strConcat = name.concat(getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment == null || (objCreateFailure = ViewModelProviders.of(fragment, c0brw).get(strConcat, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strConcat, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.progress.ProgressController", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        HorizonItemViewModel horizonItemViewModel = (HorizonItemViewModel) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        if (horizonItemViewModel == null && ((interfaceC1660950tDO = this.k.LJIIJ) == null || (horizonItemViewModel = interfaceC1660950tDO.getHorizonItemViewModel()) == null)) {
            horizonItemViewModel = new HorizonItemViewModel();
        }
        this.a = horizonItemViewModel;
        View rootView = this.k.getRootView();
        if (rootView != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.u2l);
        } else {
            viewGroup = null;
        }
        this.b = viewGroup;
        View rootView2 = this.k.getRootView();
        if (rootView2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.u2n);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View rootView3 = this.k.getRootView();
        if (rootView3 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.fin);
        } else {
            viewGroup2 = null;
        }
        this.e = viewGroup2;
        View rootView4 = this.k.getRootView();
        this.f = rootView4 != null ? (RectListProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.kqc) : null;
        C1662010tF6 c1662010tF6 = new C1662010tF6(this.k.LIZIZ().LJIIJJI);
        InterfaceC1662100tFF callback = this.l;
        Intrinsics.checkNotNullParameter(callback, "callback");
        c1662010tF6.LJFF = callback;
        c1662010tF6.LJIIJJI = new InterfaceC1662110tFG() { // from class: X.0tFD
            @Override // X.InterfaceC1662110tFG
            public final void LIZ() {
                Function0<Unit> loopListener;
                InterfaceC1660950tDO interfaceC1660950tDO2 = this.LIZ.k.LJIIJ;
                if (interfaceC1660950tDO2 != null && (loopListener = interfaceC1660950tDO2.getLoopListener()) != null) {
                    loopListener.invoke();
                }
            }

            @Override // X.InterfaceC1662110tFG
            public final void LIZIZ() {
                Function0<Unit> realLoopListener;
                InterfaceC1660950tDO interfaceC1660950tDO2 = this.LIZ.k.LJIIJ;
                if (interfaceC1660950tDO2 != null && (realLoopListener = interfaceC1660950tDO2.getRealLoopListener()) != null) {
                    realLoopListener.invoke();
                }
            }
        };
        this.h = c1662010tF6;
        horizonItemViewModel.o = new ALambdaS864S0100000_33(this, 39);
        this.j = C1660260tCH.LIZIZ("ProgressController", this.k.LJIILL, null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
        if (interfaceC1661340tE1 != null) {
            interfaceC1661340tE1.onPageScrolled(i, f, i2);
        }
    }

    @Override // X.InterfaceC1662040tF9
    public void lC(float f, float f2, boolean z, long j, int i) {
        float f3;
        HorizonView progressCallback;
        Function0<Boolean> function0;
        Integer num;
        if (LIZJ()) {
            f3 = 100.0f;
        } else {
            f3 = f2;
        }
        if (this.k.LIZIZ().LJJI && (f3 != 100.0f || (num = this.i) == null || num.intValue() != i)) {
            Function0<Boolean> function02 = this.a.i;
            if ((function02 != null && function02.invoke().booleanValue()) || ((function0 = this.a.j) != null && function0.invoke().booleanValue())) {
                if (f3 >= 100.0f) {
                    this.i = Integer.valueOf(i);
                }
                InterfaceC1661340tE1 interfaceC1661340tE1 = this.g;
                if (interfaceC1661340tE1 != null) {
                    interfaceC1661340tE1.hB(i, f3 / 100, true, j);
                }
            } else {
                if (f2 >= 100.0f) {
                    this.i = Integer.valueOf(i);
                }
                InterfaceC1661340tE1 interfaceC1661340tE12 = this.g;
                if (interfaceC1661340tE12 != null) {
                    interfaceC1661340tE12.hB(i, f2 / 100.0f, false, 0L);
                }
            }
            Integer num2 = this.i;
            if (num2 == null || num2.intValue() != i) {
                this.i = null;
            }
        }
        long j2 = this.h.LIZIZ;
        InterfaceC1660950tDO interfaceC1660950tDO = this.k.LJIIJ;
        if (interfaceC1660950tDO != null && (progressCallback = interfaceC1660950tDO.getProgressCallback()) != null) {
            progressCallback.onProgressChanged(i, f, f3, j, z, j2);
        }
    }

    @Override // X.InterfaceC1662040tF9
    public void vu(boolean z, long j, boolean z2, boolean z3, boolean z4, float f) {
        this.h.LJ(z, f, z3, z4, LIZ(j, z2));
    }
}
