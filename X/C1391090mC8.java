package X;

import Y.AObjectS289S0100000_29;
import android.content.Context;
import android.graphics.Typeface;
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
import com.ss.android.ugc.aweme.top.view.impl.CKBeautyContentView;
import com.ss.android.ugc.aweme.top.view.impl.CKBeautyListView$updateCategoryList$3;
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

/* renamed from: X.0mC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391090mC8 implements C0RFM {
    public ViewGroup LIZ;
    public final InterfaceC1391250mCO LIZIZ;
    public final C1391150mCE LIZJ;
    public final C1391070mC6 LIZLLL;
    public CKBeautyContentView LJ;
    public C1391130mCC LJFF;
    public C1391010mC0 LJI;
    public C1391220mCL LJII;
    public AbstractC1391440mCh LJIIIIZZ;
    public C1391680mD5 LJIIIZ;
    public C1391640mD1 LJIIJ;
    public C1391640mD1 LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    @Override // X.InterfaceC691060Qwv
    public final void LIZJ() {
    }

    @Override // X.InterfaceC691060Qwv
    public final C1391640mD1 LIZIZ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC691060Qwv
    public final C1391680mD5 getCurrentTab() {
        return this.LJIIIZ;
    }

    @Override // X.C0RFM
    public final void hide() {
        if (this.LJII == null) {
            return;
        }
        this.LJIIL = false;
        CKBeautyContentView cKBeautyContentView = this.LJ;
        if (cKBeautyContentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cKBeautyContentView");
            cKBeautyContentView = null;
        }
        ((C1391310mCU) cKBeautyContentView.LJ.getValue()).LJFF();
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0158, code lost:
    
        r2 = r4.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x015a, code lost:
    
        if (r2 != null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x015c, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0160, code lost:
    
        r2 = r2.getTabAt(((java.lang.Number) r1.getSecond()).intValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016e, code lost:
    
        if (r2 == null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0170, code lost:
    
        r0 = r4.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0172, code lost:
    
        if (r0 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0174, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0177, code lost:
    
        r5.selectTab(r2);
        r4.LIZJ.LIZ((X.C1391680mD5) r1.getFirst());
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018c, code lost:
    
        r5 = r0;
     */
    @Override // X.C0RFM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void show() {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1391090mC8.show():void");
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0mC4] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0mCA] */
    @Override // X.C0RFM
    public final void LIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RecyclerView.Adapter adapterLIZIZ;
        CKBeautyContentView cKBeautyContentView = new CKBeautyContentView(this.LIZ, this.LIZJ, this.LIZLLL.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) cKBeautyContentView.LIZLLL.getValue(), new View.OnClickListener() { // from class: X.04id
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1216404id.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1216404id viewOnClickListenerC1216404id, View view) {
                String simpleName;
                viewOnClickListenerC1216404id.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1216404id.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top5.v.im.CKBeautyContentView$initView$1", "com_ss_android_ugc_aweme_top_view_impl_CKBeautyContentView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cKBeautyContentView.LIZ, R.id.wiz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        cKBeautyContentView.LJFF = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cKBeautyContentView.LIZ, R.id.wmz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        cKBeautyContentView.LJI = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cKBeautyContentView.LIZ, R.id.av__res_0x7f0a0a11);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        cKBeautyContentView.LJII = frameLayout;
        View view = null;
        if (cKBeautyContentView.LIZIZ.LJI) {
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backContainer");
                frameLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            Context context = cKBeautyContentView.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            marginLayoutParams2.width = (int) UIUtils.dip2Px(context, 28.0f);
            Context context2 = cKBeautyContentView.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            marginLayoutParams2.height = (int) UIUtils.dip2Px(context2, 28.0f);
            Context context3 = cKBeautyContentView.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            marginLayoutParams2.topMargin = (int) UIUtils.dip2Px(context3, 8.0f);
            FrameLayout frameLayout2 = cKBeautyContentView.LJII;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backContainer");
                frameLayout2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, marginLayoutParams2);
        }
        this.LJ = cKBeautyContentView;
        new C05E9(cKBeautyContentView.LJIIIIZZ, this.LIZLLL.LIZIZ).LIZIZ();
        CKBeautyContentView cKBeautyContentView2 = this.LJ;
        if (cKBeautyContentView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cKBeautyContentView");
            cKBeautyContentView2 = null;
        }
        final C1391130mCC c1391130mCC = new C1391130mCC(cKBeautyContentView2.LJIIIIZZ, this.LIZJ, new C1391370mCa(this));
        if (c1391130mCC.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391130mCC.LIZ, R.id.xof);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            c1391130mCC.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391130mCC.LIZ, R.id.dii);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            c1391130mCC.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391130mCC.LIZ, R.id.v43);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            c1391130mCC.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391130mCC.LIZ, R.id.av__res_0x7f0a0a11);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            c1391130mCC.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391130mCC.LIZ, R.id._1xd_res_0x7f0ab570);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            c1391130mCC.LJII = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391130mCC.LIZ, R.id.wn6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
            c1391130mCC.LJIIIIZZ = (StyleTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
            if (c1391130mCC.LIZIZ.LJI) {
                TextView textView = c1391130mCC.LJII;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childTitle");
                    textView = null;
                }
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            }
            View view2 = c1391130mCC.LJFF;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mCN
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view3) {
                    View view4 = c1391130mCC.LJFF;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                        view4 = null;
                    }
                    if (!Intrinsics.areEqual(view4.getTag(), Boolean.FALSE)) {
                        c1391130mCC.LIZJ.LIZLLL();
                    }
                }
            });
            View view3 = c1391130mCC.LJI;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backView");
                view3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mCS
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view4) {
                    c1391130mCC.LIZJ.LIZIZ();
                }
            });
        }
        this.LJFF = c1391130mCC;
        CKBeautyContentView cKBeautyContentView3 = this.LJ;
        if (cKBeautyContentView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cKBeautyContentView");
            cKBeautyContentView3 = null;
        }
        C1391010mC0 c1391010mC0 = new C1391010mC0(cKBeautyContentView3.LJIIIIZZ, this.LIZJ, new InterfaceC1390750mBa() { // from class: X.0mC4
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
                C1391090mC8 c1391090mC8 = this.LIZ;
                c1391090mC8.getClass();
                if (!data.LJ.LIZLLL) {
                    if (c1391090mC8.LIZJ.LJI) {
                        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                        Context context4 = c1391090mC8.LIZ.getContext();
                        c1773190w8Q.getClass();
                        C1773190w8Q.LIZ(R.string.__res_0x7f1113d9, 0, context4).LIZ();
                        return;
                    }
                    C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
                    Context context5 = c1391090mC8.LIZ.getContext();
                    c1773190w8Q2.getClass();
                    C1773190w8Q.LIZ(R.string.__res_0x7f1113d8, 0, context5).LIZ();
                    return;
                }
                if (Intrinsics.areEqual(data, C1390800mBf.LIZIZ)) {
                    if (data.LJ.LIZ) {
                        return;
                    }
                    C1773190w8Q c1773190w8Q3 = CukaieToast.LJ;
                    Context context6 = c1391090mC8.LIZ.getContext();
                    c1773190w8Q3.getClass();
                    C1773190w8Q.LIZ(R.string.__res_0x7f1113da, 0, context6).LIZ();
                }
                c1391090mC8.LIZLLL.LIZLLL.LIZ(data);
                c1391090mC8.LJFF(data, false);
            }
        });
        if (c1391010mC0.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391010mC0.LIZ, R.id.wmz);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
            c1391010mC0.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391010mC0.LIZ, R.id.wq4);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
            c1391010mC0.LJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391010mC0.LIZ, R.id.wmn);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
            c1391010mC0.LJI = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391010mC0.LIZ, R.id.wq5);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
            c1391010mC0.LJFF = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
            RecyclerView recyclerView = c1391010mC0.LJ;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                recyclerView = null;
            }
            if (c1391010mC0.LIZIZ.LJI) {
                adapterLIZIZ = (RecyclerView.Adapter) c1391010mC0.LJIIJJI.getValue();
            } else {
                adapterLIZIZ = c1391010mC0.LIZIZ();
            }
            recyclerView.setAdapter(adapterLIZIZ);
            Context context4 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            recyclerView.setLayoutManager(new CenterLayoutManager(context4));
            recyclerView.addItemDecoration(new C2250108ky(c1391010mC0.LIZ() / 2, c1391010mC0.LIZ()));
            RecyclerView recyclerView2 = c1391010mC0.LJFF;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
                recyclerView2 = null;
            }
            recyclerView2.setAdapter((RecyclerView.Adapter) c1391010mC0.LJIIIZ.getValue());
            Context context5 = recyclerView2.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            recyclerView2.setLayoutManager(new CenterLayoutManager(context5));
            recyclerView2.addItemDecoration(new C2250108ky(c1391010mC0.LIZ() / 2, c1391010mC0.LIZ()));
            RecyclerView recyclerView3 = c1391010mC0.LJI;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setAdapter((RecyclerView.Adapter) c1391010mC0.LJIIJ.getValue());
            Context context6 = recyclerView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            recyclerView3.setLayoutManager(new CenterLayoutManager(context6));
            recyclerView3.addItemDecoration(new C2250108ky(c1391010mC0.LIZ() / 2, c1391010mC0.LIZ()));
            View view4 = c1391010mC0.LIZLLL;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listContainer");
                view4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new View.OnClickListener() { // from class: X.04ie
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, ViewOnClickListenerC1216504ie.class.getName());
                        LIZ(this, view5);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1216504ie viewOnClickListenerC1216504ie, View view5) {
                    String simpleName;
                    viewOnClickListenerC1216504ie.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1216504ie.toString());
                            sb.append(',');
                            if (view5 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view5.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top5.v.im.CKBeautyListView$initListener$1", "com_ss_android_ugc_aweme_top_view_impl_CKBeautyListView$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        this.LJI = c1391010mC0;
        CKBeautyContentView cKBeautyContentView4 = this.LJ;
        if (cKBeautyContentView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cKBeautyContentView");
            cKBeautyContentView4 = null;
        }
        final C1391220mCL c1391220mCL = new C1391220mCL(cKBeautyContentView4.LJIIIIZZ, this.LIZJ, new InterfaceC1391330mCW() { // from class: X.0mCA
            @Override // X.InterfaceC1391330mCW
            public final void LIZJ(boolean z) {
                this.LIZ.LIZLLL.LJ.LIZJ(z);
            }

            @Override // X.InterfaceC1391330mCW
            public final void LIZIZ(int i, IntensityChangeState changeState) {
                Intrinsics.checkNotNullParameter(changeState, "changeState");
                C1391640mD1 c1391640mD1 = this.LIZ.LJIIJJI;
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
                    C1391090mC8 c1391090mC8 = this.LIZ;
                    c1391090mC8.LJIILIIL = true;
                    if (c1391090mC8.LIZJ.LJI && data.LJIIZILJ() && (list = (List) this.LIZ.LIZIZ.LIZIZ().getValue()) != null && (c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull(list)) != null && C1391630mD0.LJII(c1391680mD5)) {
                        C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                        Context context7 = this.LIZ.LIZ.getContext();
                        c1773190w8Q.getClass();
                        C1773190w8Q.LIZ(R.string.__res_0x7f1113d0, 0, context7).LIZ();
                    }
                } else if (changeState == IntensityChangeState.CHANGE_FINISH) {
                    this.LIZ.LJIILIIL = false;
                }
                if (i == data.LJ.LJII.LIZIZ && changeState != IntensityChangeState.CHANGE_FINISH) {
                    return;
                }
                this.LIZ.LIZLLL.LJ.LIZ(data, i, changeState);
            }
        });
        if (c1391220mCL.LIZLLL == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391220mCL.LIZ, R.id.wir);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
            c1391220mCL.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391220mCL.LIZ, R.id.tbd);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
            c1391220mCL.LJ = (CKBeautySeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1391220mCL.LIZ, R.id.f50);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
            c1391220mCL.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
            CKBeautySeekBar cKBeautySeekBar = c1391220mCL.LJ;
            if (cKBeautySeekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar = null;
            }
            View view5 = c1391220mCL.LIZLLL;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view5 = null;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view5.getContext(), c1391220mCL.LIZIZ.LIZJ.LIZJ);
            View view6 = c1391220mCL.LIZLLL;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view6 = null;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view6.getContext(), c1391220mCL.LIZIZ.LIZJ.LIZIZ);
            View view7 = c1391220mCL.LIZLLL;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view7 = null;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view7.getContext(), c1391220mCL.LIZIZ.LIZJ.LIZ);
            cKBeautySeekBar.s = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            cKBeautySeekBar.f13632t = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
            cKBeautySeekBar.v = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
            int i = 0;
            cKBeautySeekBar.LIZJ(false);
            CKBeautySeekBar cKBeautySeekBar2 = c1391220mCL.LJ;
            if (cKBeautySeekBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar2 = null;
            }
            cKBeautySeekBar2.setDefaultCircleConfig(c1391220mCL.LIZIZ.LIZJ.LIZLLL);
            CKBeautySeekBar cKBeautySeekBar3 = c1391220mCL.LJ;
            if (cKBeautySeekBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar3 = null;
            }
            cKBeautySeekBar3.setSuggestCircleColor(c1391220mCL.LIZIZ.LIZJ.LJ);
            CKBeautySeekBar cKBeautySeekBar4 = c1391220mCL.LJ;
            if (cKBeautySeekBar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar4 = null;
            }
            View view8 = c1391220mCL.LIZLLL;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view8 = null;
            }
            Context context7 = view8.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            cKBeautySeekBar4.setBarHeight(UIUtils.dip2Px(context7, c1391220mCL.LIZIZ.LIZJ.LJFF));
            CKBeautySeekBar cKBeautySeekBar5 = c1391220mCL.LJ;
            if (cKBeautySeekBar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar5 = null;
            }
            View view9 = c1391220mCL.LIZLLL;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view9 = null;
            }
            Context context8 = view9.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            cKBeautySeekBar5.setTextSize(UIUtils.dip2Px(context8, c1391220mCL.LIZIZ.LIZJ.LJII));
            CKBeautySeekBar cKBeautySeekBar6 = c1391220mCL.LJ;
            if (cKBeautySeekBar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar6 = null;
            }
            View view10 = c1391220mCL.LIZLLL;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view10 = null;
            }
            Context context9 = view10.getContext();
            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
            cKBeautySeekBar6.setBarPadding(UIUtils.dip2Px(context9, c1391220mCL.LIZIZ.LIZJ.LJI));
            if (c1391220mCL.LIZIZ.LJI) {
                CKBeautySeekBar cKBeautySeekBar7 = c1391220mCL.LJ;
                if (cKBeautySeekBar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar7 = null;
                }
                View view11 = c1391220mCL.LIZLLL;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    view11 = null;
                }
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view11.getContext(), R.color.__res_0x7f061c03);
                View view12 = c1391220mCL.LIZLLL;
                if (view12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    view12 = null;
                }
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view12.getContext(), R.color.__res_0x7f0624dc);
                View view13 = c1391220mCL.LIZLLL;
                if (view13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    view13 = null;
                }
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view13.getContext(), c1391220mCL.LIZIZ.LIZJ.LIZ);
                cKBeautySeekBar7.s = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24;
                cKBeautySeekBar7.f13632t = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor25;
                cKBeautySeekBar7.v = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor26;
                cKBeautySeekBar7.LIZJ(false);
                CKBeautySeekBar cKBeautySeekBar8 = c1391220mCL.LJ;
                if (cKBeautySeekBar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar8 = null;
                }
                View view14 = c1391220mCL.LIZLLL;
                if (view14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    view14 = null;
                }
                Context context10 = view14.getContext();
                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                cKBeautySeekBar8.setTextSize(UIUtils.dip2Px(context10, 15.0f));
                CKBeautySeekBar cKBeautySeekBar9 = c1391220mCL.LJ;
                if (cKBeautySeekBar9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar9 = null;
                }
                View view15 = c1391220mCL.LIZLLL;
                if (view15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                    view15 = null;
                }
                Context context11 = view15.getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                cKBeautySeekBar9.setBarPadding(UIUtils.dip2Px(context11, 14.0f));
                CKBeautySeekBar cKBeautySeekBar10 = c1391220mCL.LJ;
                if (cKBeautySeekBar10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar10 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = cKBeautySeekBar10.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (marginLayoutParams != null) {
                        View view16 = c1391220mCL.LIZLLL;
                        if (view16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("root");
                            view16 = null;
                        }
                        Context context12 = view16.getContext();
                        Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
                        marginLayoutParams.leftMargin = (int) UIUtils.dip2Px(context12, 12.0f);
                        View view17 = c1391220mCL.LIZLLL;
                        if (view17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("root");
                            view17 = null;
                        }
                        Context context13 = view17.getContext();
                        Intrinsics.checkNotNullExpressionValue(context13, "getContext(...)");
                        marginLayoutParams.rightMargin = (int) UIUtils.dip2Px(context13, 12.0f);
                    }
                } else {
                    marginLayoutParams = null;
                }
                CKBeautySeekBar cKBeautySeekBar11 = c1391220mCL.LJ;
                if (cKBeautySeekBar11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar11 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cKBeautySeekBar11, marginLayoutParams);
            }
            CKBeautySeekBar cKBeautySeekBar12 = c1391220mCL.LJ;
            if (cKBeautySeekBar12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar12 = null;
            }
            cKBeautySeekBar12.setOnLevelChangeListener(new InterfaceC1390690mBU() { // from class: X.0mCQ
                @Override // X.InterfaceC1390690mBU
                public final void LIZIZ(boolean z) {
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZJ() {
                    c1391220mCL.LIZJ.LIZIZ(-1, IntensityChangeState.CHANGE_START);
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZ(int i2) {
                    c1391220mCL.LIZJ.LIZIZ(i2, IntensityChangeState.CHANGE_FINISH);
                }

                @Override // X.InterfaceC1390690mBU
                public final void LIZLLL(int i2, boolean z) {
                    c1391220mCL.LIZJ.LIZIZ(i2, IntensityChangeState.CHANGE_ING);
                }
            });
            View view18 = c1391220mCL.LJFF;
            if (view18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diffView");
            } else {
                view = view18;
            }
            if (!c1391220mCL.LIZIZ.LIZJ.LJIIIIZZ) {
                i = 8;
            }
            view.setVisibility(i);
        }
        this.LJII = c1391220mCL;
        this.LJIILJJIL = true;
    }

    @Override // X.C0RFM
    public final void setContainer(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.LIZ = viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(boolean z) {
        boolean z2;
        if (Intrinsics.areEqual(this.LJIIIIZZ, C1391520mCp.LIZ) && z) {
            C1391130mCC c1391130mCC = this.LJFF;
            if (c1391130mCC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cKBeautyBarView");
                c1391130mCC = null;
            }
            C698370RKu c698370RKu = (C698370RKu) this.LIZIZ.LIZ().getValue();
            if (c698370RKu != null) {
                z2 = c698370RKu.LIZ;
            } else {
                z2 = true;
            }
            c1391130mCC.LIZ(z2);
        }
    }

    public final void LJI(C1391640mD1 data) {
        C1392110mDm c1392110mDm;
        C1391220mCL c1391220mCL = this.LJII;
        if (c1391220mCL == null) {
            return;
        }
        this.LJIIJJI = data;
        Intrinsics.checkNotNullParameter(data, "data");
        List<C1392110mDm> listLIZ = data.LIZLLL.LIZ();
        if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
            View view = c1391220mCL.LIZLLL;
            CKBeautySeekBar cKBeautySeekBar = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view = null;
            }
            view.setVisibility(0);
            if (c1392110mDm.LIZ()) {
                CKBeautySeekBar cKBeautySeekBar2 = c1391220mCL.LJ;
                if (cKBeautySeekBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar2 = null;
                }
                cKBeautySeekBar2.LIZ(50, -50);
                C698400RKx c698400RKx = data.LJ.LJII;
                int i = c698400RKx.LIZIZ;
                if (-50 <= i && i < 51) {
                    CKBeautySeekBar cKBeautySeekBar3 = c1391220mCL.LJ;
                    if (cKBeautySeekBar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        cKBeautySeekBar3 = null;
                    }
                    cKBeautySeekBar3.setPercent(c698400RKx.LIZIZ);
                }
                int i2 = c698400RKx.LIZ;
                if (-50 <= i2 && i2 < 51) {
                    CKBeautySeekBar cKBeautySeekBar4 = c1391220mCL.LJ;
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
            CKBeautySeekBar cKBeautySeekBar5 = c1391220mCL.LJ;
            if (cKBeautySeekBar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar5 = null;
            }
            cKBeautySeekBar5.LIZ(100, 0);
            C698400RKx c698400RKx2 = data.LJ.LJII;
            int i3 = c698400RKx2.LIZIZ;
            if (i3 >= 0 && i3 < 101) {
                CKBeautySeekBar cKBeautySeekBar6 = c1391220mCL.LJ;
                if (cKBeautySeekBar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                    cKBeautySeekBar6 = null;
                }
                cKBeautySeekBar6.setPercent(c698400RKx2.LIZIZ);
            }
            int i4 = c698400RKx2.LIZ;
            if (i4 == 0) {
                CKBeautySeekBar cKBeautySeekBar7 = c1391220mCL.LJ;
                if (cKBeautySeekBar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                } else {
                    cKBeautySeekBar = cKBeautySeekBar7;
                }
                cKBeautySeekBar.setNeedShowSuggestCircle(false);
                return;
            }
            if (i4 < 0 || i4 >= 101) {
                return;
            }
            CKBeautySeekBar cKBeautySeekBar8 = c1391220mCL.LJ;
            if (cKBeautySeekBar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                cKBeautySeekBar8 = null;
            }
            cKBeautySeekBar8.setNeedShowSuggestCircle(true);
            CKBeautySeekBar cKBeautySeekBar9 = c1391220mCL.LJ;
            if (cKBeautySeekBar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            } else {
                cKBeautySeekBar = cKBeautySeekBar9;
            }
            cKBeautySeekBar.setSuggestPercent(c698400RKx2.LIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(C1391680mD5 data, boolean z) {
        int i;
        Object next;
        boolean z2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LJII == null) {
            return;
        }
        RecyclerView recyclerView = null;
        if (!z) {
            this.LJIIIIZZ = C1391520mCp.LIZ;
            this.LJIIIZ = data;
            C1391130mCC c1391130mCC = this.LJFF;
            if (c1391130mCC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cKBeautyBarView");
                c1391130mCC = null;
            }
            c1391130mCC.LIZIZ();
            C1391130mCC c1391130mCC2 = this.LJFF;
            if (c1391130mCC2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cKBeautyBarView");
                c1391130mCC2 = null;
            }
            C698370RKu c698370RKu = (C698370RKu) this.LIZIZ.LIZ().getValue();
            if (c698370RKu != null) {
                z2 = c698370RKu.LIZ;
            } else {
                z2 = true;
            }
            c1391130mCC2.LIZ(z2);
        }
        Iterator<T> it = data.LIZJ.iterator();
        while (true) {
            i = 0;
            if (it.hasNext()) {
                next = it.next();
                C1391640mD1 c1391640mD1 = (C1391640mD1) next;
                if (c1391640mD1.LJ.LIZ && c1391640mD1.LIZ.getChildEffects().isEmpty() && !Intrinsics.areEqual(c1391640mD1.LIZ.getName(), "无") && c1391640mD1.LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        final C1391640mD1 c1391640mD12 = (C1391640mD1) next;
        if (c1391640mD12 != null) {
            LJI(c1391640mD12);
            if (this.LJIILJJIL) {
                this.LJIILJJIL = false;
                TimonTransmit.android_view_View_postDelayed(this.LIZ, new Runnable() { // from class: X.0mC2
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
                            X.0mC8 r0 = r5.a
                            X.0mC0 r4 = r0.LJI
                            r2 = 0
                            if (r4 != 0) goto Ld
                            java.lang.String r0 = "cKBeautyListView"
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
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1391030mC2.run():void");
                    }
                }, 100L);
            }
        } else {
            C1391220mCL c1391220mCL = this.LJII;
            if (c1391220mCL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ckBeautySeekBarView");
                c1391220mCL = null;
            }
            View view = c1391220mCL.LIZLLL;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view = null;
            }
            view.setVisibility(8);
        }
        C1391010mC0 c1391010mC0 = this.LJI;
        if (c1391010mC0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cKBeautyListView");
            c1391010mC0 = null;
        }
        c1391010mC0.getClass();
        if (!data.LIZLLL.isEmpty()) {
            RecyclerView recyclerView2 = c1391010mC0.LJ;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            RecyclerView recyclerView3 = c1391010mC0.LJI;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(8);
            RecyclerView recyclerView4 = c1391010mC0.LJFF;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.setVisibility(0);
            ((C1390760mBb) c1391010mC0.LJIIIZ.getValue()).LLLLIL(data.LIZLLL);
            return;
        }
        RecyclerView recyclerView5 = c1391010mC0.LJ;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
            recyclerView5 = null;
        }
        recyclerView5.setVisibility(0);
        RecyclerView recyclerView6 = c1391010mC0.LJI;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
            recyclerView6 = null;
        }
        recyclerView6.setVisibility(8);
        RecyclerView recyclerView7 = c1391010mC0.LJFF;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
            recyclerView7 = null;
        }
        recyclerView7.setVisibility(8);
        c1391010mC0.LIZIZ().LLLLIL(data.LIZJ);
        if (!c1391010mC0.LIZIZ.LJI) {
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
                    for (C1391640mD1 c1391640mD13 : list2) {
                        if (c1391640mD13.LJIILL() || c1391640mD13.LJIIZILJ()) {
                            i++;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                }
                c1391010mC0.LJII = i;
                arrayList.add(TuplesKt.to(Integer.valueOf(i - 1), Unit.INSTANCE));
                ((AbstractC1021160cZT) c1391010mC0.LJIIJJI.getValue()).LLLLLJIL(arrayList);
                if (c1391010mC0.LJIILIIL) {
                    return;
                }
                c1391010mC0.LJIILIIL = true;
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CKBeautyListView$updateCategoryList$3(c1391010mC0, null), 3, null);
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
            this.LJIIIIZZ = C1391500mCn.LIZ;
            this.LJIIJ = c1391640mD1;
            C1391130mCC c1391130mCC = this.LJFF;
            if (c1391130mCC == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cKBeautyBarView");
                c1391130mCC = null;
            }
            String name = c1391640mD1.LIZ.getName();
            c1391130mCC.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            if (c1391130mCC.LIZLLL != null) {
                View view = c1391130mCC.LJFF;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resetAllView");
                    view = null;
                }
                view.setVisibility(8);
                View view2 = c1391130mCC.LIZLLL;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("topBar");
                    view2 = null;
                }
                view2.setVisibility(8);
                View view3 = c1391130mCC.LJ;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childBar");
                    view3 = null;
                }
                view3.setVisibility(0);
                TextView textView = c1391130mCC.LJII;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childTitle");
                    textView = null;
                }
                textView.setText(name);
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
            C1391220mCL c1391220mCL = this.LJII;
            if (c1391220mCL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ckBeautySeekBarView");
                c1391220mCL = null;
            }
            View view4 = c1391220mCL.LIZLLL;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
                view4 = null;
            }
            view4.setVisibility(8);
        }
        C1391010mC0 c1391010mC0 = this.LJI;
        if (c1391010mC0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cKBeautyListView");
            c1391010mC0 = null;
        }
        c1391010mC0.getClass();
        if (!c1391640mD1.LIZJ.isEmpty()) {
            RecyclerView recyclerView2 = c1391010mC0.LJ;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                recyclerView2 = null;
            }
            recyclerView2.setVisibility(8);
            RecyclerView recyclerView3 = c1391010mC0.LJFF;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("topPrimaryRecyclerview");
                recyclerView3 = null;
            }
            recyclerView3.setVisibility(8);
            RecyclerView recyclerView4 = c1391010mC0.LJI;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
            } else {
                recyclerView = recyclerView4;
            }
            recyclerView.setVisibility(0);
            ((C1390730mBY) c1391010mC0.LJIIJ.getValue()).LLLLIL(c1391640mD1.LIZJ);
        }
    }

    public C1391090mC8(ViewGroup container, InterfaceC1391250mCO dataManager, C1391150mCE viewConfig, C1391070mC6 viewAction) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(viewAction, "viewAction");
        this.LIZ = container;
        this.LIZIZ = dataManager;
        this.LIZJ = viewConfig;
        this.LIZLLL = viewAction;
        this.LJIIIIZZ = C1391520mCp.LIZ;
        this.LJIILJJIL = true;
        dataManager.LIZJ().LJ.observe(dataManager.getLifecycleOwner(), new AObjectS289S0100000_29(this, 92));
    }
}
