package com.bytedance.android.live.broadcast.toolbar.item;

import X.C0PLW;
import X.C1566205xx;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.RotateAnimation;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.ICameraInfoService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewReverseCameraItem extends PreviewSimpleToolbarItem {
    public final PreviewWidgetContext L;
    public boolean M;
    public boolean N;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final String LJFF() {
        if (this.L.cl1().getValue().intValue() == 1) {
            return "摄像头已后置";
        }
        return "摄像头已前置";
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final String LJI() {
        if (!this.N) {
            this.N = true;
            if (this.L.cl1().getValue().intValue() == 0) {
                return "切换到前置摄像头，按钮";
            }
        } else if (this.L.cl1().getValue().intValue() == 1) {
            return "切换到前置摄像头，按钮";
        }
        return "切换到后置摄像头，按钮";
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        IBroadcastService iBroadcastService;
        C0PLW liveByteCastSinkService;
        String currentScene;
        String str;
        C0PLW liveByteCastSinkService2;
        if (this.L.gl1().getValue() == LiveMode.VIDEO && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null && liveByteCastSinkService.isConnected()) {
            IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService2 != null && (liveByteCastSinkService2 = iBroadcastService2.getLiveByteCastSinkService()) != null) {
                currentScene = liveByteCastSinkService2.getCurrentScene();
            } else {
                currentScene = null;
            }
            if (Intrinsics.areEqual(currentScene, "external_camera")) {
                str = "相机连接过程中暂不支持设置";
            } else {
                str = "正在使用外接手机摄像头，暂不支持该功能";
            }
            ToastUtil.centerToast(str);
            return;
        }
        super.LJJIFFI();
        int iIntValue = 1 - this.L.cl1().getValue().intValue();
        this.L.cl1().setValue(Integer.valueOf(iIntValue));
        LivePluginProperties.KEY_LIVE_CAMERA_TYPE.LIZJ(Integer.valueOf(iIntValue));
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).monitorPerformance("camera");
        ((ICameraInfoService) C1566205xx.LIZ.LIZIZ(ICameraInfoService.class)).clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewReverseCameraItem(RoomCreateInfo.ConfigItem config, PreviewWidgetContext dataContext) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.L = dataContext;
        this.M = true;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setDuration(300L);
        rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        this.z = rotateAnimation;
        BasePreviewToolbarItem.LJ(this, this.M);
        Disposable disposableSubscribe = ((InterfaceC1616790s4A) dataContext.s.LIZ(dataContext, PreviewWidgetContext.I[15])).onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 277), 157));
        if (disposableSubscribe != null) {
            LIZJ(disposableSubscribe);
        }
    }
}
