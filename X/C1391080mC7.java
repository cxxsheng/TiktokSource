package X;

import Y.AObjectS289S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IntensityChangeState;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.view.RefactoredCKBeautyListView$updateCategoryList$3;
import com.ss.android.ugc.aweme.top.view.impl.CKBeautySeekBar;
import com.ss.android.ugc.aweme.top.view.impl.CenterLayoutManager;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import t.TimonTransmit;

/* renamed from: X.0mC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391080mC7 implements C0RFM {
    public ViewGroup LIZ;
    public final InterfaceC1391250mCO LIZIZ;
    public final C1391150mCE LIZJ;
    public final C1391070mC6 LIZLLL;
    public ViewGroup LJ;
    public FrameLayout LJFF;
    public C05E9 LJI;
    public C1391210mCK LJII;
    public C1391120mCB LJIIIIZZ;
    public C1390980mBx LJIIIZ;
    public C1391310mCU LJIIJ;
    public AbstractC1391430mCg LJIIJJI;
    public C1391680mD5 LJIIL;
    public C1391640mD1 LJIILIIL;
    public C1391640mD1 LJIILJJIL;
    public C1391640mD1 LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;

    @Override // X.InterfaceC691060Qwv
    public final void LIZJ() {
    }

    @Override // X.InterfaceC691060Qwv
    public final C1391640mD1 LIZIZ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC691060Qwv
    public final C1391680mD5 getCurrentTab() {
        return this.LJIIL;
    }

    @Override // X.C0RFM
    public final void hide() {
        if (this.LJII == null) {
            return;
        }
        this.LJIILLIIL = false;
        C1391310mCU c1391310mCU = this.LJIIJ;
        if (c1391310mCU != null) {
            c1391310mCU.LJFF();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x014a, code lost:
    
        r2 = r4.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014c, code lost:
    
        if (r2 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x014e, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0152, code lost:
    
        r2 = r2.getTabAt(((java.lang.Number) r1.getSecond()).intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0160, code lost:
    
        if (r2 == null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0162, code lost:
    
        r0 = r4.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0164, code lost:
    
        if (r0 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0166, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0169, code lost:
    
        r5.selectTab(r2);
        r4.LIZJ.LIZ((X.C1391680mD5) r1.getFirst());
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x017e, code lost:
    
        r5 = r0;
     */
    @Override // X.C0RFM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1391080mC7.show():void");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0mC5] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0mC9] */
    @Override // X.C0RFM
    public final void LIZ() throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RecyclerView.Adapter adapterLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ.getContext()), R.layout.__res_0x7f0d0314, this.LIZ, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJ = viewGroup;
        FrameLayout frameLayout = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.whg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.LJ;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup2 = null;
        }
        C05E9 c05e9 = new C05E9(viewGroup2, this.LIZLLL.LIZIZ);
        c05e9.LIZIZ();
        this.LJI = c05e9;
        ViewGroup viewGroup3 = this.LJ;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup3 = null;
        }
        final C1391120mCB c1391120mCB = new C1391120mCB(viewGroup3, this.LIZJ, new C1391360mCZ(this));
        if (c1391120mCB.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391120mCB.LIZ, R.id.xof);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            c1391120mCB.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391120mCB.LIZ, R.id.dii);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            c1391120mCB.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391120mCB.LIZ, R.id.v43);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            c1391120mCB.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391120mCB.LIZ, R.id.av__res_0x7f0a0a11);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            c1391120mCB.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391120mCB.LIZ, R.id._1xd_res_0x7f0ab570);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            c1391120mCB.LJII = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391120mCB.LIZ, R.id.wn6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            c1391120mCB.LJIIIIZZ = (StyleTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View view = c1391120mCB.LJFF;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mCM
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view2) {
                    View view3 = c1391120mCB.LJFF;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                        view3 = null;
                    }
                    if (!Intrinsics.areEqual(view3.getTag(), Boolean.FALSE)) {
                        c1391120mCB.LIZJ.LIZLLL();
                    }
                }
            });
            View view2 = c1391120mCB.LJI;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backView");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mCR
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view3) {
                    c1391120mCB.LIZJ.LIZIZ();
                }
            });
        }
        this.LJIIIIZZ = c1391120mCB;
        ViewGroup viewGroup4 = this.LJ;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup4 = null;
        }
        C1390980mBx c1390980mBx = new C1390980mBx(viewGroup4, this.LIZJ, new InterfaceC1390750mBa() { // from class: X.0mC5
            @Override // X.InterfaceC1390750mBa
            public final void LIZIZ(C1391640mD1 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.LIZLLL.LIZLLL.LIZIZ(data);
            }

            @Override // X.InterfaceC1390750mBa
            public final void LIZJ(C1391680mD5 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC1390750mBa
            public final void LIZ(C1391640mD1 data) {
                Intrinsics.checkNotNullParameter(data, "data");
                C1391080mC7 c1391080mC7 = this.LIZ;
                c1391080mC7.getClass();
                if (!data.LJ.LIZLLL) {
                    if (c1391080mC7.LIZJ.LJI) {
                        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                        Context context = c1391080mC7.LIZ.getContext();
                        c1773190w8Q.getClass();
                        C1773190w8Q.LIZ(R.string.__res_0x7f1113d9, 0, context).LIZ();
                        return;
                    }
                    C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
                    Context context2 = c1391080mC7.LIZ.getContext();
                    c1773190w8Q2.getClass();
                    C1773190w8Q.LIZ(R.string.__res_0x7f1113d8, 0, context2).LIZ();
                    return;
                }
                if (data.LJIILL()) {
                    if (data.LJ.LIZ) {
                        return;
                    }
                    if (c1391080mC7.LIZJ.LIZ.LJ) {
                        C1773190w8Q c1773190w8Q3 = CukaieToast.LJ;
                        Context context3 = c1391080mC7.LIZ.getContext();
                        c1773190w8Q3.getClass();
                        C1773190w8Q.LIZ(R.string.__res_0x7f1113da, 0, context3).LIZ();
                    }
                }
                c1391080mC7.LJIILL = data;
                c1391080mC7.LIZLLL.LIZLLL.LIZ(data);
            }
        });
        if (c1390980mBx.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390980mBx.LIZ, R.id.wmz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            c1390980mBx.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390980mBx.LIZ, R.id.wq4);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            c1390980mBx.LJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390980mBx.LIZ, R.id.wmn);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
            c1390980mBx.LJI = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390980mBx.LIZ, R.id.wq5);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            c1390980mBx.LJFF = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
            RecyclerView recyclerView = c1390980mBx.LJ;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                recyclerView = null;
            }
            if (c1390980mBx.LIZIZ.LJI) {
                adapterLIZIZ = (RecyclerView.Adapter) c1390980mBx.LJIIJJI.getValue();
            } else {
                adapterLIZIZ = c1390980mBx.LIZIZ();
            }
            recyclerView.setAdapter(adapterLIZIZ);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.setLayoutManager(new CenterLayoutManager(context));
            recyclerView.addItemDecoration(new C2250108ky(c1390980mBx.LIZ() / 2, c1390980mBx.LIZ()));
            RecyclerView recyclerView2 = c1390980mBx.LJFF;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter((RecyclerView.Adapter) c1390980mBx.LJIIIZ.getValue());
            Context context2 = recyclerView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            recyclerView2.setLayoutManager(new CenterLayoutManager(context2));
            recyclerView2.addItemDecoration(new C2250108ky(c1390980mBx.LIZ() / 2, c1390980mBx.LIZ()));
            RecyclerView recyclerView3 = c1390980mBx.LJI;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setAdapter((RecyclerView.Adapter) c1390980mBx.LJIIJ.getValue());
            Context context3 = recyclerView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            recyclerView3.setLayoutManager(new CenterLayoutManager(context3));
            recyclerView3.addItemDecoration(new C2250108ky(c1390980mBx.LIZ() / 2, c1390980mBx.LIZ()));
            View view3 = c1390980mBx.LIZLLL;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listContainer");
                view3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new View.OnClickListener() { // from class: X.04hV
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, ViewOnClickListenerC1209404hV.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1209404hV viewOnClickListenerC1209404hV, View view4) {
                    String simpleName;
                    viewOnClickListenerC1209404hV.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1209404hV.toString());
                            sb.append(',');
                            if (view4 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.v.RefactoredCKBeautyListView$initListener$1", "com_ss_android_ugc_aweme_refactor_view_RefactoredCKBeautyListView$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.LJIIIZ = c1390980mBx;
        ViewGroup viewGroup5 = this.LJ;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup5 = null;
        }
        final C1391210mCK c1391210mCK = new C1391210mCK(viewGroup5, this.LIZJ, new InterfaceC1391330mCW() { // from class: X.0mC9
            @Override // X.InterfaceC1391330mCW
            public final void LIZJ(boolean z) {
                this.LIZ.LIZLLL.LJ.LIZJ(z);
            }

            @Override // X.InterfaceC1391330mCW
            public final void LIZIZ(int i, IntensityChangeState changeState) {
                Intrinsics.checkNotNullParameter(changeState, "changeState");
                C1391640mD1 c1391640mD1 = this.LIZ.LJIILJJIL;
                if (c1391640mD1 != null) {
                    LIZ(c1391640mD1, i, changeState);
                }
            }

            @Override // X.InterfaceC1391330mCW
            public final void LIZ(C1391640mD1 data, int i, IntensityChangeState changeState) {
                List list;
                C1391680mD5 c1391680mD5;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(changeState, "changeState");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeItemIntensity: ");
                sb.append(data.LIZ.getName());
                sb.append(' ');
                sb.append(i);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                if (changeState == IntensityChangeState.CHANGE_START) {
                    C1391080mC7 c1391080mC7 = this.LIZ;
                    c1391080mC7.LJIIZILJ = true;
                    if (c1391080mC7.LIZJ.LJI && data.LJIIZILJ() && (list = (List) this.LIZ.LIZIZ.LIZIZ().getValue()) != null && (c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && C1391630mD0.LJII(c1391680mD5)) {
                        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                        Context context4 = this.LIZ.LIZ.getContext();
                        c1773190w8Q.getClass();
                        C1773190w8Q.LIZ(R.string.__res_0x7f1113d0, 0, context4).LIZ();
                    }
                } else if (changeState == IntensityChangeState.CHANGE_FINISH) {
                    this.LIZ.LJIIZILJ = false;
                }
                if (i == data.LJ.LJII.LIZIZ && changeState != IntensityChangeState.CHANGE_FINISH) {
                    return;
                }
                this.LIZ.LIZLLL.LJ.LIZ(data, i, changeState);
            }
        });
        if (c1391210mCK.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391210mCK.LIZ, R.id.whh);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
            c1391210mCK.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391210mCK.LIZ, R.id.tbd);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
            CKBeautySeekBar cKBeautySeekBar = (CKBeautySeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
            c1391210mCK.LJ = cKBeautySeekBar;
            if (cKBeautySeekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar = null;
            }
            View view4 = c1391210mCK.LIZLLL;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view4 = null;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view4.getContext(), c1391210mCK.LIZIZ.LIZJ.LIZJ);
            View view5 = c1391210mCK.LIZLLL;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view5 = null;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view5.getContext(), c1391210mCK.LIZIZ.LIZJ.LIZIZ);
            View view6 = c1391210mCK.LIZLLL;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view6 = null;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view6.getContext(), c1391210mCK.LIZIZ.LIZJ.LIZ);
            cKBeautySeekBar.s = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            cKBeautySeekBar.f13632t = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            cKBeautySeekBar.v = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
            cKBeautySeekBar.LIZJ(false);
            CKBeautySeekBar cKBeautySeekBar2 = c1391210mCK.LJ;
            if (cKBeautySeekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar2 = null;
            }
            cKBeautySeekBar2.setDefaultCircleConfig(c1391210mCK.LIZIZ.LIZJ.LIZLLL);
            CKBeautySeekBar cKBeautySeekBar3 = c1391210mCK.LJ;
            if (cKBeautySeekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar3 = null;
            }
            cKBeautySeekBar3.setSuggestCircleColor(c1391210mCK.LIZIZ.LIZJ.LJ);
            CKBeautySeekBar cKBeautySeekBar4 = c1391210mCK.LJ;
            if (cKBeautySeekBar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar4 = null;
            }
            View view7 = c1391210mCK.LIZLLL;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view7 = null;
            }
            Context context4 = view7.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            cKBeautySeekBar4.setBarHeight(UIUtils.dip2Px(context4, c1391210mCK.LIZIZ.LIZJ.LJFF));
            CKBeautySeekBar cKBeautySeekBar5 = c1391210mCK.LJ;
            if (cKBeautySeekBar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar5 = null;
            }
            View view8 = c1391210mCK.LIZLLL;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view8 = null;
            }
            Context context5 = view8.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            cKBeautySeekBar5.setTextSize(UIUtils.dip2Px(context5, c1391210mCK.LIZIZ.LIZJ.LJII));
            CKBeautySeekBar cKBeautySeekBar6 = c1391210mCK.LJ;
            if (cKBeautySeekBar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar6 = null;
            }
            View view9 = c1391210mCK.LIZLLL;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view9 = null;
            }
            Context context6 = view9.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            cKBeautySeekBar6.setBarPadding(UIUtils.dip2Px(context6, c1391210mCK.LIZIZ.LIZJ.LJI));
            CKBeautySeekBar cKBeautySeekBar7 = c1391210mCK.LJ;
            if (cKBeautySeekBar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar7 = null;
            }
            View view10 = c1391210mCK.LIZLLL;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view10 = null;
            }
            Context context7 = view10.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            cKBeautySeekBar7.setLocationYOffset(UIUtils.dip2Px(context7, c1391210mCK.LIZIZ.LIZJ.LJIIJJI));
            CKBeautySeekBar cKBeautySeekBar8 = c1391210mCK.LJ;
            if (cKBeautySeekBar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar8 = null;
            }
            ViewGroup.LayoutParams layoutParams = cKBeautySeekBar8.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    View view11 = c1391210mCK.LIZLLL;
                    if (view11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        view11 = null;
                    }
                    Context context8 = view11.getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(context8, c1391210mCK.LIZIZ.LIZJ.LJIIJ);
                }
            } else {
                marginLayoutParams = null;
            }
            CKBeautySeekBar cKBeautySeekBar9 = c1391210mCK.LJ;
            if (cKBeautySeekBar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar9 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cKBeautySeekBar9, marginLayoutParams);
            CKBeautySeekBar cKBeautySeekBar10 = c1391210mCK.LJ;
            if (cKBeautySeekBar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar10 = null;
            }
            cKBeautySeekBar10.setContentDescription("强度滑杆");
            CKBeautySeekBar cKBeautySeekBar11 = c1391210mCK.LJ;
            if (cKBeautySeekBar11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar11 = null;
            }
            cKBeautySeekBar11.setOnLevelChangeListener(new InterfaceC1390690mBU() { // from class: X.0mCP
                @Override // X.InterfaceC1390690mBU
                public final void LIZIZ(boolean z) {
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZJ() {
                    c1391210mCK.LIZJ.LIZIZ(-1, IntensityChangeState.CHANGE_START);
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZ(int i) {
                    c1391210mCK.LIZJ.LIZIZ(i, IntensityChangeState.CHANGE_FINISH);
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZLLL(int i, boolean z) {
                    c1391210mCK.LIZJ.LIZIZ(i, IntensityChangeState.CHANGE_ING);
                }
            });
        }
        this.LJII = c1391210mCK;
        if (!this.LIZJ.LIZLLL.LIZ) {
            C05E9 c05e92 = this.LJI;
            if (c05e92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionView");
                c05e92 = null;
            }
            c05e92.LIZ();
        }
        if (this.LIZJ.LIZLLL.LIZIZ) {
            ViewGroup viewGroup6 = this.LJ;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup6 = null;
            }
            this.LJIIJ = new C1391310mCU(viewGroup6, this.LIZLLL.LIZ);
        }
        ViewGroup viewGroup7 = this.LJ;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup7 = null;
        }
        Context context9 = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
        viewGroup7.setPadding(0, (int) UIUtils.dip2Px(context9, this.LIZJ.LIZLLL.LIZLLL), 0, 0);
        FrameLayout frameLayout2 = this.LJFF;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBottom");
            frameLayout2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        Context context10 = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
        marginLayoutParams2.height = (int) UIUtils.dip2Px(context10, this.LIZJ.LIZLLL.LIZJ);
        FrameLayout frameLayout3 = this.LJFF;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootBottom");
        } else {
            frameLayout = frameLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
        this.LJIJ = true;
    }

    @Override // X.C0RFM
    public final void setContainer(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.LIZ = viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(boolean z) {
        boolean z2;
        if (Intrinsics.areEqual(this.LJIIJJI, C1391490mCm.LIZ) && z) {
            C1391120mCB c1391120mCB = this.LJIIIIZZ;
            if (c1391120mCB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabView");
                c1391120mCB = null;
            }
            C698370RKu c698370RKu = (C698370RKu) this.LIZIZ.LIZ().getValue();
            if (c698370RKu != null) {
                z2 = c698370RKu.LIZ;
            } else {
                z2 = true;
            }
            c1391120mCB.LIZ(z2);
        }
    }

    public final void LJI(C1391640mD1 data) {
        C1392110mDm c1392110mDm;
        C1391210mCK c1391210mCK = this.LJII;
        if (c1391210mCK == null) {
            return;
        }
        this.LJIILJJIL = data;
        Intrinsics.checkNotNullParameter(data, "data");
        List<C1392110mDm> listLIZ = data.LIZLLL.LIZ();
        if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
            View view = c1391210mCK.LIZLLL;
            CKBeautySeekBar cKBeautySeekBar = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view = null;
            }
            view.setVisibility(0);
            c1391210mCK.LIZJ.LIZJ(true);
            if (c1392110mDm.LIZ()) {
                CKBeautySeekBar cKBeautySeekBar2 = c1391210mCK.LJ;
                if (cKBeautySeekBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar2 = null;
                }
                cKBeautySeekBar2.LIZ(50, -50);
                C698400RKx c698400RKx = data.LJ.LJII;
                int i = c698400RKx.LIZIZ;
                if (-50 <= i && i < 51) {
                    CKBeautySeekBar cKBeautySeekBar3 = c1391210mCK.LJ;
                    if (cKBeautySeekBar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        cKBeautySeekBar3 = null;
                    }
                    cKBeautySeekBar3.setPercent(c698400RKx.LIZIZ);
                }
                if (c1391210mCK.LIZIZ.LIZJ.LJIIIZ) {
                    int i2 = c698400RKx.LIZ;
                    if (-50 <= i2 && i2 < 51) {
                        CKBeautySeekBar cKBeautySeekBar4 = c1391210mCK.LJ;
                        if (cKBeautySeekBar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        } else {
                            cKBeautySeekBar = cKBeautySeekBar4;
                        }
                        cKBeautySeekBar.setSuggestPercent(c698400RKx.LIZ);
                        return;
                    }
                    return;
                }
                CKBeautySeekBar cKBeautySeekBar5 = c1391210mCK.LJ;
                if (cKBeautySeekBar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar5 = null;
                }
                cKBeautySeekBar5.setNeedShowSuggestCircle(false);
                CKBeautySeekBar cKBeautySeekBar6 = c1391210mCK.LJ;
                if (cKBeautySeekBar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                } else {
                    cKBeautySeekBar = cKBeautySeekBar6;
                }
                cKBeautySeekBar.setNeedShowDefaultCircle(false);
                return;
            }
            CKBeautySeekBar cKBeautySeekBar7 = c1391210mCK.LJ;
            if (cKBeautySeekBar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar7 = null;
            }
            cKBeautySeekBar7.LIZ(100, 0);
            C698400RKx c698400RKx2 = data.LJ.LJII;
            int i3 = c698400RKx2.LIZIZ;
            if (i3 >= 0 && i3 < 101) {
                CKBeautySeekBar cKBeautySeekBar8 = c1391210mCK.LJ;
                if (cKBeautySeekBar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar8 = null;
                }
                cKBeautySeekBar8.setPercent(c698400RKx2.LIZIZ);
            }
            if (c1391210mCK.LIZIZ.LIZJ.LJIIIZ) {
                int i4 = c698400RKx2.LIZ;
                if (i4 == 0) {
                    CKBeautySeekBar cKBeautySeekBar9 = c1391210mCK.LJ;
                    if (cKBeautySeekBar9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    } else {
                        cKBeautySeekBar = cKBeautySeekBar9;
                    }
                    cKBeautySeekBar.setNeedShowSuggestCircle(false);
                    return;
                }
                if (i4 < 0 || i4 >= 101) {
                    return;
                }
                CKBeautySeekBar cKBeautySeekBar10 = c1391210mCK.LJ;
                if (cKBeautySeekBar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar10 = null;
                }
                cKBeautySeekBar10.setNeedShowSuggestCircle(true);
                CKBeautySeekBar cKBeautySeekBar11 = c1391210mCK.LJ;
                if (cKBeautySeekBar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                } else {
                    cKBeautySeekBar = cKBeautySeekBar11;
                }
                cKBeautySeekBar.setSuggestPercent(c698400RKx2.LIZ);
                return;
            }
            CKBeautySeekBar cKBeautySeekBar12 = c1391210mCK.LJ;
            if (cKBeautySeekBar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar12 = null;
            }
            cKBeautySeekBar12.setNeedShowSuggestCircle(false);
            CKBeautySeekBar cKBeautySeekBar13 = c1391210mCK.LJ;
            if (cKBeautySeekBar13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            } else {
                cKBeautySeekBar = cKBeautySeekBar13;
            }
            cKBeautySeekBar.setNeedShowDefaultCircle(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(C1391680mD5 data, boolean z) {
        Object next;
        boolean z2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LJII == null) {
            return;
        }
        C1391640mD1 c1391640mD1 = this.LJIILL;
        int i = 0;
        if (c1391640mD1 != null && c1391640mD1.LJIIJJI()) {
            return;
        }
        RecyclerView recyclerView = null;
        if (!z) {
            this.LJIIJJI = C1391490mCm.LIZ;
            this.LJIIL = data;
            C1391120mCB c1391120mCB = this.LJIIIIZZ;
            if (c1391120mCB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabView");
                c1391120mCB = null;
            }
            c1391120mCB.LIZIZ();
            C1391120mCB c1391120mCB2 = this.LJIIIIZZ;
            if (c1391120mCB2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabView");
                c1391120mCB2 = null;
            }
            C698370RKu c698370RKu = (C698370RKu) this.LIZIZ.LIZ().getValue();
            if (c698370RKu != null) {
                z2 = c698370RKu.LIZ;
            } else {
                z2 = true;
            }
            c1391120mCB2.LIZ(z2);
        }
        Iterator<T> it = data.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1391640mD1 c1391640mD12 = (C1391640mD1) next;
                if (c1391640mD12.LJ.LIZ && c1391640mD12.LIZ.getChildEffects().isEmpty() && !Intrinsics.areEqual(c1391640mD12.LIZ.getName(), "无") && c1391640mD12.LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final C1391640mD1 c1391640mD13 = (C1391640mD1) next;
        if (c1391640mD13 != null) {
            LJI(c1391640mD13);
            if (this.LJIJ) {
                this.LJIJ = false;
                TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0mBy
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:22:0x0079 A[PHI: r1
                      0x0079: PHI (r1v2 int) = (r1v1 int), (r1v3 int) binds: [B:18:0x0066, B:21:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            r5 = this;
                            X.0mC7 r0 = r5.a
                            X.0mBx r4 = r0.LJIIIZ
                            r2 = 0
                            if (r4 != 0) goto Ld
                            java.lang.String r0 = "listView"
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                            r4 = r2
                        Ld:
                            X.0mD1 r1 = r2
                            r4.getClass()
                            java.lang.String r0 = "data"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            X.0mBY r0 = r4.LIZIZ()
                            java.util.List<X.0mD1> r0 = r0.d
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            int r3 = r0.indexOf(r1)
                            androidx.recyclerview.widget.RecyclerView r0 = r4.LJ
                            if (r0 != 0) goto L7b
                            java.lang.String r0 = "topRecyclerview"
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        L2c:
                            X.0mCE r0 = r4.LIZIZ
                            boolean r0 = r0.LJI
                            if (r0 == 0) goto L58
                            int r0 = r4.LJII
                            int r0 = r0 + (-1)
                            if (r3 <= r0) goto L69
                            int r3 = r3 + 3
                            X.0mBY r0 = r4.LIZIZ()
                            java.util.List<X.0mD1> r0 = r0.d
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            int r0 = r0.size()
                            if (r3 < r0) goto L54
                            X.0mBY r0 = r4.LIZIZ()
                            java.util.List<X.0mD1> r0 = r0.d
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            int r3 = r0.size()
                        L54:
                            r2.scrollToPosition(r3)
                            return
                        L58:
                            int r1 = r3 + 2
                            X.0mBY r0 = r4.LIZIZ()
                            java.util.List<X.0mD1> r0 = r0.d
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            int r0 = r0.size()
                            if (r1 >= r0) goto L54
                            goto L79
                        L69:
                            int r1 = r3 + 2
                            X.0mBY r0 = r4.LIZIZ()
                            java.util.List<X.0mD1> r0 = r0.d
                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                            int r0 = r0.size()
                            if (r1 >= r0) goto L54
                        L79:
                            r3 = r1
                            goto L54
                        L7b:
                            r2 = r0
                            goto L2c
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1390990mBy.run():void");
                    }
                }, 100L);
            }
        } else {
            C1391210mCK c1391210mCK = this.LJII;
            if (c1391210mCK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarView");
                c1391210mCK = null;
            }
            View view = c1391210mCK.LIZLLL;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view = null;
            }
            view.setVisibility(8);
            c1391210mCK.LIZJ.LIZJ(false);
        }
        C1390980mBx c1390980mBx = this.LJIIIZ;
        if (c1390980mBx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            c1390980mBx = null;
        }
        c1390980mBx.getClass();
        if (!data.LIZLLL.isEmpty()) {
            RecyclerView recyclerView2 = c1390980mBx.LJ;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            RecyclerView recyclerView3 = c1390980mBx.LJI;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(8);
            RecyclerView recyclerView4 = c1390980mBx.LJFF;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.setVisibility(0);
            ((C1390760mBb) c1390980mBx.LJIIIZ.getValue()).LLLLIL(data.LIZLLL);
            return;
        }
        RecyclerView recyclerView5 = c1390980mBx.LJ;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
            recyclerView5 = null;
        }
        recyclerView5.setVisibility(0);
        RecyclerView recyclerView6 = c1390980mBx.LJI;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
            recyclerView6 = null;
        }
        recyclerView6.setVisibility(8);
        RecyclerView recyclerView7 = c1390980mBx.LJFF;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
            recyclerView7 = null;
        }
        recyclerView7.setVisibility(8);
        c1390980mBx.LIZIZ().LLLLIL(data.LIZJ);
        if (!c1390980mBx.LIZIZ.LJI) {
            return;
        }
        List<C1391640mD1> list = data.LIZJ;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if (((C1391640mD1) it2.next()).LJIIZILJ()) {
                ArrayList arrayList = new ArrayList();
                List<C1391640mD1> list2 = data.LIZJ;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    i = 0;
                    for (C1391640mD1 c1391640mD14 : list2) {
                        if (c1391640mD14.LJIILL() || c1391640mD14.LJIIZILJ()) {
                            i++;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                c1390980mBx.LJII = i;
                arrayList.add(TuplesKt.to(Integer.valueOf(i - 1), Unit.INSTANCE));
                ((AbstractC1021160cZT) c1390980mBx.LJIIJJI.getValue()).LLLLLJIL(arrayList);
                if (!c1390980mBx.LIZIZ.LIZ.LIZLLL || c1390980mBx.LJIILIIL) {
                    return;
                }
                c1390980mBx.LJIILIIL = true;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new RefactoredCKBeautyListView$updateCategoryList$3(c1390980mBx, null), 3, null);
                return;
            }
        }
    }

    public final void LJFF(C1391640mD1 c1391640mD1, boolean z) {
        Object next;
        if (this.LJII == null) {
            return;
        }
        if (c1391640mD1.LIZJ.isEmpty()) {
            LJI(c1391640mD1);
            return;
        }
        RecyclerView recyclerView = null;
        if (!z) {
            this.LJIIJJI = C1391470mCk.LIZ;
            this.LJIILIIL = c1391640mD1;
            C1391120mCB c1391120mCB = this.LJIIIIZZ;
            if (c1391120mCB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tabView");
                c1391120mCB = null;
            }
            String name = c1391640mD1.LIZ.getName();
            c1391120mCB.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            if (c1391120mCB.LIZLLL != null) {
                View view = c1391120mCB.LJFF;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                    view = null;
                }
                view.setVisibility(8);
                View view2 = c1391120mCB.LIZLLL;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBar");
                    view2 = null;
                }
                view2.setVisibility(8);
                View view3 = c1391120mCB.LJ;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childBar");
                    view3 = null;
                }
                view3.setVisibility(0);
                TextView textView = c1391120mCB.LJII;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childTitle");
                    textView = null;
                }
                textView.setText(name);
                TextView textView2 = c1391120mCB.LJII;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childTitle");
                    textView2 = null;
                }
                textView2.setContentDescription(name);
            }
        }
        Iterator<T> it = c1391640mD1.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1391640mD1 c1391640mD12 = (C1391640mD1) next;
                if (c1391640mD12.LJ.LIZ && c1391640mD12.LIZ.getChildEffects().isEmpty() && !Intrinsics.areEqual(c1391640mD12.LIZ.getName(), "无")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1391640mD1 c1391640mD13 = (C1391640mD1) next;
        if (c1391640mD13 != null) {
            LJI(c1391640mD13);
        } else {
            C1391210mCK c1391210mCK = this.LJII;
            if (c1391210mCK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarView");
                c1391210mCK = null;
            }
            View view4 = c1391210mCK.LIZLLL;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view4 = null;
            }
            view4.setVisibility(8);
            c1391210mCK.LIZJ.LIZJ(false);
        }
        C1390980mBx c1390980mBx = this.LJIIIZ;
        if (c1390980mBx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listView");
            c1390980mBx = null;
        }
        c1390980mBx.getClass();
        if (!c1391640mD1.LIZJ.isEmpty()) {
            RecyclerView recyclerView2 = c1390980mBx.LJ;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            RecyclerView recyclerView3 = c1390980mBx.LJFF;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(8);
            RecyclerView recyclerView4 = c1390980mBx.LJI;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.setVisibility(0);
            ((C1390730mBY) c1390980mBx.LJIIJ.getValue()).LLLLIL(c1391640mD1.LIZJ);
        }
    }

    public C1391080mC7(ViewGroup container, InterfaceC1391250mCO dataManager, C1391150mCE viewConfig, C1391070mC6 viewAction) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(viewAction, "viewAction");
        this.LIZ = container;
        this.LIZIZ = dataManager;
        this.LIZJ = viewConfig;
        this.LIZLLL = viewAction;
        this.LJIIJJI = C1391490mCm.LIZ;
        this.LJIJ = true;
        dataManager.LIZJ().LJ.observe(dataManager.getLifecycleOwner(), new AObjectS289S0100000_29(this, 23));
    }
}
