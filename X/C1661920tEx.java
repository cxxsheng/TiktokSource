package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.simkit.api.ISimReporterListener;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tEx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661920tEx {
    public static C1661700tEb LIZIZ(Fragment fragment) {
        try {
            return (C1661700tEb) ViewModelProviders.of(fragment).get(C1661700tEb.class);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.pl.sli35", "gvmod", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0tEy] */
    @JvmStatic
    public static C1661680tEZ LIZ(Fragment fragment) {
        final InterfaceC1662260tFV interfaceC1662260tFVCreatePlayer;
        InterfaceC1664750tJW configSetter;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1661700tEb c1661700tEbLIZIZ = LIZIZ(fragment);
        if (c1661700tEbLIZIZ != null && c1661700tEbLIZIZ.a != null) {
            C1661700tEb c1661700tEbLIZIZ2 = LIZIZ(fragment);
            if (c1661700tEbLIZIZ2 == null) {
                return null;
            }
            return c1661700tEbLIZIZ2.a;
        }
        C1661700tEb c1661700tEbLIZIZ3 = LIZIZ(fragment);
        if (c1661700tEbLIZIZ3 != null) {
            final C1661680tEZ c1661680tEZ = new C1661680tEZ();
            InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
            if (interfaceC20056613SvLIZ != null) {
                interfaceC1662260tFVCreatePlayer = interfaceC20056613SvLIZ.createPlayer();
            } else {
                interfaceC1662260tFVCreatePlayer = null;
            }
            c1661680tEZ.LIZ = interfaceC1662260tFVCreatePlayer;
            if (interfaceC1662260tFVCreatePlayer != null) {
                final Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                interfaceC1662260tFVCreatePlayer.LJIIIZ(new C20180613qz(interfaceC1662260tFVCreatePlayer, mapEmptyMap) { // from class: X.13r1
                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPausePlay(String str) {
                        Integer numValueOf;
                        super.onPausePlay(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPausePlay sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZ(4, str);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompletedFirstTime(String str) {
                        Integer numValueOf;
                        super.onPlayCompletedFirstTime(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPlayCompletedFirstTime sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZIZ.LIZIZ(Boolean.TRUE, str);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LJIILL();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayPrepare(String str) {
                        Integer numValueOf;
                        super.onPlayPrepare(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPlayPrepare sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZ(1, str);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LJIJJ();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayRelease(String str) {
                        Integer numValueOf;
                        super.onPlayRelease(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPlayRelease sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LLIZLLLIL();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                    public final void onPreRenderReady(String str) {
                        Integer numValueOf;
                        super.onPreRenderReady(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPreRenderReady sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZ(1, str);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LLJI();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onResumePlay(String str) {
                        Integer numValueOf;
                        super.onResumePlay(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onResumePlay sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZ(3, str);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LIZJ();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompleted(String str) {
                        Integer numValueOf;
                        super.onPlayCompleted(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        Integer numValueOf2 = null;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPlayCompleted sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZJ.LIZIZ(Boolean.TRUE, str);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayCompleted();
                        }
                        Iterator<InterfaceC20181113r4> it2 = c1661680tEZ.LJI.iterator();
                        while (it2.hasNext()) {
                            it2.next().LLILZIL();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV2 != null) {
                            numValueOf2 = Integer.valueOf(interfaceC1662260tFV2.hashCode());
                        }
                        sb2.append(numValueOf2);
                        sb2.append(" onLoopPlay sourceId:");
                        sb2.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlaying(String str) {
                        Integer numValueOf;
                        int i;
                        InterfaceC1343810kxs playState;
                        InterfaceC1662260tFV interfaceC1662260tFV;
                        InterfaceC1343810kxs playState2;
                        super.onPlaying(str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZ.LIZ;
                        Integer numValueOf2 = null;
                        if (interfaceC1662260tFV2 != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV2.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPlaying sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        C1661680tEZ c1661680tEZ2 = c1661680tEZ;
                        if (c1661680tEZ2.LJFF && (interfaceC1662260tFV = c1661680tEZ2.LIZ) != null && (playState2 = interfaceC1662260tFV.getPlayState()) != null && !playState2.isLoading()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("player@");
                            InterfaceC1662260tFV interfaceC1662260tFV3 = c1661680tEZ.LIZ;
                            if (interfaceC1662260tFV3 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1662260tFV3.hashCode());
                            }
                            sb2.append(numValueOf2);
                            sb2.append(" trigger pause onPlaying");
                            ALog.i("slides_clip", StringBuilderCache.release(sb2));
                            InterfaceC1662260tFV interfaceC1662260tFV4 = c1661680tEZ.LIZ;
                            if (interfaceC1662260tFV4 != null) {
                                interfaceC1662260tFV4.pause();
                            }
                        } else {
                            C1661680tEZ c1661680tEZ3 = c1661680tEZ;
                            C1661890tEu c1661890tEu = c1661680tEZ3.LIZLLL;
                            InterfaceC1662260tFV interfaceC1662260tFV5 = c1661680tEZ3.LIZ;
                            if (interfaceC1662260tFV5 != null && (playState = interfaceC1662260tFV5.getPlayState()) != null && playState.isLoading()) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1661890tEu.LIZ(i, str);
                        }
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().onPlaying();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayFailed(String str, MediaError mediaError) {
                        Integer numValueOf;
                        super.onPlayFailed(str, mediaError);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPlayFailed sourceId:");
                        sb.append(str);
                        ALog.e("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZ(6, str);
                        if (mediaError != null) {
                            C1661890tEu c1661890tEu = c1661680tEZ.LIZLLL;
                            c1661890tEu.getClass();
                            c1661890tEu.LJ.LIZIZ(mediaError, str);
                        }
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LJIJ();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayStop(String str, JSONObject jSONObject) {
                        Integer numValueOf;
                        super.onPlayStop(str, jSONObject);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onPlayStop sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        c1661680tEZ.LIZLLL.LIZ.LIZIZ(Boolean.FALSE, str);
                        c1661680tEZ.LIZLLL.LIZ(5, str);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayStop();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onRetryOnError(String str, MediaError mediaError) {
                        Integer numValueOf;
                        super.onRetryOnError(str, mediaError);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onRetryOnError sourceId:");
                        sb.append(str);
                        sb.append(" error:");
                        sb.append(mediaError);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LLJ();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onSeekEnd(String str, boolean z) {
                        Integer numValueOf;
                        super.onSeekEnd(str, z);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onSeekEnd sourceId:");
                        sb.append(str);
                        sb.append(" success:");
                        sb.append(z);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LJIJI();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onBuffering(String str, boolean z) {
                        Integer numValueOf;
                        int i;
                        super.onBuffering(str, z);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        Integer numValueOf2 = null;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onBuffering ");
                        sb.append(z);
                        sb.append(" sourceId:");
                        sb.append(str);
                        sb.append(' ');
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        C1661680tEZ c1661680tEZ2 = c1661680tEZ;
                        if (c1661680tEZ2.LJFF && !z) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("player@");
                            InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZ.LIZ;
                            if (interfaceC1662260tFV2 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1662260tFV2.hashCode());
                            }
                            sb2.append(numValueOf2);
                            sb2.append(" trigger pause onBuffering");
                            ALog.i("slides_clip", StringBuilderCache.release(sb2));
                            InterfaceC1662260tFV interfaceC1662260tFV3 = c1661680tEZ.LIZ;
                            if (interfaceC1662260tFV3 != null) {
                                interfaceC1662260tFV3.pause();
                            }
                        } else {
                            C1661890tEu c1661890tEu = c1661680tEZ2.LIZLLL;
                            if (z) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1661890tEu.LIZ(i, str);
                        }
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().onBuffering();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        Integer numValueOf;
                        int i;
                        InterfaceC1343810kxs playState;
                        InterfaceC1662260tFV interfaceC1662260tFV;
                        InterfaceC1343810kxs playState2;
                        super.onRenderFirstFrame(str, playerFirstFrameEvent);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZ.LIZ;
                        Integer numValueOf2 = null;
                        if (interfaceC1662260tFV2 != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV2.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onRenderFirstFrame sourceId:");
                        sb.append(str);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        C1661680tEZ c1661680tEZ2 = c1661680tEZ;
                        if (c1661680tEZ2.LJFF && (interfaceC1662260tFV = c1661680tEZ2.LIZ) != null && (playState2 = interfaceC1662260tFV.getPlayState()) != null && !playState2.isLoading()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("player@");
                            InterfaceC1662260tFV interfaceC1662260tFV3 = c1661680tEZ.LIZ;
                            if (interfaceC1662260tFV3 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1662260tFV3.hashCode());
                            }
                            sb2.append(numValueOf2);
                            sb2.append(" trigger pause onRenderFirstFrame");
                            ALog.i("slides_clip", StringBuilderCache.release(sb2));
                            InterfaceC1662260tFV interfaceC1662260tFV4 = c1661680tEZ.LIZ;
                            if (interfaceC1662260tFV4 != null) {
                                interfaceC1662260tFV4.pause();
                            }
                        } else {
                            c1661680tEZ.LIZLLL.LIZ.LIZIZ(Boolean.TRUE, str);
                            C1661680tEZ c1661680tEZ3 = c1661680tEZ;
                            C1661890tEu c1661890tEu = c1661680tEZ3.LIZLLL;
                            InterfaceC1662260tFV interfaceC1662260tFV5 = c1661680tEZ3.LIZ;
                            if (interfaceC1662260tFV5 != null && (playState = interfaceC1662260tFV5.getPlayState()) != null && playState.isLoading()) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1661890tEu.LIZ(i, str);
                        }
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().onRenderFirstFrame();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayProgressChange(String str, long j, long j2) {
                        super.onPlayProgressChange(str, j, j2);
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LLILZ(j, j2);
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onSeekStart(String str, int i, float f) {
                        Integer numValueOf;
                        super.onSeekStart(str, i, f);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onSeekStart sourceId:");
                        sb.append(str);
                        sb.append(" offset:");
                        sb.append(i);
                        sb.append(" progress:");
                        sb.append(f);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().onSeekStart();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        Integer numValueOf;
                        super.onVideoBitrateChanged(str, iResolution, i);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        String strName = null;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onVideoBitrateChanged sourceId:");
                        sb.append(str);
                        sb.append(" resolution:");
                        if (iResolution != null) {
                            strName = iResolution.name();
                        }
                        sb.append(strName);
                        sb.append(" bitrate:");
                        sb.append(i);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LLIZ();
                        }
                    }

                    @Override // X.C20180613qz, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onVideoSizeChanged(String str, int i, int i2) {
                        Integer numValueOf;
                        super.onVideoSizeChanged(str, i, i2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("player@");
                        InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
                        if (interfaceC1662260tFV != null) {
                            numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" onVideoSizeChanged sourceId:");
                        sb.append(str);
                        sb.append(" width:");
                        sb.append(i);
                        sb.append(" height:");
                        sb.append(i2);
                        ALog.i("slides_clip", StringBuilderCache.release(sb));
                        Iterator<InterfaceC20181113r4> it = c1661680tEZ.LJI.iterator();
                        while (it.hasNext()) {
                            it.next().LLILZLL();
                        }
                    }
                });
            }
            InterfaceC1662260tFV interfaceC1662260tFV = c1661680tEZ.LIZ;
            if (interfaceC1662260tFV != 0) {
                interfaceC1662260tFV.LJIIIIZZ(new ISimReporterListener() { // from class: X.0tEy
                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ boolean canUseSimReport() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayBuffering() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayEnd() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayFailed() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayQuality() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final boolean canUseSimReportVideoPlayRequest() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPlayFailed(int i, String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPlayResponse(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPlayStop(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportPreparePlay(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportRenderFirstFrame(String str) {
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.simkit.api.ISimReporterListener
                    public final /* synthetic */ HashMap onReportVideoBuffering(String str, boolean z) {
                        return null;
                    }
                });
            }
            InterfaceC1662260tFV interfaceC1662260tFV2 = c1661680tEZ.LIZ;
            if (interfaceC1662260tFV2 != null && (configSetter = interfaceC1662260tFV2.getConfigSetter()) != null) {
                configSetter.mute();
            }
            c1661680tEZ.LIZLLL.LJFF = fragment;
            c1661700tEbLIZIZ3.a = c1661680tEZ;
        }
        C1661700tEb c1661700tEbLIZIZ4 = LIZIZ(fragment);
        if (c1661700tEbLIZIZ4 == null) {
            return null;
        }
        return c1661700tEbLIZIZ4.a;
    }
}
