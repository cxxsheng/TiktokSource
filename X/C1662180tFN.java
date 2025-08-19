package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.horizon.base.player.ext.IHorizonPlayerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DPlayerProvider;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tFN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662180tFN {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.13r2] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.13r2] */
    @JvmStatic
    public static InterfaceC1662150tFK LIZ(LifecycleOwner lifecycleOwner) {
        IHorizonPlayerProvider iHorizonPlayerProviderLIZ;
        final InterfaceC1662220tFR interfaceC1662220tFRCreatePlayer;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1661300tDx c1661300tDxLIZIZ = LIZIZ(lifecycleOwner);
        InterfaceC1662260tFV interfaceC1662260tFVCreatePlayer = null;
        if (c1661300tDxLIZIZ == null) {
            return null;
        }
        InterfaceC1662150tFK interfaceC1662150tFK = c1661300tDxLIZIZ.b;
        if (interfaceC1662150tFK == null) {
            final C1662190tFO c1662190tFO = new C1662190tFO();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHorizonPlayerProvider.class, false);
            if (serviceFromMap != null) {
                iHorizonPlayerProviderLIZ = (IHorizonPlayerProvider) serviceFromMap;
            } else {
                iHorizonPlayerProviderLIZ = DPlayerProvider.LIZ();
            }
            if (iHorizonPlayerProviderLIZ != null) {
                interfaceC1662220tFRCreatePlayer = iHorizonPlayerProviderLIZ.createPlayer();
            } else {
                interfaceC1662220tFRCreatePlayer = 0;
            }
            if (interfaceC1662220tFRCreatePlayer != 0) {
                C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createPlayer injectPlayer=");
                sb.append(interfaceC1662220tFRCreatePlayer);
                c1664120tIV.LIZJ("HorizonPlayerManager", StringBuilderCache.release(sb));
                c1662190tFO.LIZ = interfaceC1662220tFRCreatePlayer;
                c1662190tFO.LIZIZ = true;
                interfaceC1662220tFRCreatePlayer.LJIIIIZZ(new C20180713r0(interfaceC1662220tFRCreatePlayer, c1662190tFO.LJIIIZ) { // from class: X.13r2
                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayPause(String str) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayPause(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayStop(String str) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayStop(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPreparePlay(String str) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPreparePlay(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPausePlay(String str) {
                        Integer numValueOf;
                        super.onPausePlay(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPausePlay sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZ(4, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(4);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPausePlay(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompleted(String str) {
                        Integer numValueOf;
                        super.onPlayCompleted(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPlayCompleted sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZJ.LIZIZ(Boolean.TRUE, str);
                        c1662190tFO.LJ.LIZ(7, str);
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayCompleted(str);
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().LLILZIL();
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompletedFirstTime(String str) {
                        Integer numValueOf;
                        super.onPlayCompletedFirstTime(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPlayCompletedFirstTime sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZIZ.LIZIZ(Boolean.TRUE, str);
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayCompletedFirstTime(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayPrepare(String str) {
                        Integer numValueOf;
                        super.onPlayPrepare(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPlayPrepare sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZ(1, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(1);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlayPrepare(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayRelease(String str) {
                        Integer numValueOf;
                        super.onPlayRelease(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPlayRelease sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayRelease(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                    public final void onPreRenderReady(String str) {
                        Integer numValueOf;
                        super.onPreRenderReady(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPreRenderReady sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZ(1, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(1);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPreRenderReady(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onResumePlay(String str) {
                        Integer numValueOf;
                        super.onResumePlay(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onResumePlay sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZ(3, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(3);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onResumePlay(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlaying(String str) {
                        int i;
                        int i2;
                        Integer numValueOf;
                        super.onPlaying(str);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        sb2.append(interfaceC1662220tFRCreatePlayer.hashCode());
                        sb2.append(" onPlaying sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        if (c1662190tFO.LJI && !interfaceC1662220tFRCreatePlayer.isLoading()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("player@");
                            InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                            if (interfaceC1662220tFR != null) {
                                numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            sb3.append(numValueOf.intValue());
                            sb3.append(" trigger pause onPlaying");
                            c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb3));
                            InterfaceC1662220tFR interfaceC1662220tFR2 = interfaceC1662220tFRCreatePlayer;
                            if (interfaceC1662220tFR2 != null) {
                                interfaceC1662220tFR2.pause();
                            }
                        } else {
                            C1662190tFO c1662190tFO2 = c1662190tFO;
                            C1662210tFQ c1662210tFQ = c1662190tFO2.LJ;
                            if (c1662190tFO2.LIZIZ()) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1662210tFQ.LIZ(i, str);
                            Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                Function1<Integer, Unit> next = it.next();
                                if (next != null) {
                                    if (c1662190tFO.LIZIZ()) {
                                        i2 = 2;
                                    } else {
                                        i2 = 3;
                                    }
                                    next.invoke(Integer.valueOf(i2));
                                }
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlaying(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onBufferedTimeMs(String str, long j) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onBufferedTimeMs(str, j);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onCompleteLoaded(String str, boolean z) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onCompleteLoaded(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onDecoderBuffering(String str, boolean z) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onDecoderBuffering(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompleted(String str, int i) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayCompleted(str, i);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayStop(String str, JSONObject jSONObject) {
                        Integer numValueOf;
                        super.onPlayStop(str, jSONObject);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPlayStop sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZ.LIZIZ(Boolean.FALSE, str);
                        c1662190tFO.LJ.LIZ(5, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(5);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlayStop(str, jSONObject);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onRetryOnError(String str, MediaError mediaError) {
                        Integer numValueOf;
                        super.onRetryOnError(str, mediaError);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onRetryOnError sourceId:");
                        sb2.append(str);
                        sb2.append(" error:");
                        sb2.append(mediaError);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onRetryOnError(str, mediaError);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onSeekEnd(String str, boolean z) {
                        Integer numValueOf;
                        super.onSeekEnd(str, z);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onSeekEnd sourceId:");
                        sb2.append(str);
                        sb2.append(" success:");
                        sb2.append(z);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onSeekEnd(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onBuffering(String str, boolean z) {
                        Integer numValueOf;
                        int i;
                        int i2;
                        super.onBuffering(str, z);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        Integer numValueOf2 = null;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onBuffering ");
                        sb2.append(z);
                        sb2.append(" sourceId:");
                        sb2.append(str);
                        sb2.append(' ');
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        C1662190tFO c1662190tFO2 = c1662190tFO;
                        if (c1662190tFO2.LJI && !z) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("player@");
                            InterfaceC1662220tFR interfaceC1662220tFR2 = interfaceC1662220tFRCreatePlayer;
                            if (interfaceC1662220tFR2 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1662220tFR2.hashCode());
                            }
                            sb3.append(numValueOf2.intValue());
                            sb3.append(" trigger pause onBuffering");
                            c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb3));
                            InterfaceC1662220tFR interfaceC1662220tFR3 = interfaceC1662220tFRCreatePlayer;
                            if (interfaceC1662220tFR3 != null) {
                                interfaceC1662220tFR3.pause();
                            }
                        } else {
                            C1662210tFQ c1662210tFQ = c1662190tFO2.LJ;
                            if (z) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1662210tFQ.LIZ(i, str);
                            Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                Function1<Integer, Unit> next = it.next();
                                if (next != null) {
                                    if (z) {
                                        i2 = 2;
                                    } else {
                                        i2 = 3;
                                    }
                                    next.invoke(Integer.valueOf(i2));
                                }
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onBuffering(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayFailed(String str, MediaError mediaError) {
                        Integer numValueOf;
                        super.onPlayFailed(str, mediaError);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onPlayFailed sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZIZ("horizon_kit", StringBuilderCache.release(sb2));
                        c1662190tFO.LJ.LIZ(6, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(6);
                            }
                        }
                        if (mediaError != null) {
                            C1662210tFQ c1662210tFQ = c1662190tFO.LJ;
                            c1662210tFQ.getClass();
                            c1662210tFQ.LJ.LIZIZ(mediaError, str);
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlayFailed(str, mediaError);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        Integer numValueOf;
                        int i;
                        int i2;
                        super.onRenderFirstFrame(str, playerFirstFrameEvent);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        Integer numValueOf2 = null;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onRenderFirstFrame sourceId:");
                        sb2.append(str);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        if (c1662190tFO.LJI && !interfaceC1662220tFRCreatePlayer.isLoading()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("player@");
                            InterfaceC1662220tFR interfaceC1662220tFR2 = interfaceC1662220tFRCreatePlayer;
                            if (interfaceC1662220tFR2 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1662220tFR2.hashCode());
                            }
                            sb3.append(numValueOf2.intValue());
                            sb3.append(" trigger pause onRenderFirstFrame");
                            c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb3));
                            InterfaceC1662220tFR interfaceC1662220tFR3 = interfaceC1662220tFRCreatePlayer;
                            if (interfaceC1662220tFR3 != null) {
                                interfaceC1662220tFR3.pause();
                            }
                        } else {
                            c1662190tFO.LJ.LIZ.LIZIZ(Boolean.TRUE, str);
                            C1662190tFO c1662190tFO2 = c1662190tFO;
                            C1662210tFQ c1662210tFQ = c1662190tFO2.LJ;
                            if (c1662190tFO2.LIZIZ()) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1662210tFQ.LIZ(i, str);
                            Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                Function1<Integer, Unit> next = it.next();
                                if (next != null) {
                                    if (c1662190tFO.LIZIZ()) {
                                        i2 = 2;
                                    } else {
                                        i2 = 3;
                                    }
                                    next.invoke(Integer.valueOf(i2));
                                }
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onRenderFirstFrame(str, playerFirstFrameEvent);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onBufferedPercent(String str, long j, int i) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onBufferedPercent(str, j, i);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayerInternalEvent(str, i, jSONObject);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayProgressChange(String str, long j, long j2) {
                        super.onPlayProgressChange(str, j, j2);
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayProgressChange(str, j, j2);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onSeekStart(String str, int i, float f) {
                        Integer numValueOf;
                        super.onSeekStart(str, i, f);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onSeekStart sourceId:");
                        sb2.append(str);
                        sb2.append(" offset:");
                        sb2.append(i);
                        sb2.append(" progress:");
                        sb2.append(f);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onSeekStart(str, i, f);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        Integer numValueOf;
                        super.onVideoBitrateChanged(str, iResolution, i);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        String strName = null;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onVideoBitrateChanged sourceId:");
                        sb2.append(str);
                        sb2.append(" resolution:");
                        if (iResolution != null) {
                            strName = iResolution.name();
                        }
                        sb2.append(strName);
                        sb2.append(" bitrate:");
                        sb2.append(i);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onVideoBitrateChanged(str, iResolution, i);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onVideoSizeChanged(String str, int i, int i2) {
                        Integer numValueOf;
                        super.onVideoSizeChanged(str, i, i2);
                        C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = interfaceC1662220tFRCreatePlayer;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf.intValue());
                        sb2.append(" onVideoSizeChanged sourceId:");
                        sb2.append(str);
                        sb2.append(" width:");
                        sb2.append(i);
                        sb2.append(" height:");
                        sb2.append(i2);
                        c1664120tIV2.LIZJ("horizon_kit", StringBuilderCache.release(sb2));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onVideoSizeChanged(str, i, i2);
                        }
                    }
                });
                interfaceC1662220tFRCreatePlayer.mute();
                c1662190tFO.LJ.LJFF = lifecycleOwner;
            } else {
                InterfaceC20056613Sv interfaceC20056613SvLIZ = C01VX.LIZ();
                if (interfaceC20056613SvLIZ != null) {
                    interfaceC1662260tFVCreatePlayer = interfaceC20056613SvLIZ.createPlayer();
                }
                final C1662200tFP c1662200tFP = new C1662200tFP(interfaceC1662260tFVCreatePlayer);
                C1664120tIV c1664120tIV2 = C1664120tIV.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createPlayer default=");
                sb2.append(c1662200tFP);
                c1664120tIV2.LIZJ("HorizonPlayerManager", StringBuilderCache.release(sb2));
                c1662190tFO.LIZ = c1662200tFP;
                c1662190tFO.LIZIZ = true;
                c1662200tFP.LJIIIIZZ(new C20180713r0(c1662200tFP, c1662190tFO.LJIIIZ) { // from class: X.13r2
                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayPause(String str) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayPause(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayStop(String str) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayStop(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPreparePlay(String str) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPreparePlay(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPausePlay(String str) {
                        Integer numValueOf;
                        super.onPausePlay(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPausePlay sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZ(4, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(4);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPausePlay(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompleted(String str) {
                        Integer numValueOf;
                        super.onPlayCompleted(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPlayCompleted sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZJ.LIZIZ(Boolean.TRUE, str);
                        c1662190tFO.LJ.LIZ(7, str);
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayCompleted(str);
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().LLILZIL();
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompletedFirstTime(String str) {
                        Integer numValueOf;
                        super.onPlayCompletedFirstTime(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPlayCompletedFirstTime sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZIZ.LIZIZ(Boolean.TRUE, str);
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayCompletedFirstTime(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayPrepare(String str) {
                        Integer numValueOf;
                        super.onPlayPrepare(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPlayPrepare sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZ(1, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(1);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlayPrepare(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayRelease(String str) {
                        Integer numValueOf;
                        super.onPlayRelease(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPlayRelease sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayRelease(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.player.sdk.api.OnPreRenderListener
                    public final void onPreRenderReady(String str) {
                        Integer numValueOf;
                        super.onPreRenderReady(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPreRenderReady sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZ(1, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(1);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPreRenderReady(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onResumePlay(String str) {
                        Integer numValueOf;
                        super.onResumePlay(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onResumePlay sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZ(3, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(3);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onResumePlay(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlaying(String str) {
                        int i;
                        int i2;
                        Integer numValueOf;
                        super.onPlaying(str);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        sb22.append(c1662200tFP.hashCode());
                        sb22.append(" onPlaying sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        if (c1662190tFO.LJI && !c1662200tFP.isLoading()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("player@");
                            InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                            if (interfaceC1662220tFR != null) {
                                numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            sb3.append(numValueOf.intValue());
                            sb3.append(" trigger pause onPlaying");
                            c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb3));
                            InterfaceC1662220tFR interfaceC1662220tFR2 = c1662200tFP;
                            if (interfaceC1662220tFR2 != null) {
                                interfaceC1662220tFR2.pause();
                            }
                        } else {
                            C1662190tFO c1662190tFO2 = c1662190tFO;
                            C1662210tFQ c1662210tFQ = c1662190tFO2.LJ;
                            if (c1662190tFO2.LIZIZ()) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1662210tFQ.LIZ(i, str);
                            Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                Function1<Integer, Unit> next = it.next();
                                if (next != null) {
                                    if (c1662190tFO.LIZIZ()) {
                                        i2 = 2;
                                    } else {
                                        i2 = 3;
                                    }
                                    next.invoke(Integer.valueOf(i2));
                                }
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlaying(str);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onBufferedTimeMs(String str, long j) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onBufferedTimeMs(str, j);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onCompleteLoaded(String str, boolean z) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onCompleteLoaded(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onDecoderBuffering(String str, boolean z) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onDecoderBuffering(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayCompleted(String str, int i) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayCompleted(str, i);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayStop(String str, JSONObject jSONObject) {
                        Integer numValueOf;
                        super.onPlayStop(str, jSONObject);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPlayStop sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZ.LIZIZ(Boolean.FALSE, str);
                        c1662190tFO.LJ.LIZ(5, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(5);
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlayStop(str, jSONObject);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onRetryOnError(String str, MediaError mediaError) {
                        Integer numValueOf;
                        super.onRetryOnError(str, mediaError);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onRetryOnError sourceId:");
                        sb22.append(str);
                        sb22.append(" error:");
                        sb22.append(mediaError);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onRetryOnError(str, mediaError);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onSeekEnd(String str, boolean z) {
                        Integer numValueOf;
                        super.onSeekEnd(str, z);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onSeekEnd sourceId:");
                        sb22.append(str);
                        sb22.append(" success:");
                        sb22.append(z);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onSeekEnd(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onBuffering(String str, boolean z) {
                        Integer numValueOf;
                        int i;
                        int i2;
                        super.onBuffering(str, z);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        Integer numValueOf2 = null;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onBuffering ");
                        sb22.append(z);
                        sb22.append(" sourceId:");
                        sb22.append(str);
                        sb22.append(' ');
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        C1662190tFO c1662190tFO2 = c1662190tFO;
                        if (c1662190tFO2.LJI && !z) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("player@");
                            InterfaceC1662220tFR interfaceC1662220tFR2 = c1662200tFP;
                            if (interfaceC1662220tFR2 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1662220tFR2.hashCode());
                            }
                            sb3.append(numValueOf2.intValue());
                            sb3.append(" trigger pause onBuffering");
                            c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb3));
                            InterfaceC1662220tFR interfaceC1662220tFR3 = c1662200tFP;
                            if (interfaceC1662220tFR3 != null) {
                                interfaceC1662220tFR3.pause();
                            }
                        } else {
                            C1662210tFQ c1662210tFQ = c1662190tFO2.LJ;
                            if (z) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1662210tFQ.LIZ(i, str);
                            Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                Function1<Integer, Unit> next = it.next();
                                if (next != null) {
                                    if (z) {
                                        i2 = 2;
                                    } else {
                                        i2 = 3;
                                    }
                                    next.invoke(Integer.valueOf(i2));
                                }
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onBuffering(str, z);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayFailed(String str, MediaError mediaError) {
                        Integer numValueOf;
                        super.onPlayFailed(str, mediaError);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onPlayFailed sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZIZ("horizon_kit", StringBuilderCache.release(sb22));
                        c1662190tFO.LJ.LIZ(6, str);
                        Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            if (next != null) {
                                next.invoke(6);
                            }
                        }
                        if (mediaError != null) {
                            C1662210tFQ c1662210tFQ = c1662190tFO.LJ;
                            c1662210tFQ.getClass();
                            c1662210tFQ.LJ.LIZIZ(mediaError, str);
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlayFailed(str, mediaError);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                        Integer numValueOf;
                        int i;
                        int i2;
                        super.onRenderFirstFrame(str, playerFirstFrameEvent);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        Integer numValueOf2 = null;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onRenderFirstFrame sourceId:");
                        sb22.append(str);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        if (c1662190tFO.LJI && !c1662200tFP.isLoading()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("player@");
                            InterfaceC1662220tFR interfaceC1662220tFR2 = c1662200tFP;
                            if (interfaceC1662220tFR2 != null) {
                                numValueOf2 = Integer.valueOf(interfaceC1662220tFR2.hashCode());
                            }
                            sb3.append(numValueOf2.intValue());
                            sb3.append(" trigger pause onRenderFirstFrame");
                            c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb3));
                            InterfaceC1662220tFR interfaceC1662220tFR3 = c1662200tFP;
                            if (interfaceC1662220tFR3 != null) {
                                interfaceC1662220tFR3.pause();
                            }
                        } else {
                            c1662190tFO.LJ.LIZ.LIZIZ(Boolean.TRUE, str);
                            C1662190tFO c1662190tFO2 = c1662190tFO;
                            C1662210tFQ c1662210tFQ = c1662190tFO2.LJ;
                            if (c1662190tFO2.LIZIZ()) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            c1662210tFQ.LIZ(i, str);
                            Iterator<Function1<Integer, Unit>> it = c1662190tFO.LJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                Function1<Integer, Unit> next = it.next();
                                if (next != null) {
                                    if (c1662190tFO.LIZIZ()) {
                                        i2 = 2;
                                    } else {
                                        i2 = 3;
                                    }
                                    next.invoke(Integer.valueOf(i2));
                                }
                            }
                        }
                        Iterator<InterfaceC20181013r3> it2 = c1662190tFO.LJII.iterator();
                        while (it2.hasNext()) {
                            it2.next().onRenderFirstFrame(str, playerFirstFrameEvent);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onBufferedPercent(String str, long j, int i) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onBufferedPercent(str, j, i);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayerInternalEvent(str, i, jSONObject);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onPlayProgressChange(String str, long j, long j2) {
                        super.onPlayProgressChange(str, j, j2);
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onPlayProgressChange(str, j, j2);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onSeekStart(String str, int i, float f) {
                        Integer numValueOf;
                        super.onSeekStart(str, i, f);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onSeekStart sourceId:");
                        sb22.append(str);
                        sb22.append(" offset:");
                        sb22.append(i);
                        sb22.append(" progress:");
                        sb22.append(f);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onSeekStart(str, i, f);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                        Integer numValueOf;
                        super.onVideoBitrateChanged(str, iResolution, i);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        String strName = null;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onVideoBitrateChanged sourceId:");
                        sb22.append(str);
                        sb22.append(" resolution:");
                        if (iResolution != null) {
                            strName = iResolution.name();
                        }
                        sb22.append(strName);
                        sb22.append(" bitrate:");
                        sb22.append(i);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onVideoBitrateChanged(str, iResolution, i);
                        }
                    }

                    @Override // X.C20180713r0, com.ss.android.ugc.aweme.simkit.api.IPlayListener
                    public final void onVideoSizeChanged(String str, int i, int i2) {
                        Integer numValueOf;
                        super.onVideoSizeChanged(str, i, i2);
                        C1664120tIV c1664120tIV22 = C1664120tIV.LIZIZ;
                        StringBuilder sb22 = StringBuilderCache.get();
                        sb22.append("player@");
                        InterfaceC1662220tFR interfaceC1662220tFR = c1662200tFP;
                        if (interfaceC1662220tFR != null) {
                            numValueOf = Integer.valueOf(interfaceC1662220tFR.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        sb22.append(numValueOf.intValue());
                        sb22.append(" onVideoSizeChanged sourceId:");
                        sb22.append(str);
                        sb22.append(" width:");
                        sb22.append(i);
                        sb22.append(" height:");
                        sb22.append(i2);
                        c1664120tIV22.LIZJ("horizon_kit", StringBuilderCache.release(sb22));
                        Iterator<InterfaceC20181013r3> it = c1662190tFO.LJII.iterator();
                        while (it.hasNext()) {
                            it.next().onVideoSizeChanged(str, i, i2);
                        }
                    }
                });
                c1662200tFP.mute();
                c1662190tFO.LJ.LJFF = lifecycleOwner;
            }
            c1661300tDxLIZIZ.b = c1662190tFO;
            c1661300tDxLIZIZ.c.LJI(Unit.INSTANCE);
            Iterator it = ((ArrayList) c1661300tDxLIZIZ.a).iterator();
            while (it.hasNext()) {
                c1662190tFO.addIPlayListener((InterfaceC20181013r3) it.next());
            }
            return c1661300tDxLIZIZ.b;
        }
        return interfaceC1662150tFK;
    }

    @JvmStatic
    public static C1661300tDx LIZIZ(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2;
        Fragment fragment;
        LifecycleOwner lifecycleOwner3;
        LifecycleOwner lifecycleOwner4;
        C1661300tDx c1661300tDx;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        try {
            if (!(lifecycleOwner instanceof Fragment)) {
                lifecycleOwner2 = null;
            } else {
                lifecycleOwner2 = lifecycleOwner;
            }
            fragment = (Fragment) lifecycleOwner2;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.hor.ba.pl.HorizonPlayerManagerViewModel$Companion", "gvmod", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C1664120tIV.LIZIZ.LIZIZ("HorizonPlayerManagerViewModel", e.getMessage());
        }
        if (fragment == null || (c1661300tDx = (C1661300tDx) ViewModelProviders.of(fragment).get(C1661300tDx.class)) == null) {
            if (!(lifecycleOwner instanceof FragmentActivity)) {
                lifecycleOwner3 = null;
            } else {
                lifecycleOwner3 = lifecycleOwner;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) lifecycleOwner3;
            if (fragmentActivity == null || (c1661300tDx = (C1661300tDx) ViewModelProviders.of(fragmentActivity).get(C1661300tDx.class)) == null) {
                if (!(lifecycleOwner instanceof C1661000tDT)) {
                    lifecycleOwner4 = null;
                } else {
                    lifecycleOwner4 = lifecycleOwner;
                }
                C1661000tDT c1661000tDT = (C1661000tDT) lifecycleOwner4;
                if (c1661000tDT == null || (c1661300tDx = (C1661300tDx) ViewModelProviders.of(c1661000tDT.a).get(C1661300tDx.class)) == null) {
                    if (!(lifecycleOwner instanceof C1661010tDU)) {
                        lifecycleOwner = null;
                    }
                    C1661010tDU c1661010tDU = (C1661010tDU) lifecycleOwner;
                    if (c1661010tDU != null) {
                        return (C1661300tDx) ViewModelProviders.of(c1661010tDU.a).get(C1661300tDx.class);
                    }
                    return null;
                }
            }
        }
        return c1661300tDx;
    }
}
