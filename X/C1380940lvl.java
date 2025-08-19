package X;

import X.C1381040lvv;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterialOptiUIScroll;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0lvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380940lvl extends UIScene<C1381040lvv, C764510Ts6> {
    public InfiniThumbnailContainer a;
    public ImageView b;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InfiniThumbnailContainer infiniThumbnailContainer = (InfiniThumbnailContainer) findViewById(R.id.sbd);
        if (infiniThumbnailContainer != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(infiniThumbnailContainer.getRootView(), R.id.h69);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            infiniThumbnailContainer.setFakeItemContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Object systemService = requireActivity().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            infiniThumbnailContainer.setVibrator((Vibrator) systemService);
            if (!QuickSwitchEditMultiMaterial.LIZ()) {
                infiniThumbnailContainer.setSetAlpha(true);
                infiniThumbnailContainer.setInsideEdge(true);
                infiniThumbnailContainer.setStartMargin(16.0f);
                Context context = infiniThumbnailContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                infiniThumbnailContainer.setItemSize((int) UIUtils.dip2Px(context, 40.0f));
            }
            infiniThumbnailContainer.setThumbnailData(getUiActions().LIZ.invoke().LJJIJLIJ());
            infiniThumbnailContainer.setLifeOwner(this);
            infiniThumbnailContainer.setOnImageItemSwapListener(new InterfaceC1380900lvh() { // from class: X.0Ts7
                @Override // X.InterfaceC1380900lvh
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1380900lvh
                public final void LIZ(InterfaceC741680SwN holderPack) {
                    Intrinsics.checkNotNullParameter(holderPack, "holderPack");
                    this.LIZ.getUiActions().LIZLLL.invoke(holderPack);
                }

                @Override // X.InterfaceC1380900lvh
                public final void LIZJ(InterfaceC741680SwN resumePack, int i, int i2) {
                    Intrinsics.checkNotNullParameter(resumePack, "resumePack");
                    int size = this.LIZ.getUiActions().LIZ.invoke().LJJIJLIJ().size();
                    if (i < size && i2 < size) {
                        this.LIZ.getUiActions().LJ.invoke(resumePack, Integer.valueOf(i), Integer.valueOf(i2));
                    }
                }
            });
            infiniThumbnailContainer.setOnActionCallback(new C08PN() { // from class: X.0Ts8
                @Override // X.C08PN
                public final void LIZIZ() {
                    this.LIZ.getUiActions().LJI.invoke();
                }

                @Override // X.C08PN
                public final void LJJJLIIL() {
                    this.LIZ.getUiActions().LJII.invoke();
                }

                @Override // X.C08PN
                public final void LIZ(InterfaceC741680SwN pack) {
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    this.LIZ.getUiActions().LIZIZ.invoke(pack);
                }

                @Override // X.C08PN
                public final void LIZLLL(InterfaceC741680SwN pack) {
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    this.LIZ.getUiActions().LJFF.invoke(pack);
                }

                @Override // X.C08PN
                public final void LIZJ(InfiniThumbnailContainer.DeleteWay deleteWay, InterfaceC741680SwN pack) {
                    Intrinsics.checkNotNullParameter(deleteWay, "deleteWay");
                    Intrinsics.checkNotNullParameter(pack, "pack");
                    this.LIZ.getUiActions().LIZJ.invoke(pack);
                }
            });
        } else {
            infiniThumbnailContainer = null;
        }
        this.a = infiniThumbnailContainer;
        ImageView imageView = (ImageView) findViewById(R.id.skz);
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS16S0200000_2(imageView, this, 1171));
        } else {
            imageView = null;
        }
        this.b = imageView;
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.vhi);
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                layoutParams2.width = -1;
                linearLayout.setGravity(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
                linearLayout.requestLayout();
            }
            RecyclerView recyclerView = (RecyclerView) findViewById(R.id.lit);
            if (recyclerView != null) {
                ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
                layoutParams3.width = -2;
                boolean z = layoutParams3 instanceof LinearLayout.LayoutParams;
                if (z) {
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    if (layoutParams4 != null) {
                        layoutParams4.gravity = 1;
                    }
                    if (z && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams.weight = 0.0f;
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams3);
                recyclerView.requestLayout();
            }
        } else {
            InfiniThumbnailContainer infiniThumbnailContainer2 = this.a;
            if (infiniThumbnailContainer2 != null) {
                infiniThumbnailContainer2.LIZIZ(false);
            }
        }
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1381040lvv) obj).LIZ;
            }
        }), new ALambdaS913S0100000_29(this, 1096));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C1381040lvv) obj).LIZIZ);
            }
        }), new ALambdaS913S0100000_29(this, 1097));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381040lvv) obj).LIZJ);
            }
        }), new ALambdaS913S0100000_29(this, 1098));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381040lvv) obj).LIZLLL);
            }
        }, null, new ALambdaS913S0100000_29(this, 1099), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1381040lvv) obj).LJ);
            }
        }, null, new ALambdaS913S0100000_29(this, 1091), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1381040lvv) obj).LJFF;
            }
        }, null, new ALambdaS913S0100000_29(this, 1092), 2, null);
        if (QuickSwitchEditMultiMaterial.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$13
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Float.valueOf(((C1381040lvv) obj).LJI);
                }
            }, null, new ALambdaS913S0100000_29(this, 1093), 2, null);
        }
        if (QuickSwitchEditMultiMaterialOptiUIScroll.LIZ()) {
            UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$15
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1381040lvv) obj).LJII;
                }
            }, null, new ALambdaS913S0100000_29(this, 1094), 2, null);
            observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.thumb.InfiniNoteThumbnailScene$initEvent$17
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C1381040lvv) obj).LJIIIIZZ;
                }
            }), new ALambdaS913S0100000_29(this, 1095));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e59, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
