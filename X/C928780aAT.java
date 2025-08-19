package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.experiment.VideoSurfaceStackTraceExp;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.reflect.Field;

/* renamed from: X.0aAT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928780aAT {
    public static Rect LIZIZ(View view) {
        if (view instanceof SurfaceView) {
            try {
                Field declaredField = SurfaceView.class.getDeclaredField("mRTLastReportedPosition");
                declaredField.setAccessible(true);
                return (Rect) declaredField.get(view);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.ba.vid167", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static void LIZ(boolean z, final BaseFeedPlayerView baseFeedPlayerView, int i, FeedItemFragmentVM feedItemFragmentVM, final Context context) {
        if (baseFeedPlayerView != null && baseFeedPlayerView.LJIIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoViewHolder.doSurfaceViewSelect ");
            sb.append(z);
            sb.append(", position = ");
            sb.append(i);
            CrashlyticsWrapper.log(3, "SurfaceView", StringBuilderCache.release(sb));
            if (z) {
                baseFeedPlayerView.onSelected(true);
                if (feedItemFragmentVM != null) {
                    feedItemFragmentVM.e6.setValue(Boolean.TRUE);
                    return;
                }
                return;
            }
            if (feedItemFragmentVM != null) {
                feedItemFragmentVM.e6.setValue(Boolean.FALSE);
            }
            baseFeedPlayerView.onSelected(false);
            if (PlayerSettingCenter.isSurfaceViewEnableNewScrolling()) {
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VideoItemSurfaceViewHelper_doSurfaceViewSelect_handler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0aAU
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    Rect rectLIZIZ;
                    BaseFeedPlayerView baseFeedPlayerView2 = baseFeedPlayerView;
                    Context context2 = context;
                    View videoView = baseFeedPlayerView2.getVideoView();
                    if (videoView != 0 && (rectLIZIZ = C928780aAT.LIZIZ(videoView)) != null && rectLIZIZ.centerX() < ScreenUtils.getScreenWidth(context2)) {
                        CrashlyticsWrapper.log(3, "SurfaceView", "abnormal case, unselected SurfaceView still on screen, try set gone/visible");
                        if (((Boolean) VideoSurfaceStackTraceExp.LIZ.getValue()).booleanValue()) {
                            if (videoView instanceof InterfaceC1670780tTF) {
                                InterfaceC1670780tTF interfaceC1670780tTF = (InterfaceC1670780tTF) videoView;
                                interfaceC1670780tTF.Nd(8, "IDyLogVideoView");
                                interfaceC1670780tTF.Nd(0, "IDyLogVideoView");
                                return;
                            } else {
                                videoView.setVisibility(8);
                                videoView.setVisibility(0);
                                return;
                            }
                        }
                        videoView.setVisibility(8);
                        videoView.setVisibility(0);
                    }
                }
            }, 100L);
        }
    }
}
