package X;

import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarHelper;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.ProgressBar, type = PlayerViewControl.Type.BOTTOM)
/* renamed from: X.06hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1718106hM extends ReplayProgressBarWidget {
    public final ViewTreeObserverOnGlobalLayoutListenerC1717406hF k = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.06hF
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            final C1718106hM c1718106hM = this.a;
            final ReplaySeekBar replaySeekBarLg = c1718106hM.Lg();
            TimonTransmit.android_view_View_post(replaySeekBarLg, new Runnable() { // from class: X.06fo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!c1718106hM.isAlive()) {
                        return;
                    }
                    C1718106hM c1718106hM2 = c1718106hM;
                    ReplaySeekBar replaySeekBar = replaySeekBarLg;
                    c1718106hM2.getClass();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(replaySeekBar, new int[2]);
                    float fLIZJ = (-r6[0]) + UtilityKotlinExtentionsKt.LIZJ(8);
                    float fLIZJ2 = (C1621630sBy.LJIIJ().widthPixels - r6[0]) - UtilityKotlinExtentionsKt.LIZJ(8);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fullBarSlideLeft:");
                    sb.append(fLIZJ);
                    sb.append(" fullBarSlideRight:");
                    sb.append(fLIZJ2);
                    ALogger.e("VSProgressBarWidget", StringBuilderCache.release(sb));
                    replaySeekBar.setSlideLeft(fLIZJ);
                    replaySeekBar.setSlideRight(fLIZJ2);
                }
            });
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        ViewTreeObserver viewTreeObserver = Lg().getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.k);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (!DataCenterExtensionsKt.LIZ(dataCenter).isMatchEpisode()) {
            final ReplaySeekBar replaySeekBarLg = Lg();
            TimonTransmit.android_view_View_post(replaySeekBarLg, new Runnable() { // from class: X.06hX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Lg().setProgressHeight(C1621630sBy.LIZJ(3.0f));
                    replaySeekBarLg.setSlideStyleDiff(true);
                    ReplaySeekBar replaySeekBar = replaySeekBarLg;
                    replaySeekBar.H1 = true;
                    replaySeekBar.C1 = true;
                    replaySeekBar.L1 = false;
                    replaySeekBar.LJIIL(C1621630sBy.LIZJ(5.0f), C1621630sBy.LIZJ(24.0f));
                    replaySeekBarLg.setProgressSlideHeight(C1621630sBy.LIZJ(16.0f));
                }
            });
            ViewTreeObserver viewTreeObserver = Lg().getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.k);
            }
            ReplayProgressBarHelper replayProgressBarHelperJg = Jg();
            if (replayProgressBarHelperJg != null) {
                replayProgressBarHelperJg.LJIIJ = true;
            }
            ReplayProgressBarHelper replayProgressBarHelperJg2 = Jg();
            if (replayProgressBarHelperJg2 != null) {
                replayProgressBarHelperJg2.LJIIIZ = new InterfaceC1717806hJ() { // from class: X.06hP
                    @Override // X.InterfaceC1717806hJ
                    public final void LIZ() {
                        this.LIZ.Lg().LJIIIZ();
                        UtilityKotlinExtentionsKt.LJIIIIZZ(this.LIZ.Ig());
                        UtilityKotlinExtentionsKt.LJIIIIZZ(this.LIZ.Kg());
                        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.LIZ.dataCenter.hashCode()));
                        if (c1631206KdLIZ != null) {
                            c1631206KdLIZ.LIZIZ(new C1701306ee(true));
                        }
                    }

                    @Override // X.InterfaceC1717806hJ
                    public final void LIZIZ() {
                        this.LIZ.Lg().LJIIJ();
                        UtilityKotlinExtentionsKt.LJIIIZ(this.LIZ.Ig());
                        UtilityKotlinExtentionsKt.LJIIIZ(this.LIZ.Kg());
                        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.LIZ.dataCenter.hashCode()));
                        if (c1631206KdLIZ != null) {
                            c1631206KdLIZ.LIZIZ(new C1701306ee(false));
                        }
                    }
                };
            }
        }
    }
}
