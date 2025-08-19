package X;

import Y.ACListenerS40S0100000_2;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1945507cw extends LiveWidget implements Observer<KVData> {
    public static final /* synthetic */ int f = 0;
    public InterfaceC1945607cx a;
    public ConstraintLayout b;
    public ConstraintLayout c;
    public ConstraintLayout d;
    public HSImageView e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3dd4;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        dataCenter.removeObserver("data_is_portrait", this);
    }

    public final void hide() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && this.contentView != null) {
            viewGroup.setVisibility(8);
            this.contentView.setVisibility(8);
        }
    }

    public final void Jg() {
        DataCenter dataCenter = this.dataCenter;
        IRoom iRoom = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        }
        if (C1946007d1.LIZ(iRoom) && this.containerView != null && this.contentView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(OfflineImageUtils.getWebpUri("/slide/ttlive_landscape_slide_guide.webp"));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            HSImageView hSImageView = this.e;
            if (hSImageView != null) {
                hSImageView.setController(abstractDraweeControllerBuild);
            }
            this.containerView.setVisibility(0);
            this.contentView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.containerView, new ACListenerS40S0100000_2(this, 804));
            SPHelper.getSp().edit().putBoolean("live.key.LIVE_LANDSCAPE_SLIDE_GUIDE", true).apply();
            if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
                SPHelper.getSp().edit().putBoolean("live.key.LIVE_LANDSCAPE_SLIDE_GUIDE_EXT", true).apply();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1945607cx interfaceC1945607cx;
        Float fValueOf;
        Float fValueOf2;
        super.onCreate();
        C1945907d0 c1945907d0 = InterfaceC1945607cx.LIZ;
        int iLIZLLL = LiveLandscapeSlideConfig.LIZIZ.LIZLLL();
        c1945907d0.getClass();
        if (iLIZLLL != 1) {
            if (iLIZLLL != 2) {
                interfaceC1945607cx = new InterfaceC1945607cx() { // from class: X.07cy
                    @Override // X.InterfaceC1945607cx
                    public final float LIZ() {
                        return 1.0f;
                    }

                    @Override // X.InterfaceC1945607cx
                    public final float LIZIZ() {
                        return 1.0f;
                    }

                    @Override // X.InterfaceC1945607cx
                    public final float LIZJ() {
                        return 1.0f;
                    }
                };
            } else {
                interfaceC1945607cx = new InterfaceC1945607cx() { // from class: X.07cy
                    @Override // X.InterfaceC1945607cx
                    public final float LIZ() {
                        return 1.0f;
                    }

                    @Override // X.InterfaceC1945607cx
                    public final float LIZIZ() {
                        return 1.0f;
                    }

                    @Override // X.InterfaceC1945607cx
                    public final float LIZJ() {
                        return 1.0f;
                    }
                };
            }
        } else {
            interfaceC1945607cx = new InterfaceC1945607cx() { // from class: X.07cz
                @Override // X.InterfaceC1945607cx
                public final float LIZ() {
                    return 2.0f;
                }

                @Override // X.InterfaceC1945607cx
                public final float LIZIZ() {
                    return 6.0f;
                }

                @Override // X.InterfaceC1945607cx
                public final float LIZJ() {
                    return 2.0f;
                }
            };
        }
        this.a = interfaceC1945607cx;
        this.b = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0_e_res_0x7f0ab1aa);
        this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0_f_res_0x7f0ab1ab);
        this.d = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0_g_res_0x7f0ab1ac);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0___res_0x7f0ab1a5);
        ConstraintLayout constraintLayout = this.b;
        InterfaceC1945607cx interfaceC1945607cx2 = this.a;
        Float fValueOf3 = null;
        if (interfaceC1945607cx2 != null) {
            fValueOf = Float.valueOf(interfaceC1945607cx2.LIZ());
        } else {
            fValueOf = null;
        }
        Ig(constraintLayout, fValueOf);
        ConstraintLayout constraintLayout2 = this.c;
        InterfaceC1945607cx interfaceC1945607cx3 = this.a;
        if (interfaceC1945607cx3 != null) {
            fValueOf2 = Float.valueOf(interfaceC1945607cx3.LIZIZ());
        } else {
            fValueOf2 = null;
        }
        Ig(constraintLayout2, fValueOf2);
        ConstraintLayout constraintLayout3 = this.d;
        InterfaceC1945607cx interfaceC1945607cx4 = this.a;
        if (interfaceC1945607cx4 != null) {
            fValueOf3 = Float.valueOf(interfaceC1945607cx4.LIZJ());
        }
        Ig(constraintLayout3, fValueOf3);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        dataCenter.observe("data_is_portrait", this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getData(null), Boolean.TRUE)) {
            hide();
        }
    }

    public static void Ig(ConstraintLayout constraintLayout, Float f2) {
        if (constraintLayout != null && f2 != null && (constraintLayout.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.weight = f2.floatValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams2);
        }
    }
}
