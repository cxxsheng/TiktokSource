package X;

import X.C1373580ljt;
import Y.ATListenerS635S0100000_29;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.IntensityChangeState;
import com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyContext;
import com.ss.android.ugc.aweme.tools.infini.beauty.view.CustomSeekBarView;
import com.ss.android.ugc.aweme.tools.infini.beauty.view.InfiniBeautyPanelView;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarAnimateState;
import com.ss.android.ugc.aweme.top.view.impl.CenterLayoutManager;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0mAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390310mAs extends UIScene<C1373580ljt, C1374170lkq> {
    public final InfiniBeautyContext a;
    public final InterfaceC1391250mCO b;
    public final C1391150mCE c;
    public InfiniBeautyPanelView d;
    public C1391080mC7 e;
    public TextView f;
    public TextView g;
    public View h;
    public DuxImageView i;
    public FrameLayout j;
    public TextView k;
    public ToolsCustomizedUISeekBar l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f3304m;
    public TextView n;
    public View o;
    public View p;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        InfiniBeautyPanelView infiniBeautyPanelView = this.d;
        if (infiniBeautyPanelView != null && infiniBeautyPanelView.LJ != null) {
            infiniBeautyPanelView.LJIIL = false;
        }
    }

    /* JADX WARN: Type inference failed for: r1v71, types: [X.0mB7] */
    /* JADX WARN: Type inference failed for: r1v73, types: [X.0mAz] */
    /* JADX WARN: Type inference failed for: r1v75, types: [X.0mB9] */
    /* JADX WARN: Type inference failed for: r2v57, types: [X.0mAw] */
    /* JADX WARN: Type inference failed for: r3v8, types: [X.0lkr] */
    /* JADX WARN: Type inference failed for: r4v6, types: [X.0mB1] */
    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        Pair pair;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e0f);
        if (this.c.LJII) {
            C1391080mC7 c1391080mC7 = this.e;
            if (c1391080mC7 == null) {
                Intrinsics.checkNotNull(viewGroup);
                this.e = new C1391080mC7(viewGroup, this.b, this.c, new C1391070mC6(new C0SKB(), new C05EA() { // from class: X.0mBI
                    @Override // X.C05EA
                    public final void hidePanel() {
                    }
                }, new InterfaceC1391350mCY() { // from class: X.0mB0
                    @Override // X.InterfaceC1391350mCY
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1391350mCY
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1391350mCY
                    public final void LIZLLL() {
                    }

                    @Override // X.InterfaceC1391350mCY
                    public final void LJ() {
                    }

                    @Override // X.InterfaceC1391350mCY
                    public final void LIZ(C1391680mD5 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZ.getUiActions().LJFF.invoke(data);
                    }
                }, new InterfaceC1390750mBa() { // from class: X.0lks
                    @Override // X.InterfaceC1390750mBa
                    public final void LIZJ(C1391680mD5 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                    }

                    @Override // X.InterfaceC1390750mBa
                    public final void LIZ(C1391640mD1 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZ.getUiActions().LJI.invoke(data);
                    }

                    @Override // X.InterfaceC1390750mBa
                    public final void LIZIZ(C1391640mD1 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZ.getUiActions().LJ.invoke(data);
                    }
                }, new InterfaceC1391330mCW() { // from class: X.0mAv
                    @Override // X.InterfaceC1391330mCW
                    public final void LIZIZ(int i, IntensityChangeState changeState) {
                        Intrinsics.checkNotNullParameter(changeState, "changeState");
                    }

                    @Override // X.InterfaceC1391330mCW
                    public final void LIZJ(boolean z) {
                        this.LIZ.getUiActions().LJIIIIZZ.invoke(Boolean.valueOf(z));
                    }

                    @Override // X.InterfaceC1391330mCW
                    public final void LIZ(C1391640mD1 data, int i, IntensityChangeState changeState) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(changeState, "changeState");
                        this.LIZ.getUiActions().LJII.invoke(data, Integer.valueOf(i), changeState);
                    }
                }));
            } else {
                Intrinsics.checkNotNull(viewGroup);
                c1391080mC7.setContainer(viewGroup);
            }
            C1391080mC7 c1391080mC72 = this.e;
            if (c1391080mC72 != null) {
                c1391080mC72.LIZ();
            }
            C1391080mC7 c1391080mC73 = this.e;
            if (c1391080mC73 != null) {
                c1391080mC73.show();
            }
        } else {
            InfiniBeautyPanelView infiniBeautyPanelView = this.d;
            if (infiniBeautyPanelView == null) {
                Intrinsics.checkNotNull(viewGroup);
                this.d = new InfiniBeautyPanelView(viewGroup, this.a, new C1390370mAy(new InterfaceC1390510mBC() { // from class: X.0mAw
                    @Override // X.InterfaceC1390510mBC
                    public final void LIZIZ(int i, IntensityChangeState changeState) {
                        Intrinsics.checkNotNullParameter(changeState, "changeState");
                    }

                    @Override // X.InterfaceC1390510mBC
                    public final void LIZJ(boolean z) {
                        this.LIZ.getUiActions().LJIIIIZZ.invoke(Boolean.valueOf(z));
                    }

                    @Override // X.InterfaceC1390510mBC
                    public final void LIZ(C1391640mD1 data, int i, IntensityChangeState changeState) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(changeState, "changeState");
                        this.LIZ.getUiActions().LJII.invoke(data, Integer.valueOf(i), changeState);
                    }
                }, new InterfaceC1390550mBG() { // from class: X.0mB1
                    @Override // X.InterfaceC1390550mBG
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1390550mBG
                    public final void LIZ(C1391680mD5 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZ.getUiActions().LJFF.invoke(data);
                    }
                }, new InterfaceC1390530mBE() { // from class: X.0lkr
                    @Override // X.InterfaceC1390530mBE
                    public final void LIZ(C1391640mD1 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZ.getUiActions().LJI.invoke(data);
                    }

                    @Override // X.InterfaceC1390530mBE
                    public final void LIZIZ(C1391640mD1 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        this.LIZ.getUiActions().LJ.invoke(data);
                    }
                }));
            } else {
                Intrinsics.checkNotNull(viewGroup);
                Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
                infiniBeautyPanelView.LIZ = viewGroup;
            }
            final InfiniBeautyPanelView infiniBeautyPanelView2 = this.d;
            StyleTabLayout styleTabLayout = null;
            if (infiniBeautyPanelView2 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(infiniBeautyPanelView2.LIZ.getContext()), R.layout.__res_0x7f0d1fbb, infiniBeautyPanelView2.LIZ, true);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                infiniBeautyPanelView2.LIZLLL = viewGroup2;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup2 = null;
                }
                final C1390410mB2 c1390410mB2 = new C1390410mB2(viewGroup2, new InterfaceC1390510mBC() { // from class: X.0mB7
                    @Override // X.InterfaceC1390510mBC
                    public final void LIZJ(boolean z) {
                        infiniBeautyPanelView2.LIZJ.LIZIZ.LIZJ(z);
                    }

                    @Override // X.InterfaceC1390510mBC
                    public final void LIZIZ(int i, IntensityChangeState changeState) {
                        Intrinsics.checkNotNullParameter(changeState, "changeState");
                        C1391640mD1 c1391640mD1 = infiniBeautyPanelView2.LJIIJJI;
                        if (c1391640mD1 != null) {
                            LIZ(c1391640mD1, i, changeState);
                        }
                    }

                    @Override // X.InterfaceC1390510mBC
                    public final void LIZ(C1391640mD1 data, int i, IntensityChangeState changeState) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(changeState, "changeState");
                        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("changeItemIntensity: ");
                        sb.append(data.LIZ.getName());
                        sb.append(' ');
                        sb.append(i);
                        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                        if (changeState == IntensityChangeState.CHANGE_START || changeState == IntensityChangeState.CHANGE_FINISH) {
                            infiniBeautyPanelView2.getClass();
                        }
                        if (i == data.LJ.LJII.LIZIZ && changeState != IntensityChangeState.CHANGE_FINISH) {
                            return;
                        }
                        infiniBeautyPanelView2.LIZJ.LIZIZ.LIZ(data, i, changeState);
                    }
                });
                if (c1390410mB2.LIZJ == null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390410mB2.LIZ, R.id.wh6);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    c1390410mB2.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390410mB2.LIZ, R.id.tbd);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    CustomSeekBarView customSeekBarView = (CustomSeekBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    c1390410mB2.LIZLLL = customSeekBarView;
                    if (customSeekBarView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        customSeekBarView = null;
                    }
                    View view2 = c1390410mB2.LIZJ;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        view2 = null;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.__res_0x7f06112d);
                    View view3 = c1390410mB2.LIZJ;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        view3 = null;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view3.getContext(), R.color.__res_0x7f061bb4);
                    View view4 = c1390410mB2.LIZJ;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        view4 = null;
                    }
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view4.getContext(), R.color.__res_0x7f061c27);
                    customSeekBarView.q = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    customSeekBarView.r = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
                    customSeekBarView.f13193t = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23;
                    customSeekBarView.LIZJ(false);
                    CustomSeekBarView customSeekBarView2 = c1390410mB2.LIZLLL;
                    if (customSeekBarView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        customSeekBarView2 = null;
                    }
                    customSeekBarView2.setDefaultCircleConfig(R.color.white);
                    CustomSeekBarView customSeekBarView3 = c1390410mB2.LIZLLL;
                    if (customSeekBarView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        customSeekBarView3 = null;
                    }
                    customSeekBarView3.setSuggestCircleColor(R.color.white);
                    CustomSeekBarView customSeekBarView4 = c1390410mB2.LIZLLL;
                    if (customSeekBarView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        customSeekBarView4 = null;
                    }
                    customSeekBarView4.setContentDescription("强度滑杆");
                    CustomSeekBarView customSeekBarView5 = c1390410mB2.LIZLLL;
                    if (customSeekBarView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                        customSeekBarView5 = null;
                    }
                    customSeekBarView5.setOnLevelChangeListener(new InterfaceC1390710mBW() { // from class: X.0mB3
                        @Override // X.InterfaceC1390710mBW
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC1390710mBW
                        public final void LIZJ() {
                            c1390410mB2.LIZIZ.LIZIZ(-1, IntensityChangeState.CHANGE_START);
                        }

                        @Override // X.InterfaceC1390710mBW
                        public final void LIZ(int i) {
                            c1390410mB2.LIZIZ.LIZIZ(i, IntensityChangeState.CHANGE_FINISH);
                        }

                        @Override // X.InterfaceC1390710mBW
                        public final void LIZLLL(int i) {
                            c1390410mB2.LIZIZ.LIZIZ(i, IntensityChangeState.CHANGE_ING);
                        }
                    });
                }
                infiniBeautyPanelView2.LJ = c1390410mB2;
                ViewGroup viewGroup3 = infiniBeautyPanelView2.LIZLLL;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup3 = null;
                }
                final C1390330mAu c1390330mAu = new C1390330mAu(viewGroup3, new InterfaceC1390550mBG() { // from class: X.0mAz
                    @Override // X.InterfaceC1390550mBG
                    public final void LIZIZ() {
                        C1391680mD5 c1391680mD5;
                        InfiniBeautyPanelView infiniBeautyPanelView3 = infiniBeautyPanelView2;
                        if (Intrinsics.areEqual(infiniBeautyPanelView3.LJII, C1390450mB6.LIZ) && (c1391680mD5 = infiniBeautyPanelView3.LJIIIIZZ) != null) {
                            infiniBeautyPanelView3.LIZ(c1391680mD5, false);
                        }
                    }

                    @Override // X.InterfaceC1390550mBG
                    public final void LIZ(C1391680mD5 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        infiniBeautyPanelView2.LIZJ.LIZJ.LIZ(data);
                        infiniBeautyPanelView2.LIZ(data, false);
                    }
                });
                if (c1390330mAu.LIZJ == null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390330mAu.LIZ, R.id.xof);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    c1390330mAu.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390330mAu.LIZ, R.id.dii);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    c1390330mAu.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390330mAu.LIZ, R.id.av__res_0x7f0a0a11);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                    c1390330mAu.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390330mAu.LIZ, R.id._1xd_res_0x7f0ab570);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                    c1390330mAu.LJFF = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390330mAu.LIZ, R.id.wn6);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
                    c1390330mAu.LJI = (StyleTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                    View view5 = c1390330mAu.LJ;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("backView");
                        view5 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0mB4
                        @Override // X.AbstractViewOnClickListenerC693200R0x
                        public final void LIZ(View view6) {
                            c1390330mAu.LIZIZ.LIZIZ();
                        }
                    });
                }
                infiniBeautyPanelView2.LJFF = c1390330mAu;
                ViewGroup viewGroup4 = infiniBeautyPanelView2.LIZLLL;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup4 = null;
                }
                C1390320mAt c1390320mAt = new C1390320mAt(viewGroup4, new InterfaceC1390530mBE() { // from class: X.0mB9
                    @Override // X.InterfaceC1390530mBE
                    public final void LIZIZ(C1391640mD1 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        infiniBeautyPanelView2.LIZJ.LIZLLL.LIZIZ(data);
                    }

                    @Override // X.InterfaceC1390530mBE
                    public final void LIZ(C1391640mD1 data) {
                        Intrinsics.checkNotNullParameter(data, "data");
                        InfiniBeautyPanelView infiniBeautyPanelView3 = infiniBeautyPanelView2;
                        infiniBeautyPanelView3.getClass();
                        if (data.LJ.LIZLLL) {
                            if (data.LJIILL() && data.LJ.LIZ) {
                                return;
                            }
                            infiniBeautyPanelView3.LJIIJ = data;
                            infiniBeautyPanelView3.LIZJ.LIZLLL.LIZ(data);
                        }
                    }
                });
                if (c1390320mAt.LIZJ == null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390320mAt.LIZ, R.id.wmz);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
                    c1390320mAt.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390320mAt.LIZ, R.id.wq4);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
                    c1390320mAt.LIZLLL = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1390320mAt.LIZ, R.id.wmn);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
                    c1390320mAt.LJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                    RecyclerView recyclerView = c1390320mAt.LIZLLL;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("topRecyclerview");
                        recyclerView = null;
                    }
                    recyclerView.setAdapter((RecyclerView.Adapter) c1390320mAt.LJIIIIZZ.getValue());
                    Context context = recyclerView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    recyclerView.setLayoutManager(new CenterLayoutManager(context));
                    recyclerView.addItemDecoration(new C2250108ky(c1390320mAt.LIZ() / 2, c1390320mAt.LIZ()));
                    RecyclerView recyclerView2 = c1390320mAt.LJ;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("childRecyclerView");
                        recyclerView2 = null;
                    }
                    recyclerView2.setAdapter((RecyclerView.Adapter) c1390320mAt.LJII.getValue());
                    Context context2 = recyclerView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    recyclerView2.setLayoutManager(new CenterLayoutManager(context2));
                    recyclerView2.addItemDecoration(new C2250108ky(c1390320mAt.LIZ() / 2, c1390320mAt.LIZ()));
                }
                infiniBeautyPanelView2.LJI = c1390320mAt;
                ViewGroup viewGroup5 = infiniBeautyPanelView2.LIZLLL;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup5 = null;
                }
                new C1391310mCU(viewGroup5, infiniBeautyPanelView2.LIZJ.LIZ);
                infiniBeautyPanelView2.LJIILIIL = true;
            }
            InfiniBeautyPanelView infiniBeautyPanelView3 = this.d;
            if (infiniBeautyPanelView3 != null && infiniBeautyPanelView3.LJ != null) {
                C1390330mAu c1390330mAu2 = infiniBeautyPanelView3.LJFF;
                if (c1390330mAu2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("beautyTitleBar");
                    c1390330mAu2 = null;
                }
                c1390330mAu2.LIZ();
                C698360RKt c698360RKtLIZ = infiniBeautyPanelView3.LIZIZ.LIZ();
                if (c698360RKtLIZ != null) {
                    final C1390330mAu c1390330mAu3 = infiniBeautyPanelView3.LJFF;
                    if (c1390330mAu3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("beautyTitleBar");
                        c1390330mAu3 = null;
                    }
                    final List<C1391680mD5> data = c698360RKtLIZ.LIZ;
                    c1390330mAu3.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (c1390330mAu3.LIZJ != null && !data.isEmpty()) {
                        if (data.size() == 1) {
                            StyleTabLayout styleTabLayout2 = c1390330mAu3.LJI;
                            if (styleTabLayout2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout2 = null;
                            }
                            styleTabLayout2.setHideIndicatorView(true);
                            StyleTabLayout styleTabLayout3 = c1390330mAu3.LJI;
                            if (styleTabLayout3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout3 = null;
                            }
                            styleTabLayout3.setTabMode(1);
                        } else {
                            StyleTabLayout styleTabLayout4 = c1390330mAu3.LJI;
                            if (styleTabLayout4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout4 = null;
                            }
                            styleTabLayout4.setHideIndicatorView(false);
                            StyleTabLayout styleTabLayout5 = c1390330mAu3.LJI;
                            if (styleTabLayout5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout5 = null;
                            }
                            styleTabLayout5.setTabMode(0);
                        }
                        StyleTabLayout styleTabLayout6 = c1390330mAu3.LJI;
                        if (styleTabLayout6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout6 = null;
                        }
                        styleTabLayout6.setOnTabClickListener(new InterfaceC1367340lZp() { // from class: X.0mAx
                            @Override // X.InterfaceC1367340lZp
                            public final void LIZ(C1374850llw c1374850llw) {
                                c1374850llw.LIZIZ();
                                C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.getOrNull(data, c1374850llw.LIZLLL);
                                if (c1391680mD5 != null) {
                                    c1390330mAu3.LIZIZ.LIZ(c1391680mD5);
                                }
                            }
                        });
                        StyleTabLayout styleTabLayout7 = c1390330mAu3.LJI;
                        if (styleTabLayout7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout7 = null;
                        }
                        styleTabLayout7.removeAllTabs();
                        for (C1391680mD5 c1391680mD5 : data) {
                            StyleTabLayout styleTabLayout8 = c1390330mAu3.LJI;
                            if (styleTabLayout8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout8 = null;
                            }
                            Context context3 = styleTabLayout8.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(context3);
                            c1369710ldeLIZ.setText(c1391680mD5.LIZ.LIZ);
                            c1369710ldeLIZ.f = 17.0f;
                            c1369710ldeLIZ.g = 17.0f;
                            c1369710ldeLIZ.setSelectColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f061b09));
                            c1369710ldeLIZ.setUnSelectColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f061b0b));
                            StyleTabLayout styleTabLayout9 = c1390330mAu3.LJI;
                            if (styleTabLayout9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout9 = null;
                            }
                            C1374850llw c1374850llwNewTab = styleTabLayout9.newTab();
                            c1374850llwNewTab.LJ = c1369710ldeLIZ;
                            c1374850llwNewTab.LIZJ();
                            StyleTabLayout styleTabLayout10 = c1390330mAu3.LJI;
                            if (styleTabLayout10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                                styleTabLayout10 = null;
                            }
                            styleTabLayout10.addTab(c1374850llwNewTab);
                        }
                        StyleTabLayout styleTabLayout11 = c1390330mAu3.LJI;
                        if (styleTabLayout11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout11 = null;
                        }
                        StyleTabLayout styleTabLayout12 = c1390330mAu3.LJI;
                        if (styleTabLayout12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout12 = null;
                        }
                        styleTabLayout11.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(styleTabLayout12.getContext(), R.color.__res_0x7f061b09));
                        Iterator<T> it = data.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                if (((C1391680mD5) next).LJ.LIZ) {
                                    pair = new Pair(next, Integer.valueOf(i));
                                    break;
                                }
                                i = i2;
                            } else {
                                Iterator<T> it2 = data.iterator();
                                if (it2.hasNext()) {
                                    pair = new Pair(it2.next(), 0);
                                }
                            }
                        }
                        StyleTabLayout styleTabLayout13 = c1390330mAu3.LJI;
                        if (styleTabLayout13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            styleTabLayout13 = null;
                        }
                        C1374850llw tabAt = styleTabLayout13.getTabAt(((Number) pair.getSecond()).intValue());
                        if (tabAt != null) {
                            StyleTabLayout styleTabLayout14 = c1390330mAu3.LJI;
                            if (styleTabLayout14 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                            } else {
                                styleTabLayout = styleTabLayout14;
                            }
                            styleTabLayout.selectTab(tabAt);
                            c1390330mAu3.LIZIZ.LIZ((C1391680mD5) pair.getFirst());
                        }
                    }
                }
                infiniBeautyPanelView3.LJIIL = true;
                infiniBeautyPanelView3.LJII = C1390520mBD.LIZ;
            }
        }
        this.f = (TextView) requireViewById(R.id.tv_cancel);
        this.g = (TextView) requireViewById(R.id._4gq_res_0x7f0ac5b9);
        this.j = (FrameLayout) requireViewById(R.id.stc);
        this.k = (TextView) requireViewById(R.id.cg__res_0x7f0a1462);
        this.h = requireViewById(R.id.e1l);
        this.i = (DuxImageView) requireViewById(R.id.nba);
        this.l = (ToolsCustomizedUISeekBar) requireViewById(R.id.xmw);
        this.f3304m = (TextView) requireViewById(R.id.w6h);
        this.n = (TextView) requireViewById(R.id.ygy);
        this.p = requireViewById(R.id.e1r);
        this.o = requireViewById(R.id.e2i);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373580ljt) obj).LIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 659), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373580ljt) obj).LIZIZ);
            }
        }, null, new ALambdaS913S0100000_29(this, 660), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373580ljt) obj).LIZJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 661), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1373580ljt) obj).LIZLLL);
            }
        }, null, new ALambdaS913S0100000_29(this, 662), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373580ljt) obj).LJ;
            }
        }, null, new ALambdaS913S0100000_29(this, 655), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373580ljt) obj).LJFF);
            }
        }, null, new ALambdaS913S0100000_29(this, 656), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1373580ljt) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(this, 657), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelScene$initView$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1373580ljt) obj).LJI);
            }
        }, null, new ALambdaS913S0100000_29(this, 658), 2, null);
        TextView textView = this.f;
        if (textView != null) {
            C1373670lk2.LIZLLL(textView, new ALambdaS860S0100000_29(this, 823));
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            C1373670lk2.LIZLLL(textView2, new ALambdaS860S0100000_29(this, 824));
        }
        View view6 = this.h;
        if (view6 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view6, new ATListenerS635S0100000_29(this, 13));
        }
        FrameLayout frameLayout = this.j;
        if (frameLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, new View.OnTouchListener() { // from class: X.0mBH
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view7, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        TextView textView3 = this.k;
        if (textView3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView3, new ATListenerS635S0100000_29(this, 14));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.l;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setDefaultAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(43), 128, 872415231, 0, C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(0), 0.0f, 0.0f, false, 123983));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.l;
        if (toolsCustomizedUISeekBar2 != null) {
            toolsCustomizedUISeekBar2.setPauseAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(44), 255, 872415231, 0, C1098904Bk.LIZIZ(6), C1098904Bk.LIZIZ(6), 0.0f, 0.0f, false, 123983));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.l;
        if (toolsCustomizedUISeekBar3 != null) {
            toolsCustomizedUISeekBar3.setDraggingAnimateState(new ToolsSeekBarAnimateState(0.0f, 0.0f, 0L, 0, C1098904Bk.LIZIZ(10), C1098904Bk.LIZIZ(10), 0, C1098904Bk.LIZIZ(53), 204, ToolsSeekBarAnimateState.LJIJ, 0, C1098904Bk.LIZIZ(8), C1098904Bk.LIZIZ(15), 0.0f, C1098904Bk.LIZIZ(0), false, 74831));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar4 = this.l;
        if (toolsCustomizedUISeekBar4 != null) {
            toolsCustomizedUISeekBar4.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0lk7
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i3, boolean z) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    this.a.getUiActions().LJIIIZ.invoke(Boolean.TRUE);
                }

                @Override // X.AbstractC677700QbN
                public final void LIZ(float f) {
                    this.a.getUiActions().LJIIJ.invoke(Integer.valueOf((int) (f * this.a.getUiStates().getState().LIZLLL)));
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    this.a.getUiActions().LJIIIZ.invoke(Boolean.FALSE);
                }
            });
        }
    }

    public C1390310mAs(InfiniBeautyContext beautyContext, C698380RKv dataManager, C1391150mCE viewConfig) {
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        this.a = beautyContext;
        this.b = dataManager;
        this.c = viewConfig;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e01, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
