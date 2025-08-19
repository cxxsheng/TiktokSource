package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IFragmentDispatcher;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.components.WindowConfig;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333670Cvq {
    public boolean LIZ = true;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public FrameLayout LJ;

    public final void LIZLLL(DialogFragment fragment) {
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FrameLayout frameLayout = this.LJ;
        if (frameLayout != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onViewCreated(fragment, frameLayout);
        }
    }

    public final void LIZIZ(DialogFragment dialogFragment) {
        FrameLayout frameLayout;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        if (dialogFragment != null && (frameLayout = this.LJ) != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onResume(dialogFragment, frameLayout);
        }
        if (this.LIZ) {
            this.LIZIZ = C340310DFq.LIZIZ.isPlaying();
            this.LIZ = false;
        }
        if (this.LIZJ) {
            ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
            if (iLiveCommerceService != null) {
                iLiveCommerceService.pauseReplayVideo();
            }
            if (dialogFragment != null) {
                C340310DFq.LIZIZ.pauseVideoPlaying(this.LJ);
            }
        }
    }

    public final void LIZJ(DialogFragment dialogFragment, Context context) {
        FrameLayout frameLayout;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        if (dialogFragment != null && (frameLayout = this.LJ) != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onStop(dialogFragment, frameLayout);
        }
        if (!this.LIZLLL) {
            C340310DFq.LIZIZ.interruptResumePlayerOnResume(true, context);
        }
    }

    public static void LIZ(DialogFragment dialogFragment, AnchorV4Param anchorV4Param) {
        V4NativeParams nativeParams;
        WindowConfig windowConfig;
        Integer previousLiveWindowMargin;
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService;
        IFragmentDispatcher fragmentDispatcher;
        if (dialogFragment != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (fragmentDispatcher = iAdapterService.getFragmentDispatcher()) != null) {
            fragmentDispatcher.onDestroy(dialogFragment);
        }
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null && (windowConfig = nativeParams.getWindowConfig()) != null && (previousLiveWindowMargin = windowConfig.getPreviousLiveWindowMargin()) != null) {
            int iIntValue = previousLiveWindowMargin.intValue();
            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService2 != null && (liveWindowService = iAdapterService2.getLiveWindowService()) != null) {
                liveWindowService.setFloatWindowBottomMargin(iIntValue);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003f, code lost:
    
        if (r3 != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r3, boolean r4) {
        /*
            r2 = this;
            r2.LIZJ = r3
            boolean r0 = r2.LIZIZ
            if (r0 == 0) goto L3f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "anchor v3 fragment expanded: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " isResumed: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.orhanobut.logger.Logger.d(r1, r0)
            if (r4 == 0) goto L3f
            if (r3 == 0) goto L42
            X.0DFq r1 = X.C340310DFq.LIZIZ
            android.widget.FrameLayout r0 = r2.LJ
            r1.pauseVideoPlaying(r0)
        L2f:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.common.api.ILiveCommerceService> r0 = com.bytedance.android.ec.common.api.ILiveCommerceService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.common.api.ILiveCommerceService r0 = (com.bytedance.android.ec.common.api.ILiveCommerceService) r0
            if (r0 == 0) goto L3e
            r0.pauseReplayVideo()
        L3e:
            return
        L3f:
            if (r3 == 0) goto L4a
            goto L2f
        L42:
            X.0DFq r0 = X.C340310DFq.LIZIZ
            r0.recoverAudio()
            r0.recoverVideo()
        L4a:
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.common.api.ILiveCommerceService> r0 = com.bytedance.android.ec.common.api.ILiveCommerceService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.common.api.ILiveCommerceService r0 = (com.bytedance.android.ec.common.api.ILiveCommerceService) r0
            if (r0 == 0) goto L3e
            r0.resumeReplayVideo()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C333670Cvq.LJ(boolean, boolean):void");
    }
}
