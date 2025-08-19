package com.bytedance.android.livesdk.castscreen.bytecast;

import X.C1611150rv4;
import X.InterfaceC1620900sAn;
import android.os.SystemClock;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastPlayInfo;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIHelper;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS6S0000200_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveByteCastManager {
    public static long LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(63));
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static final class GlobalPlayListener implements ILiveCastSourceUIPlayerListener {
        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onLoading() {
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onPlayerDeviceChanged(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
            Intrinsics.checkNotNullParameter(iLiveCastSourceUIDevice, "changedDevice");
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onResolutionChanged(LiveCastResolutionInfo liveCastResolutionInfo) {
            ILiveCastSourceUIPlayerListener.CC.$default$onResolutionChanged(this, liveCastResolutionInfo);
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onStopPlay() {
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onSwitchDecodeTypeResult(int i) {
            ILiveCastSourceUIPlayerListener.CC.$default$onSwitchDecodeTypeResult(this, i);
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final /* synthetic */ void onVideoSwitched(String str, String str2, boolean z, int i) {
            ILiveCastSourceUIPlayerListener.CC.$default$onVideoSwitched(this, str, str2, z, i);
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onComplete() {
            Lazy lazy = LiveByteCastManager.LIZIZ;
            LiveByteCastManager.LIZJ(AFLambdaS299S0000000_3.get$arr$(60));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPaused() {
            Lazy lazy = LiveByteCastManager.LIZIZ;
            LiveByteCastManager.LIZJ(AFLambdaS299S0000000_3.get$arr$(61));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPlay() {
            Lazy lazy = LiveByteCastManager.LIZIZ;
            LiveByteCastManager.LIZJ(AFLambdaS299S0000000_3.get$arr$(62));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPositionUpdate(long j, long j2) {
            Lazy lazy = LiveByteCastManager.LIZIZ;
            LiveByteCastManager.LIZJ(new ALambdaS6S0000200_3(j2, j, 3));
        }

        @Override // com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIPlayerListener
        public final void onPlayError(int i, final int i2, final String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            Lazy lazy = LiveByteCastManager.LIZIZ;
            LiveByteCastManager.LIZJ(new Function0<Unit>() { // from class: com.bytedance.android.livesdk.castscreen.bytecast.LiveByteCastManager$GlobalPlayListener$onPlayError$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Lazy lazy2 = LiveByteCastManager.LIZIZ;
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static boolean LIZ() {
        IHostLiveByteCast iHostLiveByteCastLIZLLL = LIZLLL();
        if (iHostLiveByteCastLIZLLL != null) {
            return iHostLiveByteCastLIZLLL.castEnabled();
        }
        return false;
    }

    public static IHostLiveByteCast LIZLLL() {
        return (IHostLiveByteCast) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        InterfaceC1620900sAn sceneState;
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null && (sceneState = iLiveExpMiddlewareService.getSceneState(null, C1611150rv4.LJ)) != null && sceneState.LIZ()) {
            return true;
        }
        return false;
    }

    public static void LJFF() {
        IHostLiveByteCast iHostLiveByteCastLIZLLL;
        IHostLiveByteCast iHostLiveByteCastLIZLLL2 = LIZLLL();
        if (iHostLiveByteCastLIZLLL2 != null && iHostLiveByteCastLIZLLL2.enableCastPreSearch()) {
            if (!LIZIZ() || ((iHostLiveByteCastLIZLLL = LIZLLL()) != null && iHostLiveByteCastLIZLLL.isCasting())) {
                IHostLiveByteCast iHostLiveByteCastLIZLLL3 = LIZLLL();
                if (iHostLiveByteCastLIZLLL3 != null && iHostLiveByteCastLIZLLL3.isCasting()) {
                    return;
                }
                IHostLiveByteCast iHostLiveByteCastLIZLLL4 = LIZLLL();
                if (iHostLiveByteCastLIZLLL4 != null) {
                    iHostLiveByteCastLIZLLL4.stopSearchDevice();
                }
                LIZ = -1L;
            }
        }
    }

    public static void LIZJ(Function0 block) {
        String videoId;
        LiveCastPlayInfo castingPlayInfo;
        Intrinsics.checkNotNullParameter(block, "block");
        IHostLiveByteCast iHostLiveByteCastLIZLLL = LIZLLL();
        if (iHostLiveByteCastLIZLLL != null && (castingPlayInfo = iHostLiveByteCastLIZLLL.getCastingPlayInfo()) != null) {
            videoId = castingPlayInfo.getVideoId();
        } else {
            videoId = null;
        }
        if (Intrinsics.areEqual(videoId, (Object) null)) {
            block.invoke();
        }
    }

    public static void LJ(DataCenter dataCenter) {
        IHostLiveByteCast iHostLiveByteCastLIZLLL = LIZLLL();
        if (iHostLiveByteCastLIZLLL == null || !iHostLiveByteCastLIZLLL.enableCastPreSearch() || LIZIZ() || SystemClock.uptimeMillis() - LIZ < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return;
        }
        LIZ = SystemClock.uptimeMillis();
        if (LiveByteCastUIHelper.LIZ(dataCenter)) {
            if (LIZJ.compareAndSet(false, true)) {
                IHostLiveByteCast iHostLiveByteCastLIZLLL2 = LIZLLL();
                if (iHostLiveByteCastLIZLLL2 != null) {
                    iHostLiveByteCastLIZLLL2.initCastUI();
                }
                IHostLiveByteCast iHostLiveByteCastLIZLLL3 = LIZLLL();
                if (iHostLiveByteCastLIZLLL3 != null) {
                    iHostLiveByteCastLIZLLL3.addGlobalPlayListener(new GlobalPlayListener());
                }
            }
            IHostLiveByteCast iHostLiveByteCastLIZLLL4 = LIZLLL();
            if (iHostLiveByteCastLIZLLL4 != null) {
                iHostLiveByteCastLIZLLL4.preSearchDevice();
            }
        }
    }
}
