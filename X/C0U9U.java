package X;

import X.C0U9W;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.VideoCoverEditUsePixelTemplateAB;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.views.FeelTouchConstraintLayout;
import com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent;
import com.vivo.push.BuildConfig;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0U9U, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9U extends UIScene<C0U9W, C739830StO> {
    public CoverTemplateComponent a;
    public CoverTextRootComponent b;
    public NewCoverTextRootComponent c;
    public View d;
    public DuxTabLayout.Tab e;
    public DuxTabLayout.Tab f;
    public DuxTabLayout.Tab g;
    public View h;
    public View i;
    public FeelTouchConstraintLayout j;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        FeelTouchConstraintLayout feelTouchConstraintLayout;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2274291DtI.LIZIZ(this, false, new ALambdaS901S0100000_17(this, 447), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS902S0100000_18(this, 497));
        view.getLayoutParams().height = getUiStates().getState().LIZ;
        this.j = (FeelTouchConstraintLayout) findViewById(R.id.fc_);
        this.d = findViewById(R.id.icg);
        this.h = findViewById(R.id.fcs);
        DuxTabLayout duxTabLayout = (DuxTabLayout) findViewById(R.id.icf);
        if (duxTabLayout != null) {
            CoverFusionExperiment coverFusionExperiment = CoverFusionExperiment.INSTANCE;
            if (coverFusionExperiment.coverEditEnable()) {
                duxTabLayout.setTabPaddingStart(0);
                duxTabLayout.setTabPaddingEnd(0);
                duxTabLayout.setBackgroundResource(R.drawable.__res_0x7f0816cb);
                i = R.layout.__res_0x7f0d1dd0;
            } else {
                i = R.layout.__res_0x7f0d1dcf;
            }
            DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(i);
            tabLJIIJJI.LIZIZ(R.string.__res_0x7f117188);
            duxTabLayout.LIZJ(tabLJIIJJI, 0, true);
            this.e = tabLJIIJJI;
            DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout.LJIIJJI(i);
            tabLJIIJJI2.LIZIZ(R.string.__res_0x7f11719b);
            duxTabLayout.LIZJ(tabLJIIJJI2, 1, false);
            this.f = tabLJIIJJI2;
            if (coverFusionExperiment.coverEditEnable()) {
                this.g = this.e;
            }
            duxTabLayout.setOnTabClickListener(new InterfaceC1229990i0I() { // from class: X.0U9V
                @Override // X.InterfaceC1229990i0I
                public final void LIZ(DuxTabLayout.Tab tab) {
                    if (!Intrinsics.areEqual(this.LIZ.g, tab) && tab != null) {
                        tab.LIZ();
                    }
                }
            });
            duxTabLayout.LIZIZ(new C1CUO() { // from class: X.0U9T
                @Override // X.C1CUO
                public final void LIZIZ(DuxTabLayout.Tab tab) {
                    Intrinsics.checkNotNullParameter(tab, "tab");
                }

                @Override // X.C1CUO
                public final void LIZ(DuxTabLayout.Tab tab) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    View customView = tab.getCustomView();
                    if (customView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.s28)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
                    }
                }

                @Override // X.C1CUO
                public final void LIZJ(DuxTabLayout.Tab tab) {
                    String str;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    Intrinsics.checkNotNullParameter(tab, "tab");
                    View customView = tab.getCustomView();
                    if (customView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.s28)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(true);
                    }
                    C0U9U c0u9u = this.LIZ;
                    c0u9u.g = tab;
                    if (Intrinsics.areEqual(tab, c0u9u.e)) {
                        CoverTemplateComponent coverTemplateComponent = c0u9u.a;
                        if (coverTemplateComponent != null) {
                            if (!coverTemplateComponent.a.isAdded(coverTemplateComponent.B0())) {
                                C1382280lxv.LIZ(coverTemplateComponent.a, coverTemplateComponent.c, coverTemplateComponent.B0(), "CoverTemplateComponent");
                            }
                            coverTemplateComponent.a.show(coverTemplateComponent.B0());
                        }
                        if (VideoCoverEditUsePixelTemplateAB.LIZ() && c0u9u.getUiActions().LIZIZ.invoke().booleanValue()) {
                            NewCoverTextRootComponent newCoverTextRootComponent = c0u9u.c;
                            if (newCoverTextRootComponent != null) {
                                newCoverTextRootComponent.hidePanel();
                            }
                        } else {
                            CoverTextRootComponent coverTextRootComponent = c0u9u.b;
                            if (coverTextRootComponent != null) {
                                coverTextRootComponent.hidePanel();
                            }
                        }
                        str = "template";
                    } else if (Intrinsics.areEqual(c0u9u.g, c0u9u.f)) {
                        if (VideoCoverEditUsePixelTemplateAB.LIZ() && c0u9u.getUiActions().LIZIZ.invoke().booleanValue()) {
                            CoverTextRootComponent coverTextRootComponent2 = c0u9u.b;
                            if (coverTextRootComponent2 != null) {
                                coverTextRootComponent2.hidePanel();
                            }
                            NewCoverTextRootComponent newCoverTextRootComponent2 = c0u9u.c;
                            if (newCoverTextRootComponent2 != null) {
                                newCoverTextRootComponent2.LJJLIIIJ();
                            }
                        } else {
                            NewCoverTextRootComponent newCoverTextRootComponent3 = c0u9u.c;
                            if (newCoverTextRootComponent3 != null) {
                                newCoverTextRootComponent3.hidePanel();
                            }
                            CoverTextRootComponent coverTextRootComponent3 = c0u9u.b;
                            if (coverTextRootComponent3 != null) {
                                coverTextRootComponent3.LJJLIIIJ();
                            }
                        }
                        CoverTemplateComponent coverTemplateComponent2 = c0u9u.a;
                        if (coverTemplateComponent2 != null && coverTemplateComponent2.a.isAdded(coverTemplateComponent2.B0())) {
                            coverTemplateComponent2.a.hide(coverTemplateComponent2.B0());
                        }
                        str = "text";
                    } else {
                        str = "";
                    }
                    c0u9u.getUiActions().LIZJ.invoke(str, Boolean.FALSE);
                }
            });
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9W) obj).LIZIZ;
            }
        }, null, AFLambdaS375S0000000_18.get$arr$(204), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootScene$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0U9W) obj).LIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 501), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootScene$initEvent$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9W) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 502), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootScene$initEvent$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9W) obj).LIZLLL;
            }
        }, null, new ALambdaS902S0100000_18(this, 503), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootScene$initEvent$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9W) obj).LJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 498), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootScene$initEvent$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9W) obj).LJFF;
            }
        }, null, new ALambdaS902S0100000_18(this, 499), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootScene$initEvent$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0U9W) obj).LJI;
            }
        }, null, new ALambdaS902S0100000_18(this, LivePhotoEditExperiments.DEFAULT), 2, null);
        if (CoverFusionExperiment.INSTANCE.coverEditEnable() && (feelTouchConstraintLayout = this.j) != null) {
            feelTouchConstraintLayout.setOnScrollListener(new ALambdaS902S0100000_18(this, BuildConfig.VERSION_CODE));
        }
        getUiActions().LIZJ.invoke("template", Boolean.TRUE);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d95, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.i = viewGroup;
        return viewGroup;
    }
}
