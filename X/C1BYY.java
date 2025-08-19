package X;

import Y.AObjectS182S0100000_46;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.SystemClock;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.homepage.bubble.popview.HomePagePinTopTrigger;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI;
import com.ss.android.ugc.aweme.homepage.edit.pintop.ui.PinTopNormalSnackBar;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYY extends SimpleCustomPopViewTask implements InterfaceC2211041BYt, InterfaceC2210971BYm, InterfaceC2210961BYl {
    public AbsPinTopUI a;
    public boolean b;
    public DuxPopover c;
    public boolean d;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC2211041BYt
    public final void W4() {
        LIZIZ(PinTopDismissReason.DISMISS_ELSE);
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
        super.dismiss();
        W4();
    }

    @Override // X.InterfaceC2210961BYl
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        AbsPinTopUI absPinTopUI = this.a;
        if (absPinTopUI != null) {
            absPinTopUI.LIZJ(newConfig);
        }
    }

    @Override // X.InterfaceC2210971BYm
    public final void LIZIZ(PinTopDismissReason dismissReason) {
        AbsPinTopUI absPinTopUI;
        AbsPinTopUI absPinTopUI2;
        DuxPopover duxPopover;
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        if (this.d && (duxPopover = this.c) != null && duxPopover.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        if (this.b && (absPinTopUI = this.a) != null && absPinTopUI.LIZIZ() && (absPinTopUI2 = this.a) != null) {
            absPinTopUI2.LIZ(dismissReason);
        }
    }

    public final void LJFF(C856600XcF c856600XcF, InterfaceC2210981BYn interfaceC2210981BYn) {
        c856600XcF.LIZIZ();
        this.a = null;
        interfaceC2210981BYn.onFinish();
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(final C112J context, final C856600XcF wrapper) {
        AbstractC2210941BYj abstractC2210941BYj;
        final AbsPinTopUI c1223760hqF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        HomePagePinTopTrigger homePagePinTopTrigger = HomePagePinTopTrigger.LIZ;
        homePagePinTopTrigger.getClass();
        final C1BYW c1byw = (C1BYW) PopViewManager.LIZLLL(C0LNW.LIZ(homePagePinTopTrigger));
        if (c1byw == null) {
            wrapper.LIZJ();
            return;
        }
        c1byw.LIZLLL.onStart();
        c1byw.LIZ.LLF(this);
        c1byw.LIZ.LJJZZIII(this);
        Context context2 = context.LIZ;
        if (!(context2 instanceof FragmentActivity)) {
            LJFF(wrapper, c1byw.LIZLLL);
            return;
        }
        Object extra = c1byw.LJFF.getExtra("pin_top_ui_config");
        if (extra instanceof AbstractC2210941BYj) {
            abstractC2210941BYj = (AbstractC2210941BYj) extra;
        } else {
            abstractC2210941BYj = null;
        }
        FragmentActivity context3 = (FragmentActivity) context2;
        C1BYN.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context3, "context");
        if (abstractC2210941BYj instanceof C1BYS) {
            c1223760hqF = new PinTopNormalSnackBar(context3, (C1BYS) abstractC2210941BYj);
        } else if (abstractC2210941BYj instanceof C1BYR) {
            c1223760hqF = new C1223720hqB(context3, (C1BYR) abstractC2210941BYj);
        } else if (abstractC2210941BYj instanceof C1BYQ) {
            c1223760hqF = new C1223760hqF(context3, (C1BYQ) abstractC2210941BYj);
        } else {
            if (abstractC2210941BYj instanceof C1BYP) {
                c1223760hqF = new AbsPinTopUI(context3, (C1BYP) abstractC2210941BYj) { // from class: X.16ct
                    public final FragmentActivity LIZLLL;
                    public final DuxBasicPanel LJ;
                    public C0BNN LJFF;

                    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
                    public final boolean LIZIZ() {
                        Dialog dialog = this.LJ.getDialog();
                        if (dialog != null) {
                            return dialog.isShowing();
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
                    public final void LIZLLL() {
                        if (LIZIZ()) {
                            return;
                        }
                        C0BNN c0bnn = this.LJFF;
                        if (c0bnn != null) {
                            c0bnn.cancel();
                        }
                        C0BNN c0bnn2 = this.LJFF;
                        if (c0bnn2 != null) {
                            CallbackContextCarrier.captureAndSet(c0bnn2);
                            c0bnn2.start();
                        }
                        this.LJ.show(this.LIZLLL.getSupportFragmentManager(), "");
                        Iterator<T> it = this.LIZIZ.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1223740hqD) it.next()).onShow();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.edit.pintop.ui.AbsPinTopUI
                    public final void LIZ(PinTopDismissReason reason) {
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        if (!LIZIZ()) {
                            return;
                        }
                        this.LJ.dismiss();
                        C0BNN c0bnn = this.LJFF;
                        if (c0bnn != null) {
                            c0bnn.cancel();
                        }
                        this.LJFF = null;
                        Iterator<T> it = this.LIZIZ.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1223740hqD) it.next()).LJFF(reason);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:40:0x0197  */
                    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.CharSequence] */
                    /* JADX WARN: Type inference failed for: r14v2, types: [X.0BNN] */
                    {
                        /*
                            Method dump skipped, instructions count: 413
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C20857616ct.<init>(androidx.fragment.app.FragmentActivity, X.1BYP):void");
                    }
                };
            }
            LJFF(wrapper, c1byw.LIZLLL);
        }
        if (c1223760hqF != null) {
            final InterfaceC983050ba0 interfaceC983050ba0 = c1byw.LJFF;
            InterfaceC1223740hqD interfaceC1223740hqD = c1byw.LIZJ;
            if (interfaceC1223740hqD != null) {
                c1223760hqF.LIZIZ.add(interfaceC1223740hqD);
            }
            c1223760hqF.LIZIZ.add(new InterfaceC1223740hqD(c1223760hqF, interfaceC983050ba0, c1byw, this, context, c1byw, wrapper) { // from class: X.1BYX
                public final AObjectS182S0100000_46 a;
                public final /* synthetic */ InterfaceC983050ba0 b;
                public final /* synthetic */ C1BYW c;
                public final /* synthetic */ C1BYY d;
                public final /* synthetic */ C112J e;
                public final /* synthetic */ C1BYW f;
                public final /* synthetic */ C856600XcF g;

                @Override // X.InterfaceC1223740hqD
                public final void onShow() {
                    String str;
                    InterfaceC983050ba0 interfaceC983050ba02 = this.b;
                    String strLIZ = interfaceC983050ba02.LIZ();
                    String strLIZ2 = this.b.LIZ();
                    C1BYW c1byw2 = this.c;
                    Map<String, Object> map = c1byw2.LJ;
                    Object extra2 = c1byw2.LJFF.getExtra("modified_by");
                    if (extra2 instanceof String) {
                        str = (String) extra2;
                    } else {
                        str = null;
                    }
                    interfaceC983050ba02.LJI(new C1009540cGj(strLIZ, 0, strLIZ2, str, map, 1));
                    this.d.b = true;
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.observe(this.e.LIZIZ, this.a, false);
                    InterfaceC2210901BYf interfaceC2210901BYf = this.c.LIZIZ;
                    if (interfaceC2210901BYf != null) {
                        interfaceC2210901BYf.LIZ();
                    }
                }

                @Override // X.InterfaceC1223740hqD
                public final void LJFF(PinTopDismissReason reason) {
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    this.d.b = false;
                    Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                    C03HC.LIZ().LIZIZ.removeObserver(this.a);
                    InterfaceC2210901BYf interfaceC2210901BYf = this.c.LIZIZ;
                    if (interfaceC2210901BYf != null) {
                        interfaceC2210901BYf.LIZIZ(reason);
                    }
                    if (C1A9U.LIZ[reason.ordinal()] == 1) {
                        final C1BYY c1byy = this.d;
                        final C1BYW c1byw2 = this.f;
                        final C112J c112j = this.e;
                        final C856600XcF c856600XcF = this.g;
                        c1byy.getClass();
                        InterfaceC983050ba0 interfaceC983050ba02 = c1byw2.LJFF;
                        String strLIZ = interfaceC983050ba02.LIZ();
                        String strLIZ2 = c1byw2.LJFF.LIZ();
                        Map<String, Object> map = c1byw2.LJ;
                        Object extra2 = c1byw2.LJFF.getExtra("modified_by");
                        if (extra2 instanceof String) {
                            str3 = (String) extra2;
                        } else {
                            str3 = null;
                        }
                        PinTopFailedReason pinTopFailedReasonLJ = interfaceC983050ba02.LJ(new C1009540cGj(strLIZ, 0, strLIZ2, str3, map, 1));
                        if (pinTopFailedReasonLJ == PinTopFailedReason.SUCCESS) {
                            InterfaceC2210901BYf interfaceC2210901BYf2 = c1byw2.LIZIZ;
                            if (interfaceC2210901BYf2 != null) {
                                interfaceC2210901BYf2.onSuccess();
                            }
                            c1byw2.LJFF.LIZIZ();
                            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.1BYa
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str5;
                                    DuxPopover duxPopoverLIZ;
                                    final C1BYY c1byy2 = c1byy;
                                    final C1BYW c1byw3 = c1byw2;
                                    C112J c112j2 = c112j;
                                    final C856600XcF c856600XcF2 = c856600XcF;
                                    c1byy2.getClass();
                                    if (C1BP6.LIZIZ.LJFF()) {
                                        str5 = "调整成功，长按可再次排序";
                                    } else {
                                        str5 = "调整成功";
                                    }
                                    C1022180cb7 c1022180cb7 = new C1022180cb7(c1byw3.LJFF.LIZJ(), str5, 5);
                                    c1022180cb7.LIZLLL = false;
                                    String str6 = c1022180cb7.LIZ;
                                    Intrinsics.checkNotNullParameter(str6, "<set-?>");
                                    c1022180cb7.LJFF = str6;
                                    c1022180cb7.LIZ(c1byw3.LJFF.getComponentId());
                                    final C1FBX c1fbx = new C1FBX(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1BYZ
                                        @Override // X.InterfaceC1005100c9Z
                                        public final void LIZ() {
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onDismiss() {
                                            InterfaceC2210901BYf interfaceC2210901BYf3 = c1byw3.LIZIZ;
                                            if (interfaceC2210901BYf3 != null) {
                                                interfaceC2210901BYf3.LIZJ();
                                            }
                                            C1BYY c1byy3 = c1byy2;
                                            c1byy3.d = false;
                                            c1byy3.LJFF(c856600XcF2, c1byw3.LIZLLL);
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onShow() {
                                            InterfaceC2210901BYf interfaceC2210901BYf3 = c1byw3.LIZIZ;
                                            if (interfaceC2210901BYf3 != null) {
                                                interfaceC2210901BYf3.LIZLLL();
                                            }
                                            c1byy2.d = true;
                                            C16W2.LIZIZ(0, 0, c1byw3.LJFF.LIZ(), c1byw3.LJFF.getComponentId(), "success");
                                            C1013750cNW.LIZ(c1byw3.LJFF.LIZ(), c1byw3.LJFF.LIZ(), c1byw3.LJFF.getComponentId(), c1byw3.LJ);
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onFail(String failMessage) {
                                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                            InterfaceC2210901BYf interfaceC2210901BYf3 = c1byw3.LIZIZ;
                                            if (interfaceC2210901BYf3 != null) {
                                                interfaceC2210901BYf3.LIZJ();
                                            }
                                            c1byy2.d = false;
                                            String strLIZ3 = c1byw3.LJFF.LIZ();
                                            String componentId = c1byw3.LJFF.getComponentId();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("successBubble show failed: ");
                                            sb.append(failMessage);
                                            C16W2.LIZIZ(4, 301, strLIZ3, componentId, StringBuilderCache.release(sb));
                                            c1byy2.LJFF(c856600XcF2, c1byw3.LIZLLL);
                                        }
                                    }, null);
                                    InterfaceC1005100c9Z interfaceC1005100c9Z = new InterfaceC1005100c9Z() { // from class: X.1FBY
                                        public long LIZ;

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void LIZ() {
                                            InterfaceC1005100c9Z interfaceC1005100c9Z2 = c1fbx.LIZIZ;
                                            if (interfaceC1005100c9Z2 != null) {
                                                interfaceC1005100c9Z2.LIZ();
                                            }
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onShow() {
                                            this.LIZ = SystemClock.elapsedRealtime();
                                            InterfaceC1005100c9Z interfaceC1005100c9Z2 = c1fbx.LIZIZ;
                                            if (interfaceC1005100c9Z2 != null) {
                                                interfaceC1005100c9Z2.onShow();
                                            }
                                            C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
                                            C1BYY bubble = c1byy2;
                                            c2266561Dgp.getClass();
                                            Intrinsics.checkNotNullParameter(bubble, "bubble");
                                            ((ArrayList) C2266561Dgp.LIZJ).add(bubble);
                                            InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                                            AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
                                            String str7 = abstractC1022410cbU.LIZ;
                                            String str8 = abstractC1022410cbU.LJFF;
                                            String strLIZ3 = HomepageGuideComponentMobHelper.LIZ(abstractC1022410cbU);
                                            AbstractC1022410cbU abstractC1022410cbU2 = c1fbx.LIZ;
                                            HomepageGuideComponentMobHelper.LIZJ(str7, str8, strLIZ3, abstractC1022410cbU2.LIZIZ, abstractC1022410cbU2.LJIIL, abstractC1022410cbU2.LJIILJJIL, abstractC1022410cbU2.LJIILIIL);
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onDismiss() {
                                            String str7;
                                            C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
                                            C1BYY c1byy3 = c1byy2;
                                            c2266561Dgp.getClass();
                                            if (c1byy3 != null) {
                                                ((ArrayList) C2266561Dgp.LIZJ).remove(c1byy3);
                                            }
                                            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZ;
                                            C1FBX c1fbx2 = c1fbx;
                                            if (jElapsedRealtime > c1fbx2.LIZ.LIZJ * 1000) {
                                                str7 = "dismiss";
                                            } else {
                                                str7 = "else";
                                            }
                                            InterfaceC1005100c9Z interfaceC1005100c9Z2 = c1fbx2.LIZIZ;
                                            if (interfaceC1005100c9Z2 != null) {
                                                interfaceC1005100c9Z2.onDismiss();
                                            }
                                            InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                                            AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
                                            HomepageGuideComponentMobHelper.LIZIZ(jElapsedRealtime, abstractC1022410cbU.LIZ, abstractC1022410cbU.LJFF, HomepageGuideComponentMobHelper.LIZ(abstractC1022410cbU), c1fbx.LIZ.LIZIZ, str7);
                                        }

                                        @Override // X.InterfaceC1005100c9Z
                                        public final void onFail(String failMessage) {
                                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                                            InterfaceC1005100c9Z interfaceC1005100c9Z2 = c1fbx.LIZIZ;
                                            if (interfaceC1005100c9Z2 != null) {
                                                interfaceC1005100c9Z2.onFail(failMessage);
                                            }
                                        }
                                    };
                                    C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
                                    String strLIZJ = c1byw3.LJFF.LIZJ();
                                    AbstractC1022410cbU abstractC1022410cbU = c1fbx.LIZ;
                                    c2266561Dgp.getClass();
                                    C2301211Evc c2301211EvcLJIIIIZZ = C2266561Dgp.LJIIIIZZ(c112j2, strLIZJ, abstractC1022410cbU, interfaceC1005100c9Z, null);
                                    if (c2301211EvcLJIIIIZZ == null) {
                                        c1byy2.LJFF(c856600XcF2, c1byw3.LIZLLL);
                                        return;
                                    }
                                    C19277110Na c19277110Na = C19277110Na.LIZ;
                                    Context context4 = c112j2.LIZ;
                                    c19277110Na.getClass();
                                    View viewLIZ = C19277110Na.LIZ(context4, c1022180cb7);
                                    if (viewLIZ != null && (duxPopoverLIZ = C2266561Dgp.LIZ(c112j2.LIZ, c1byw3.LJFF.LIZJ(), c1022180cb7.LIZJ, c1022180cb7.LIZLLL, viewLIZ, interfaceC1005100c9Z, null, null, true, false, false, false, false)) != null) {
                                        c1byy2.c = duxPopoverLIZ;
                                        View view = c2301211EvcLJIIIIZZ.LIZ;
                                        if (view == null) {
                                            c1byy2.LJFF(c856600XcF2, c1byw3.LIZLLL);
                                            return;
                                        }
                                        int iDp2px = DuxUnitExtensionKt.dp2px(c2301211EvcLJIIIIZZ.LIZLLL);
                                        DuxPopover duxPopover = c1byy2.c;
                                        if (duxPopover == null) {
                                            return;
                                        }
                                        C23597096i.LIZ(duxPopover, c112j2.LIZ, view, c2301211EvcLJIIIIZZ.LIZJ, iDp2px);
                                        return;
                                    }
                                    interfaceC1005100c9Z.onFail(FailType.BUBBLE_CREATE_FAIL.getMessage());
                                }
                            });
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c112j.LIZ, "调整失败!", 1));
                        InterfaceC2210901BYf interfaceC2210901BYf3 = c1byw2.LIZIZ;
                        if (interfaceC2210901BYf3 != null) {
                            interfaceC2210901BYf3.LJ(pinTopFailedReasonLJ, null);
                        }
                        InterfaceC983050ba0 interfaceC983050ba03 = c1byw2.LJFF;
                        String strLIZ3 = interfaceC983050ba03.LIZ();
                        String strLIZ4 = c1byw2.LJFF.LIZ();
                        Map<String, Object> map2 = c1byw2.LJ;
                        Object extra3 = c1byw2.LJFF.getExtra("modified_by");
                        if (extra3 instanceof String) {
                            str4 = (String) extra3;
                        } else {
                            str4 = null;
                        }
                        interfaceC983050ba03.LJFF(new C1009540cGj(strLIZ3, 0, strLIZ4, str4, map2, 1), PinTopDismissReason.CLOSE);
                        c1byy.LJFF(c856600XcF, c1byw2.LIZLLL);
                        return;
                    }
                    InterfaceC2210901BYf interfaceC2210901BYf4 = this.c.LIZIZ;
                    if (interfaceC2210901BYf4 != null) {
                        str = null;
                        interfaceC2210901BYf4.LJ(PinTopFailedReason.USER_NOT_CLICK_GUIDE_BUBBLE, null);
                    } else {
                        str = null;
                    }
                    InterfaceC983050ba0 interfaceC983050ba04 = this.b;
                    String strLIZ5 = interfaceC983050ba04.LIZ();
                    String strLIZ6 = this.b.LIZ();
                    C1BYW c1byw3 = this.c;
                    Map<String, Object> map3 = c1byw3.LJ;
                    Object extra4 = c1byw3.LJFF.getExtra("modified_by");
                    if (extra4 instanceof String) {
                        str2 = (String) extra4;
                    } else {
                        str2 = str;
                    }
                    interfaceC983050ba04.LJFF(new C1009540cGj(strLIZ5, 0, strLIZ6, str2, map3, 1), reason);
                    this.d.LJFF(this.g, this.c.LIZLLL);
                }

                {
                    this.b = interfaceC983050ba0;
                    this.c = c1byw;
                    this.d = this;
                    this.e = context;
                    this.f = c1byw;
                    this.g = wrapper;
                    this.a = new AObjectS182S0100000_46(c1223760hqF, 244);
                }
            });
            this.a = c1223760hqF;
            c1223760hqF.LIZLLL();
            return;
        }
        LJFF(wrapper, c1byw.LIZLLL);
    }
}
