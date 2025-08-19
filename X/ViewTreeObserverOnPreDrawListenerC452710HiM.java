package X;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.guide.configsystem.TSysActivity;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;

/* renamed from: X.0HiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class ViewTreeObserverOnPreDrawListenerC452710HiM implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ DialogInterfaceOnShowListenerC452780HiT b;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showSysDialog]onPreDraw time cost:");
        sb.append(System.currentTimeMillis() - this.b.c.b);
        sb.append(" mNeedDismissAppDialog:");
        sb.append(this.b.c.h);
        C0HZA.LIZIZ("TSysActivity", StringBuilderCache.release(sb));
        this.b.c.n.getClass();
        DialogInterfaceOnShowListenerC452780HiT dialogInterfaceOnShowListenerC452780HiT = this.b;
        TSysActivity tSysActivity = dialogInterfaceOnShowListenerC452780HiT.c;
        if (tSysActivity.h) {
            tSysActivity.LJFF();
        } else {
            tSysActivity.h = true;
            if (dialogInterfaceOnShowListenerC452780HiT.b instanceof C1117090f4C) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TSysActivity$7$1_com_example_ug_explore_api_widget_guide_configsystem_TSysActivity$7$1__onPreDraw$___twin___");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0f94
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.LayoutParams layoutParams;
                        ViewGroup.LayoutParams layoutParams2;
                        final C1117090f4C c1117090f4C = (C1117090f4C) this.a.b.b;
                        c1117090f4C.getClass();
                        try {
                            String strLJJ = c1117090f4C.a.LJJ();
                            if (strLJJ != null && strLJJ.length() > 0) {
                                FrameLayout frameLayout = c1117090f4C.b;
                                if (frameLayout != null) {
                                    frameLayout.setVisibility(0);
                                }
                                FrameLayout frameLayout2 = c1117090f4C.b;
                                if (frameLayout2 != null && (layoutParams2 = frameLayout2.getLayoutParams()) != null) {
                                    layoutParams2.width = c1117090f4C.e;
                                }
                                FrameLayout frameLayout3 = c1117090f4C.b;
                                if (frameLayout3 != null && (layoutParams = frameLayout3.getLayoutParams()) != null) {
                                    layoutParams.height = c1117090f4C.f;
                                }
                                FrameLayout frameLayout4 = c1117090f4C.b;
                                if (frameLayout4 != null) {
                                    frameLayout4.requestLayout();
                                }
                                ISimPlayer iSimPlayerCreatePlayer = ISimPlayerService.Companion.get().createPlayer();
                                c1117090f4C.d = iSimPlayerCreatePlayer;
                                if (iSimPlayerCreatePlayer != null) {
                                    iSimPlayerCreatePlayer.setLoop(false);
                                }
                                FrameLayout frameLayout5 = c1117090f4C.b;
                                if (frameLayout5 != null) {
                                    VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout5, false);
                                    c1117090f4C.c = videoSurfaceHolderImplLJIIJ;
                                    videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.0f96
                                        @Override // X.InterfaceC20176913qO
                                        public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                                        }

                                        @Override // X.InterfaceC20176913qO
                                        public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                        }

                                        @Override // X.InterfaceC20176913qO
                                        public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                                        }

                                        @Override // X.InterfaceC20176913qO
                                        public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                                        }

                                        @Override // X.InterfaceC20176913qO
                                        public final void onSurfaceDestroyed() {
                                            c1117090f4C.getClass();
                                            ALog.d("VideoGuideLayout", "onSurfaceDestroyed is called.");
                                        }

                                        @Override // X.InterfaceC20176913qO
                                        public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                                            onSurfaceDestroyed();
                                        }

                                        @Override // X.InterfaceC20176913qO
                                        public final void onSurfaceAvailable(int i, int i2) {
                                            Surface surface;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("onSurfaceAvailable is called, width=");
                                            sb2.append(i);
                                            sb2.append(", height=");
                                            sb2.append(i2);
                                            ALog.d("VideoGuideLayout", StringBuilderCache.release(sb2));
                                            c1117090f4C.getClass();
                                            C1117090f4C c1117090f4C2 = c1117090f4C;
                                            ISimPlayer iSimPlayer = c1117090f4C2.d;
                                            if (iSimPlayer != null) {
                                                VideoSurfaceHolderImpl videoSurfaceHolderImpl = c1117090f4C2.c;
                                                if (videoSurfaceHolderImpl != null) {
                                                    surface = videoSurfaceHolderImpl.getSurface();
                                                } else {
                                                    surface = null;
                                                }
                                                iSimPlayer.setSurface(surface);
                                            }
                                            String strLJJ2 = c1117090f4C.getConfig().LJJ();
                                            SimDataBuilder simDataBuilder = new SimDataBuilder();
                                            simDataBuilder.setSourceID(strLJJ2);
                                            C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
                                            c20121713hUCreatePlayItem.LIZIZ(strLJJ2);
                                            c20121713hUCreatePlayItem.LIZJ = 0;
                                            PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
                                            playerOptionsBuilderPlayerOptions.setLoop(false);
                                            playerOptionsBuilderPlayerOptions.setStartTime(1);
                                            playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
                                            PlayRequest playRequestBuildPlayRequest = playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildPlayRequest();
                                            ISimPlayer iSimPlayer2 = c1117090f4C.d;
                                            if (iSimPlayer2 != null) {
                                                iSimPlayer2.prepare(playRequestBuildPlayRequest);
                                            }
                                        }

                                        @Override // X.InterfaceC20176913qO
                                        public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                            onSurfaceAvailable(i, i2);
                                        }
                                    });
                                }
                            }
                        } catch (Exception e) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("playMedia exception: ");
                            sb2.append(e.getMessage());
                            ALog.e("VideoGuideLayout", StringBuilderCache.release(sb2));
                        }
                    }
                }, 800L);
            }
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    public ViewTreeObserverOnPreDrawListenerC452710HiM(DialogInterfaceOnShowListenerC452780HiT dialogInterfaceOnShowListenerC452780HiT, View view) {
        this.b = dialogInterfaceOnShowListenerC452780HiT;
        this.a = view;
    }
}
