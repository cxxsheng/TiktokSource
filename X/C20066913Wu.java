package X;

import Y.AComparatorS90S0000000_40;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.ILogObtainListener;
import com.ss.android.ugc.aweme.player.sdk.api.INorPrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoDecoderBufferListener;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.player.sdk.api.SubTitle;
import com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer;
import com.ss.android.ugc.aweme.player.sdk.impl.util.EngineDaspParamHelper;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.aweme.simkit.config.player.DefaultSimPlayerExperiment;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.simplayer.IPlayerPluginSupplier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.api.DynamicScoreObservable;
import com.ss.android.ugc.playerkit.api.IEventListener;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.android.ugc.playerkit.model.EffectInfo;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PlayerThreadPriorityConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.model.meta.BarrageMaskInfo;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.UnknownError;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.texturerender.VideoSurface;
import com.ss.ttffmpeg.CustomVerify;
import com.ss.ttffmpeg.FFmpegLibLoaderWrapper;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20066913Wu extends BasePlayer implements SeekCompletionListener, InterfaceC20049613Qd, C13X4, C13XH {
    public static int L0;
    public final C676780QZt A;
    public final C13X1 B;
    public final C20063613Vn C;
    public final C20067213Wx D;
    public final C20065913Wk E;
    public final C20058213Tl F;
    public final C13XZ G;
    public final C20067313Wy H;
    public final int H0;
    public final C13QX I;

    /* renamed from: J, reason: collision with root package name */
    public final C20067113Ww f4091J;
    public final C20049513Qc K;
    public final C20054913Se L;
    public final C13P5 M;
    public final C13RO N;

    /* renamed from: O, reason: collision with root package name */
    public final C20047813Pl f4092O;
    public final C20051513Qw P;
    public final C676820QZx Q;
    public final C20069813Xx R;
    public final C676790QZu S;
    public final C676760QZr T;
    public final C20071613Yp U;
    public final C1795680wih V;
    public final C20065713Wi W;

    /* renamed from: X, reason: collision with root package name */
    public final C20049313Qa f4093X;

    /* renamed from: Y, reason: collision with root package name */
    public final C676750QZq f4094Y;
    public final C20067013Wv Z;
    public C13XJ e;
    public boolean f;
    public volatile String g;
    public boolean h;
    public String i;
    public Surface j;
    public Surface k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final C20069513Xu f4095m;
    public IPlayer.IPlayerListener n;
    public final EngineDaspParamHelper o;
    public final C1795700wij p;
    public final C20065413Wf q;
    public final C13X3 r;
    public final C13X5 s;

    /* renamed from: t, reason: collision with root package name */
    public final C20099613dv f4096t;
    public final C676740QZp u;
    public final C20044913Oi v;
    public final C1795690wii w;
    public final C20050413Ql x;
    public final C677980Qbp y;
    public final C677180QaX z;

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final String LJJIII() {
        return this.g;
    }

    @Override // X.InterfaceC20049613Qd
    public final IPlayer.IPlayerListener LJJJ() {
        return this.n;
    }

    @Override // X.InterfaceC20049613Qd
    public final PlayerConfig LJJJJL() {
        return this.d;
    }

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return this.l;
    }

    @Override // X.InterfaceC20049613Qd
    public final SparseArray LJJJLZIJ() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LJJLIIIJJI() {
        return this.h;
    }

    @Override // X.InterfaceC20049613Qd
    public final SparseIntArray getOptions() {
        return this.b;
    }

    @Override // X.InterfaceC20049613Qd
    public final C13XJ getPlayer() {
        return this.e;
    }

    @Override // X.InterfaceC20049613Qd
    public final String getSourceId() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:233:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x07d0  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0b39  */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.13XJ, com.ss.ttvideoengine.TTVideoEngine] */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v60 */
    /* JADX WARN: Type inference failed for: r3v45, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJLI(com.ss.android.ugc.playerkit.model.DashPlayInfo r19, java.lang.String r20, java.util.Map<java.lang.String, java.lang.Object> r21) {
        /*
            Method dump skipped, instructions count: 2917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20066913Wu.LJJLJLI(com.ss.android.ugc.playerkit.model.DashPlayInfo, java.lang.String, java.util.Map):void");
    }

    @Override // X.C13X4
    public final Map<String, String> LJIIIIZZ() {
        return this.Z.LJIIIIZZ();
    }

    @Override // X.C13X4
    public final Map<String, String> LJIL() {
        return this.Z.LJIL();
    }

    @Override // X.InterfaceC20049613Qd
    public final boolean LJJIIJZLJL() {
        if (this.H0 == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LJJIJIIJIL() {
        return this.d.LJJIJL;
    }

    @Override // X.C13X4
    public final Map<String, String> LJJJJJ() {
        return this.Z.LJJJJJ();
    }

    @Override // X.C13X4
    public final Map<String, String> LJJJJLL() {
        return this.Z.LJJJJLL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LJJLIIIJ() {
        return this.F.c;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final float getPlayerVolume() {
        return this.W.d;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LIZJ() {
        C13XJ c13xj = this.e;
        if (c13xj == null || c13xj.getPlaybackState() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LIZLLL() {
        C13XJ c13xj = this.e;
        if (c13xj != null && c13xj.isplaybackUsedSR()) {
            return true;
        }
        return false;
    }

    @Override // X.C13X4
    public final Map<String, String> LJIIJ() {
        Map<String, String> mapLJIIJ = this.Z.LJIIJ();
        mapLJIIJ.putAll(this.L.LJFF());
        return mapLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIIZ() {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            c13xj.setAsyncInit(true, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LJJJJJL() {
        if (Build.VERSION.SDK_INT < 26 && this.F.c) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJLI() {
        if (!LJJJJJL()) {
            return;
        }
        this.f = true;
    }

    public final Surface LJJLJ() {
        Surface surface = this.k;
        if (surface == null) {
            return getSurface();
        }
        return surface;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final int getCurrentQualityType() {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            return c13xj.getCurrentQualityType();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final IResolution getCurrentResolution() {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            return C20263514Ak.LIZIZ(c13xj.getCurrentResolution());
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final String getCurrentResolutionCodecType() {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            return c13xj.getCurrentResolutionCodecType();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final int getOption() {
        return this.b.get(42, -1);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final Surface getSurface() {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            return c13xj.getSurface();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final String getVersion() {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            return c13xj.getStringOption(82);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void init() {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            c13xj.createPlayer();
            this.Z.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean isLoading() {
        C13XJ c13xj = this.e;
        if (c13xj == null || c13xj.getLoadState() != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean isPaused() {
        C13XJ c13xj = this.e;
        if (c13xj == null || c13xj.getPlaybackState() != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean isPlaying() {
        C13XJ c13xj = this.e;
        if (c13xj == null || c13xj.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final IPlayer.VideoMediaMeta LJFF() {
        String stringOption;
        IPlayer.VideoMediaMeta videoMediaMeta = new IPlayer.VideoMediaMeta();
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            stringOption = c13xj.getStringOption(80);
        } else {
            stringOption = null;
        }
        videoMediaMeta.LIZ = stringOption;
        return videoMediaMeta;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final long getCurrentPosition() {
        if (this.e == null) {
            return 0L;
        }
        try {
            return r0.getCurrentPlaybackTime();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "gcupos", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final long getDuration() {
        try {
            if (this.e != null) {
                return r0.getDuration();
            }
            return 1073741823L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "gdu", "java/lang/Exception", ProfileManager.VERSION);
            return 1073741823L;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final float getVolume() {
        C13XJ player = this.W.b.getPlayer();
        if (player != null) {
            return player.getVolume();
        }
        return -1.0f;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean isMute() {
        C13XJ player = this.W.b.getPlayer();
        if (player != null) {
            return player.isMute();
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.l);
        sb.append('{');
        sb.append(this.e);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    static {
        final float dynamicScoreForEnableALog = PlayerSettingCenter.getDynamicScoreForEnableALog();
        if (dynamicScoreForEnableALog >= 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableDynamicScoreALog: ");
            sb.append(dynamicScoreForEnableALog);
            SimRadar.keyScan("TTPlayer", StringBuilderCache.release(sb), new Object[0]);
            ((DynamicScoreObservable) InjectedConfigManager.getConfig(DynamicScoreObservable.class, DynamicScoreObservable.DEF)).register(new InterfaceC791210Uu4() { // from class: X.13X2
                @Override // X.InterfaceC791210Uu4
                public final void accept(Object obj) {
                    Float f = (Float) obj;
                    if (f.floatValue() > dynamicScoreForEnableALog) {
                        TTPlayerConfiger.setValue(75, 1);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("enableDynamicScoreALog: open by ");
                        sb2.append(f);
                        SimRadar.keyScan("TTPlayer", StringBuilderCache.release(sb2), new Object[0]);
                        return;
                    }
                    TTPlayerConfiger.setValue(75, 0);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("enableDynamicScoreALog: close by ");
                    sb3.append(f);
                    SimRadar.keyScan("TTPlayer", StringBuilderCache.release(sb3), new Object[0]);
                }
            });
        }
        L0 = 0;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final IResolution[] LIZ() {
        IVideoModel iVideoModel;
        C13XJ c13xj = this.e;
        if (c13xj == null || (iVideoModel = c13xj.getIVideoModel()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Resolution resolution : iVideoModel.getSupportResolutions()) {
            arrayList.add(C20263514Ak.LIZIZ(resolution));
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        IResolution[] iResolutionArr = new IResolution[arrayList.size()];
        arrayList.toArray(iResolutionArr);
        return iResolutionArr;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final int[] LJIIL() {
        Rect surfaceFrame;
        int[] iArr = new int[2];
        Surface surface = this.e.getSurface();
        if (surface instanceof SurfaceWrapper) {
            SurfaceWrapper surfaceWrapper = (SurfaceWrapper) surface;
            iArr[0] = surfaceWrapper.c;
            iArr[1] = surfaceWrapper.d;
        } else if (this.e.getSurfaceHolder() != null && (surfaceFrame = this.e.getSurfaceHolder().getSurfaceFrame()) != null) {
            iArr[0] = surfaceFrame.width();
            iArr[1] = surfaceFrame.height();
            return iArr;
        }
        return iArr;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LJIILLIIL() {
        try {
            C13XJ c13xj = this.e;
            if (c13xj != null) {
                return c13xj.supportByteVC1Playback();
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "suphevpla11", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(this, "supportHevcPlayback", new UnknownError(e), new Object[0]);
            return true;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final int getWatchedDuration() {
        int watchedDuration;
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            watchedDuration = c13xj.getWatchedDuration();
        } else {
            watchedDuration = -1;
        }
        if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getWatchedDuration: ");
            sb.append(watchedDuration);
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        return watchedDuration;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void sleep() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sleep  mPlayer = ");
            sb.append(this.e);
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(LJJLJ()));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        C13XJ c13xj = this.e;
        if (c13xj == null) {
            return;
        }
        c13xj.setIntOption(27, 1);
        stop();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final ManualResolution LJI() {
        boolean z;
        if (!PlayerSettingCenter.isJingXuanEnableManualSelect()) {
            return ManualResolution.Manual_Auto;
        }
        SessionManager sessionManager = SessionManager.LJJIIZ;
        Session sessionLJFF = sessionManager.LJFF(this.i);
        ManualResolution manualResolution = sessionManager.LJJIIJZLJL;
        ManualResolution manualResolution2 = ManualResolution.Manual_Auto;
        if (manualResolution != manualResolution2 && sessionLJFF != null && sessionLJFF.isSupportManualResolution) {
            return ManualResolution.fromResolution(getCurrentResolution(), this.h);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentManualResolution return auto, session: ");
        if (sessionLJFF == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", selected: ");
        sb.append(manualResolution);
        sb.append(",  or is not support");
        StringBuilderCache.release(sb);
        return manualResolution2;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final boolean LJJJI() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C13XJ c13xj = this.e;
        boolean zBooleanValue = true;
        if (c13xj != null) {
            try {
                Field declaredField = C13XJ.class.getSuperclass().getDeclaredField("mVideoEngine");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(c13xj);
                if (obj instanceof TTVideoEngineImpl) {
                    Field declaredField2 = obj.getClass().getDeclaredField("mHasRegisterMdlProto");
                    declaredField2.setAccessible(true);
                    zBooleanValue = ((Boolean) declaredField2.get(obj)).booleanValue();
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.Utils", "checkHasRegisteredMdl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                PlayerLog.ensureNotReachHere(e, "lazy_init_mdl TTplayer checkHasRegisteredMdl exception");
            }
        }
        return zBooleanValue;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJJJ() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            try {
                Field declaredField = C13XJ.class.getSuperclass().getDeclaredField("mVideoEngine");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(c13xj);
                if (obj instanceof TTVideoEngineImpl) {
                    Class<?> cls = obj.getClass();
                    Method declaredMethod = cls.getDeclaredMethod("_tryRegisterMdlHandle", MediaPlayer.class);
                    declaredMethod.setAccessible(true);
                    Field declaredField2 = cls.getDeclaredField("mMediaPlayer");
                    declaredField2.setAccessible(true);
                    MediaPlayer mediaPlayer = (MediaPlayer) declaredField2.get(obj);
                    if (mediaPlayer == null) {
                        Field declaredField3 = cls.getDeclaredField("mAsyncPlayer");
                        declaredField3.setAccessible(true);
                        mediaPlayer = (MediaPlayer) declaredField3.get(obj);
                        if (mediaPlayer == null) {
                            Method declaredMethod2 = cls.getDeclaredMethod("createPlayer", new Class[0]);
                            declaredMethod2.setAccessible(true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, obj, new Object[0]);
                            return;
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[]{mediaPlayer});
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.Utils", "tryToRegisterMdl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                PlayerLog.ensureNotReachHere(e, "lazy_init_mdl TTplayer tryToRegisterMdl exception");
            }
        }
    }

    public final void LJJLIIIJLJLI() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearSurfaceViewSurface, mSurfaceViewSurface = ");
            sb.append(C13XX.LJIIIIZZ(this.k));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        Surface surface = this.k;
        if (surface == null) {
            return;
        }
        if (C13XX.LIZIZ(surface) != null && this.e != null) {
            if (PlayerLog.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("clearSurfaceViewSurface, setSurfaceHolder null, surface = ");
                sb2.append(C13XX.LJIIIIZZ(this.k));
                PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb2));
            }
            this.e.setSurfaceHolder(null);
            this.k = null;
        }
        if (PlayerSettingCenter.isAlwaysClearSurfaceViewVarInTTPlayer()) {
            this.k = null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.13XC] */
    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final IPlayer.VideoInfo getVideoInfo() {
        C0IMS metrics;
        C20067213Wx c20067213Wx = this.D;
        C13XJ player = c20067213Wx.b.getPlayer();
        if (player != null && ((metrics = c20067213Wx.d) != null || (metrics = player.getMetrics(0)) != null)) {
            ?? r1 = new Object() { // from class: X.13XC
            };
            C2378491Hwy c2378491Hwy = (C2378491Hwy) metrics;
            c2378491Hwy.LIZ("ffr_read_head_duration");
            c2378491Hwy.LIZ("ffr_read_first_data_duration");
            c2378491Hwy.LIZ("ffr_decode_duration");
            c2378491Hwy.LIZ("ffr_render_duration");
            c2378491Hwy.LIZ("ffr_playback_buffering_duration");
            c2378491Hwy.LIZ("ffr_prender_duration");
            c20067213Wx.c.LIZLLL = r1;
        }
        c20067213Wx.c.LJIIIIZZ = c20067213Wx.j;
        return c20067213Wx.c;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void pause() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pause  mPlayer = ");
            sb.append(this.e);
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(LJJLJ()));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        this.Z.LJJJJZ();
        try {
            C13XJ c13xj = this.e;
            if (c13xj != null) {
                c13xj.pause();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "pau", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(this, "pause", new UnknownError(e), new Object[0]);
        }
        this.Z.LJJIL();
        this.f = false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void release() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release  mPlayer = ");
            sb.append(this.e);
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(LJJLJ()));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        this.Z.LJJJJI();
        try {
            this.e.setListener(null);
            if (PlayerSettingCenter.isSyncSetSurface()) {
                setSurface(null);
            } else {
                LJJLIIIJLJLI();
            }
            this.e.release();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "rel", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(this, BuildConfig.BUILD_TYPE, new UnknownError(e), new Object[0]);
        }
        this.Z.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void start() {
        if (this.b.indexOfKey(7) >= 0) {
            this.e.setIntOption(210, 0);
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTPlayer, start mPlayer = ");
            sb.append(this.e);
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(LJJLJ()));
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        this.Z.LJJJJIZL();
        this.e.setIntOption(100, 1);
        C13XJ c13xj = this.e;
        c13xj.i = false;
        c13xj.play();
        this.Z.LJJJIL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void stop() {
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop  mPlayer = ");
            sb.append(this.e);
            sb.append(", surface = ");
            sb.append(C13XX.LJIIIIZZ(LJJLJ()));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        this.Z.LJJII();
        try {
            C13XJ c13xj = this.e;
            if (c13xj != null) {
                c13xj.setExtraSurface(null, 3);
                this.e.stop();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "sto", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(this, "stop", new UnknownError(e), new Object[0]);
        }
        this.Z.LJJL();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final ManualResolution[] LJII() {
        SessionManager sessionManager;
        Session sessionLJFF;
        HashSet<String> hashSet;
        List<VideoInfo> videoInfoList;
        String valueStr;
        if (PlayerSettingCenter.isJingXuanEnableManualSelect() && this.e != null && (sessionLJFF = (sessionManager = SessionManager.LJJIIZ).LJFF(this.i)) != null && sessionLJFF.isSupportManualResolution) {
            C13NO c13noLJIILLIIL = sessionManager.LJIILLIIL(this.i);
            if ((PlayerSettingCenter.isJingXuanEnableManualSelect() || this.b.get(42, 0) == 1) && (c13noLJIILLIIL instanceof C13O1)) {
                hashSet = ((C13O1) c13noLJIILLIIL).l;
            } else {
                hashSet = null;
            }
            String currentResolutionCodecType = getCurrentResolutionCodecType();
            IVideoModel iVideoModel = this.e.getIVideoModel();
            if (currentResolutionCodecType != null && iVideoModel != null) {
                HashSet hashSet2 = new HashSet();
                if (iVideoModel.hasData() && (videoInfoList = iVideoModel.getVideoInfoList()) != null && videoInfoList.size() > 0) {
                    for (VideoInfo videoInfo : videoInfoList) {
                        if (videoInfo != null && videoInfo.getMediatype() == VideoRef.TYPE_VIDEO && (valueStr = videoInfo.getValueStr(8)) != null && valueStr.equals(currentResolutionCodecType)) {
                            IResolution iResolutionLIZIZ = C20263514Ak.LIZIZ(videoInfo.getResolution());
                            hashSet2.add(ManualResolution.fromResolution(iResolutionLIZIZ, false));
                            String valueStr2 = videoInfo.getValueStr(15);
                            if (hashSet != null && hashSet.contains(valueStr2)) {
                                hashSet2.add(ManualResolution.fromResolution(iResolutionLIZIZ, true));
                            }
                        }
                    }
                }
                ManualResolution[] manualResolutionArr = new ManualResolution[hashSet2.size()];
                hashSet2.toArray(manualResolutionArr);
                return manualResolutionArr;
            }
        }
        return null;
    }

    public final void LJJLIL() {
        boolean z;
        boolean z2;
        boolean z3;
        PlayerLog.LIZ("ensurePlayer");
        if (this.e == null) {
            int i = this.b.get(0);
            int i2 = this.b.get(2);
            if (this.b.get(18) == 1) {
                z = true;
            } else {
                z = false;
            }
            int i3 = this.b.get(23);
            int i4 = this.b.get(26);
            int i5 = this.b.get(27);
            int i6 = this.b.get(43);
            int i7 = this.b.get(44);
            int i8 = this.b.get(47);
            int i9 = this.b.get(55);
            int i10 = this.b.get(58);
            int i11 = this.b.get(82);
            int i12 = this.b.get(83);
            int i13 = this.b.get(51, 0);
            int i14 = this.b.get(52, 0);
            int i15 = this.b.get(60);
            int i16 = this.b.get(84);
            int i17 = this.b.get(85);
            int i18 = this.b.get(86);
            int i19 = this.b.get(68);
            int i20 = this.b.get(63);
            int i21 = this.b.get(64);
            int i22 = this.b.get(65);
            int i23 = this.b.get(69);
            int i24 = this.b.get(70);
            int i25 = this.b.get(71);
            int i26 = this.b.get(81);
            int i27 = this.b.get(87, 0);
            int i28 = this.b.get(88);
            this.b.get(91, 1);
            float fFloatValue = ((Float) this.c.get(67, Float.valueOf(0.0f))).floatValue();
            this.Z.LJJLIIIIJ();
            if (PlayerSettingCenter.getCcv2EnableUserconfig() && C0INP.LIZIZ) {
                HashMap map = new HashMap();
                map.put("eoc", new C0ILI(C0INP.LIZJ));
                this.e = new C13XJ(this.a, i, map, this);
            } else {
                this.e = new C13XJ(this.a, i, null, this);
            }
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(", ensurePlayer, create MTTVideoEngine mPlayer = ");
                sb.append(this.e);
                PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
            }
            if (i == 1) {
                this.e.setIntOption(117, 1);
            }
            if (z) {
                this.e.setIntOption(216, 1);
            }
            this.e.setIntOption(714, this.b.get(98, 0));
            C13XJ c13xj = this.e;
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            c13xj.setIntOption(585, playerSettingCenter.getFirstFrameBufferOnly());
            this.e.setIntOption(415, 1);
            this.e.setIntOption(4, i2);
            this.e.setIntOption(550, i14);
            this.e.setIntOption(27, i13);
            if (i13 > 0) {
                this.e.setIntOption(550, 1);
            }
            this.e.setIntOption(586, i27);
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("sony")) {
                this.e.setUnSupportSampleRates(new int[]{44100});
            }
            this.e.LIZ(this.f4095m);
            this.e.LIZ(new VideoEngineCallback(this) { // from class: X.0QZv
                public final InterfaceC20049613Qd a;
                public boolean b;
                public long c;
                public String d;

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ String getEncryptedLocalTime() {
                    return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onABRPredictBitrate(int i29, int i30) {
                    VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i29, i30);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onAVBadInterlaced(Map map2) {
                    VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map2);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onBufferEnd(int i29) {
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i29) {
                    VideoEngineCallback.CC.$default$onBufferingUpdate(this, tTVideoEngine, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onCompletion(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onCompletion(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i29) {
                    VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i29, long j, long j2, Map map2) {
                    VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i29, j, j2, map2);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onFrameDraw(int i29, Map map2) {
                    VideoEngineCallback.CC.$default$onFrameDraw(this, i29, map2);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onInfoIdChanged(int i29) {
                    VideoEngineCallback.CC.$default$onInfoIdChanged(this, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i29) {
                    VideoEngineCallback.CC.$default$onPlaybackStateChanged(this, tTVideoEngine, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onPrepare(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onPrepare(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onPrepared(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onPrepared(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onRenderStart(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onRenderStart(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onSARChanged(int i29, int i30) {
                    VideoEngineCallback.CC.$default$onSARChanged(this, i29, i30);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                    return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onStreamChanged(TTVideoEngine tTVideoEngine, int i29) {
                    VideoEngineCallback.CC.$default$onStreamChanged(this, tTVideoEngine, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i29) {
                    VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                    VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i29, int i30) {
                    VideoEngineCallback.CC.$default$onVideoSizeChanged(this, tTVideoEngine, i29, i30);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onVideoStatusException(int i29) {
                    VideoEngineCallback.CC.$default$onVideoStatusException(this, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i29) {
                    VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i29);
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str2) {
                    VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str2);
                }

                {
                    Intrinsics.checkNotNullParameter(this, "playerInfo");
                    this.a = this;
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onError(Error error) {
                    InterfaceC20049613Qd interfaceC20049613Qd = this.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("source_id:");
                    sb2.append(this.a.getSourceId());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("error:");
                    sb3.append(error);
                    SimRadar.keyScan(interfaceC20049613Qd, "SimRadarVideoEngineCallback: error", StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i29) {
                    if (Intrinsics.areEqual(this.a.getSourceId(), this.d) && this.b) {
                        if (i29 != 1) {
                            if (i29 == 2) {
                                InterfaceC20049613Qd interfaceC20049613Qd = this.a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("source_id:");
                                sb2.append(this.a.getSourceId());
                                SimRadar.keyScan(interfaceC20049613Qd, "SimRadarVideoEngineCallback: loadStateStalled", StringBuilderCache.release(sb2));
                                return;
                            }
                            return;
                        }
                        InterfaceC20049613Qd interfaceC20049613Qd2 = this.a;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("source_id:");
                        sb3.append(this.a.getSourceId());
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("duration:");
                        sb4.append(System.currentTimeMillis() - this.c);
                        SimRadar.keyScan(interfaceC20049613Qd2, "SimRadarVideoEngineCallback: LOAD_STATE_PLAYABLE", StringBuilderCache.release(sb3), StringBuilderCache.release(sb4));
                        this.b = false;
                        return;
                    }
                    this.d = "";
                    this.b = false;
                    this.c = 0L;
                }

                @Override // com.ss.ttvideoengine.VideoEngineCallback
                public final void onBufferStart(int i29, int i30, int i31) {
                    Surface surface;
                    C13XJ player = this.a.getPlayer();
                    if (player != null && (surface = player.getSurface()) != null && surface.isValid()) {
                        InterfaceC20049613Qd interfaceC20049613Qd = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("source_id:");
                        sb2.append(this.a.getSourceId());
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reason:");
                        sb3.append(i29);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("after_first_frame:");
                        sb4.append(i30);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("action:");
                        sb5.append(i31);
                        SimRadar.keyScan(interfaceC20049613Qd, "SimRadarVideoEngineCallback: onBufferStart", StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), StringBuilderCache.release(sb5));
                        this.d = this.a.getSourceId();
                        this.b = true;
                        this.c = System.currentTimeMillis();
                    }
                }
            });
            this.e.setStreamInfoListener(new InterfaceC469440IMh() { // from class: X.13X6
                @Override // X.InterfaceC469440IMh
                public final void onVideoStreamBitrateChanged(Resolution resolution, int i29) {
                    this.a.n.LJ(C20263514Ak.LIZIZ(resolution), i29);
                }
            });
            this.e.setIntOption(204, 1);
            this.e.setIntOption(12, 0);
            this.e.setIntOption(213, playerSettingCenter.getPlayerOptionSetLoopReferVideo());
            this.e.setIntOption(498, i6);
            this.e.setIntOption(509, i7);
            this.e.setIntOption(198, i8);
            this.e.setIntOption(543, i9);
            this.e.setIntOption(552, i10);
            this.e.setIntOption(575, i11);
            if (i11 == 1) {
                this.e.setIntOption(576, i12);
            }
            this.e.setIntOption(557, i15);
            this.e.setIntOption(577, i16);
            this.e.setIntOption(578, i17);
            this.e.setIntOption(580, i18);
            this.e.setFloatOption(535, fFloatValue);
            this.e.setIntOption(525, i19);
            this.e.setIntOption(371, i20);
            this.e.setIntOption(560, i21);
            this.e.setIntOption(561, i22);
            this.e.setIntOption(564, i23);
            this.e.setIntOption(565, i24);
            this.e.setIntOption(669, i25);
            this.e.setIntOption(800, i26);
            this.e.setIntOption(21, i28);
            this.e.setIntOption(703, playerSettingCenter.getEnablePreciseCacheControl());
            this.e.setIntOption(322, i3);
            C13XJ c13xj2 = this.e;
            if (i4 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            c13xj2.setQcomVpp(z2, i5);
            this.e.setIntOption(976, this.b.get(93, 0));
            this.e.setIntOption(992, 1);
            if (playerSettingCenter.getEnableMergeOnePlay() && playerSettingCenter.getEnableEventsConverge()) {
                this.e.setIntOption(1413, 1);
            }
            if (PlayerSettingCenter.getSimPlayerOnPrepareOpt()) {
                this.e.setIntOption(1414, 1);
            }
            if (PlayerSettingCenter.isFixNativeRenderSwitchInOnePlay() && (PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() || PlayerSettingCenter.isEnableSetSurfaceOptimize())) {
                z3 = true;
                this.e.setIntOption(1512, 1);
            } else {
                z3 = true;
            }
            this.e.b.LJFF(new VideoEngineInfoListener() { // from class: X.13X7
                @Override // com.ss.ttvideoengine.VideoEngineInfoListener
                public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                    C20066913Wu c20066913Wu = this.a;
                    c20066913Wu.getClass();
                    if (videoEngineInfos != null) {
                        if (TextUtils.equals(videoEngineInfos.getKey(), "mdlcacheend")) {
                            c20066913Wu.n.LJII();
                        }
                        if (TextUtils.equals(videoEngineInfos.getKey(), "renderSeekComplete")) {
                            c20066913Wu.Z.LJIJI();
                        }
                    }
                }
            });
            this.e.d.LJFF(new InterfaceC791210Uu4() { // from class: X.13XA
                @Override // X.InterfaceC791210Uu4
                public final void accept(Object obj) {
                    this.a.n.LJLLJ(((Float) obj).floatValue());
                }
            });
            this.e.b.LJFF(new VideoEngineInfoListener(this) { // from class: X.0QaZ
                public final InterfaceC20049613Qd a;
                public long b;
                public long c;
                public String d;

                {
                    Intrinsics.checkNotNullParameter(this, "playerInfo");
                    this.a = this;
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
                 */
                @Override // com.ss.ttvideoengine.VideoEngineInfoListener
                public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                    String key;
                    if (!Intrinsics.areEqual(this.d, this.a.getSourceId())) {
                        this.b = 0L;
                        this.c = 0L;
                        this.d = null;
                    }
                    this.d = this.a.getSourceId();
                    if (videoEngineInfos == null || (key = videoEngineInfos.getKey()) == null) {
                        return;
                    }
                    switch (key.hashCode()) {
                        case -1641681599:
                            if (key.equals("noRenderEndInfos")) {
                                long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
                                InterfaceC20049613Qd interfaceC20049613Qd = this.a;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("source_id:");
                                sb2.append(this.a.getSourceId());
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("duration:");
                                sb3.append(jCurrentTimeMillis);
                                SimRadar.keyScan(interfaceC20049613Qd, "SimRadarVideoEngineInfoListener: noRenderEnd", StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
                                break;
                            }
                            break;
                        case -874630054:
                            if (key.equals("noRenderStartInfos")) {
                                this.b = System.currentTimeMillis();
                                InterfaceC20049613Qd interfaceC20049613Qd2 = this.a;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("source_id:");
                                sb4.append(this.a.getSourceId());
                                SimRadar.keyScan(interfaceC20049613Qd2, "SimRadarVideoEngineInfoListener: noRenderStart", StringBuilderCache.release(sb4));
                                break;
                            }
                            break;
                        case -800725133:
                            if (key.equals("outsyncEndInfos")) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.c;
                                InterfaceC20049613Qd interfaceC20049613Qd3 = this.a;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("source_id:");
                                sb5.append(this.a.getSourceId());
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("duration:");
                                sb6.append(jCurrentTimeMillis2);
                                SimRadar.keyScan(interfaceC20049613Qd3, "SimRadarVideoEngineInfoListener: outSyncEnd", StringBuilderCache.release(sb5), StringBuilderCache.release(sb6));
                                break;
                            }
                            break;
                        case -169317876:
                            if (key.equals("outsyncStartInfos")) {
                                this.c = System.currentTimeMillis();
                                InterfaceC20049613Qd interfaceC20049613Qd4 = this.a;
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("source_id:");
                                sb7.append(this.a.getSourceId());
                                SimRadar.keyScan(interfaceC20049613Qd4, "SimRadarVideoEngineInfoListener: outSyncStart", StringBuilderCache.release(sb7));
                                break;
                            }
                            break;
                    }
                }
            });
            this.Z.LJIILIIL();
            synchronized (FFmpegLibLoaderWrapper.class) {
                if (!FFmpegLibLoaderWrapper.LIZ) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("ttmverify");
                    } catch (UnsatisfiedLinkError e) {
                        CatcherTrace.reportThrowable(e, "c.s.ttffmpeg.FFmpegLibLoaderWrapper", "tryLoadVcnverifylib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("ttmverifylite");
                            CustomVerify.LIZ();
                        } catch (UnsatisfiedLinkError e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.ttffmpeg.FFmpegLibLoaderWrapper", "tryLoadVcnverifylib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                            z3 = false;
                        }
                    }
                    FFmpegLibLoaderWrapper.LIZ = z3;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJJZ(C13ZI c13zi) {
        this.n = c13zi;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIJL(IVideoDecoderBufferListener iVideoDecoderBufferListener) {
        this.f4096t.d = iVideoDecoderBufferListener;
    }

    public final void LJJZ(Map<String, Object> map) {
        this.Z.LJJ(map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void configGaussianParams(Bundle bundle) {
        this.E.LJIIJJI(bundle, false);
    }

    @Override // com.ss.ttvideoengine.SeekCompletionListener
    public final void onCompletion(boolean z) {
        this.n.LJJZZIII(z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setAudioProcessorListener(InterfaceC20065613Wh interfaceC20065613Wh) {
        this.q.LJFF(interfaceC20065613Wh);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setEncodedKey(String str) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            c13xj.setEncodedKey(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setLooping(boolean z) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            c13xj.setLooping(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIJIIJI(boolean z) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            c13xj.setIntOption(1415, z ? 1 : 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer, X.InterfaceC20049613Qd
    public final <T> T execCommand(PlayerCommand<T> playerCommand) {
        this.Z.getClass();
        return (T) this.Z.execCommand(playerCommand);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setExternalLog(String str) {
        C13XJ player = this.f4091J.b.getPlayer();
        if (player != null) {
            player.setCustomStr(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setPlaySpeed(float f) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            PlaybackParams playbackParams = new PlaybackParams();
            playbackParams.setSpeed(f);
            c13xj.setPlaybackParams(playbackParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setRadioModeEnable(boolean z) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            c13xj.setIntOption(480, z ? 1 : 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJIJJ(IEventListener iEventListener) {
        C13X5 c13x5 = this.s;
        if (iEventListener != c13x5.c && iEventListener != null) {
            c13x5.c = iEventListener;
            C13X5.d = new WeakReference<>(c13x5.c);
            VideoEventManager.instance.setListener(C13X5.e);
        }
    }

    public final void LJJZZI(Object obj) {
        if (this.e != null && (obj instanceof String)) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                this.e.setEnterFrom(str);
            }
        }
    }

    public final void LJJZZIII(Object obj) {
        if (this.e == null) {
            return;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                this.e.setSubTag(str);
                return;
            }
        }
        this.e.setSubTag("playersdk_tt");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void configResolution(IResolution iResolution) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            if (PlayerSettingCenter.getAbrExcludeLongVideo()) {
                c13xj.setIntOption(4201, 0);
            }
            c13xj.configResolution(C20263514Ak.LIZ(iResolution));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJIIJJI(IPrePrepareEventTimeListener iPrePrepareEventTimeListener) {
        C677980Qbp c677980Qbp = this.y;
        if (iPrePrepareEventTimeListener != c677980Qbp.i) {
            c677980Qbp.i = iPrePrepareEventTimeListener;
            if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EnginePrePrepareEventTimeHelper：setPrePrepareEventTimeListener listener  = ");
                sb.append(iPrePrepareEventTimeListener);
                PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJIJ(INorPrepareEventTimeListener iNorPrepareEventTimeListener) {
        C677180QaX c677180QaX = this.z;
        if (iNorPrepareEventTimeListener != c677180QaX.i) {
            c677180QaX.i = iNorPrepareEventTimeListener;
            if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setNorPrepareEventTimeListener listener  = ");
                sb.append(iNorPrepareEventTimeListener);
                PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJJLL(Map<String, Object> map) {
        if (map.get("is_dash") == null || !((Boolean) map.get("is_dash")).booleanValue()) {
            String strLIZIZ = C20049913Qg.LIZIZ("header_check_sum", map);
            if (!TextUtils.isEmpty(strLIZIZ)) {
                this.e.setIntOption(313, 1);
                this.e.setStringOption(662, strLIZIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJIJJLI(int i) {
        int prepareStoryValue;
        C1795700wij c1795700wij = this.p;
        c1795700wij.getClass();
        PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
        if (1 == playerSettingCenter.getPLAYER_SET_ENABLE_THREAD_PRIORIT()) {
            PlayerThreadPriorityConfig player_thread_priority_config = playerSettingCenter.getPLAYER_THREAD_PRIORITY_CONFIG();
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            prepareStoryValue = 0;
                        } else {
                            prepareStoryValue = player_thread_priority_config.getCleanStoryValue();
                        }
                    } else {
                        prepareStoryValue = player_thread_priority_config.getReleaseStoryValue();
                    }
                } else {
                    prepareStoryValue = player_thread_priority_config.getPreprepareStoryValue();
                }
            } else {
                prepareStoryValue = player_thread_priority_config.getPrepareStoryValue();
            }
            C13XJ player = c1795700wij.b.getPlayer();
            if (player != null) {
                player.setIntOption(562, 1);
                player.setIntOption(570, prepareStoryValue);
                player.setIntOption(563, prepareStoryValue);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIIZI(List<Surface> list) {
        try {
            if (this.e != null && list != null && list.size() > 0) {
                this.e.setExtraSurface(null, 3);
                for (Surface surface : list) {
                    if (surface != null && surface.isValid()) {
                        if (PlayerLog.LIZ) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setExtraSurfaces extraSurface = ");
                            sb.append(surface);
                            sb.append(", this = ");
                            sb.append(this);
                            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                        }
                        this.e.setExtraSurface(surface, 1);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "seexsur5", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(this, "setExtraSurfaces", new UnknownError(e), new Object[0]);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void seekTo(float f) {
        try {
            if (this.e != null) {
                int duration = (int) (f * 0.01d * r4.getDuration());
                this.n.LJLLLLLL(f, duration);
                this.Z.onSeekStart();
                this.e.seekTo(duration, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "seet", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(this, "seekTo", new UnknownError(e), Float.valueOf(f));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LIZIZ(boolean z) {
        boolean z2 = false;
        SimRadar.keyScan(this, "reset", this.e, this.i);
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset  mPlayer = ");
            sb.append(this.e);
            sb.append(", surface = ");
            sb.append(C13Y0.LJ(LJJLJ()));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        C13XJ c13xj = this.e;
        PlaybackParams playbackParams = new PlaybackParams();
        playbackParams.setSpeed(1.0f);
        c13xj.setPlaybackParams(playbackParams);
        if (!z && (this.b.get(34) == 1 || this.y.c)) {
            z2 = true;
        }
        this.Z.LJJLIIIJILLIZJL(z2);
        if (!z2) {
            this.e.setListener(null);
            if (PlayerSettingCenter.isSyncSetSurface()) {
                this.e.release();
                setSurface(null);
            } else {
                LJJLIIIJLJLI();
                this.e.release();
                this.e.setSurface(null);
            }
            this.e = null;
            LJJLIL();
        } else {
            this.e.pause();
            if (PlayerSettingCenter.isSyncSetSurface()) {
                setSurface(null);
            } else {
                LJJLIIIJLJLI();
                this.e.setSurface(null);
            }
        }
        this.g = null;
        this.Z.LJJJJLI(z2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final float LJJI(int i) {
        long currentPosition;
        int duration;
        C13XJ c13xj = this.e;
        if (c13xj == null) {
            return -1.0f;
        }
        int iHashCode = 0;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 4) {
                            if (i != 5) {
                                switch (i) {
                                    case 8:
                                        currentPosition = c13xj.getLongOption(60);
                                        break;
                                    case 9:
                                        duration = c13xj.getIntOption(42);
                                        break;
                                    case 11:
                                        duration = c13xj.getIntOption(660);
                                        break;
                                    case 12:
                                        C20065913Wk c20065913Wk = this.E;
                                        C0IMW c0imw = c20065913Wk.C;
                                        c0imw.LIZ = c20065913Wk.w;
                                        c0imw.LJ = c20065913Wk.x;
                                        break;
                                    case 13:
                                        duration = c13xj.getIntOption(59);
                                        break;
                                    case 14:
                                        currentPosition = c13xj.getLongOption(64);
                                        break;
                                    case 15:
                                        currentPosition = c13xj.getVideoEngineDataSource().LIZIZ(15);
                                        break;
                                    case 16:
                                        duration = c13xj.hashCode();
                                        break;
                                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                        Surface surfaceLJJLJ = LJJLJ();
                                        if (surfaceLJJLJ != null) {
                                            iHashCode = surfaceLJJLJ.hashCode();
                                        }
                                        break;
                                    case 18:
                                        duration = c13xj.getIntOption(4);
                                        break;
                                    case 19:
                                        duration = c13xj.getIntOption(88);
                                        break;
                                }
                                return -1.0f;
                            }
                            currentPosition = c13xj.getLongOption(61);
                        } else {
                            currentPosition = c13xj.getLongOption(62);
                        }
                    } else {
                        return c13xj.getFloatOption(71);
                    }
                } else {
                    duration = c13xj.getDuration();
                }
                return duration;
            }
            currentPosition = getCurrentPosition();
            return currentPosition;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "gi", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(this, "getInfo", new UnknownError(e), Integer.valueOf(i));
            return -1.0f;
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJIILL(EffectInfo effectInfo) {
        C13XJ player;
        String str;
        int i;
        String strRelease;
        String str2;
        int i2;
        C20065913Wk c20065913Wk = this.E;
        c20065913Wk.getClass();
        if (!PlayerSettingCenter.getForceCloseEffect() && (player = c20065913Wk.b.getPlayer()) != null && c20065913Wk.s != 1) {
            if (effectInfo == null) {
                c20065913Wk.LJIIL();
                return;
            }
            int i3 = effectInfo.LIZ;
            if (i3 != 5) {
                boolean z = false;
                if (i3 != 1 && c20065913Wk.LJIJJ(23, 2) == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setEffect ttplayer = ");
                    sb.append(c20065913Wk);
                    if (c20065913Wk.LJIJJ(19, 2) != 1) {
                        strRelease = "The lut filter is not being used!!!";
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Lut filter is in use!!!effectInfo = ");
                        sb2.append(effectInfo.toString());
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    sb.append(strRelease);
                    StringBuilderCache.release(sb);
                    Bundle bundle = new Bundle();
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                if (i3 == 5) {
                                    bundle.putInt("action", 32);
                                    bundle.putInt("effect_type", 31);
                                    c20065913Wk.q = 4;
                                }
                            } else {
                                List<Bitmap> list = effectInfo.LIZLLL;
                                if (list == null) {
                                    throw new NullPointerException("isEmpty");
                                }
                                bundle.putInt("action", 22);
                                bundle.putParcelable("lut_bitmap", list.get(0));
                                c20065913Wk.q = 3;
                            }
                        } else {
                            List<Float> list2 = effectInfo.LIZJ;
                            if (list2 == null || list2.isEmpty()) {
                                return;
                            }
                            int i4 = effectInfo.LJFF;
                            if (i4 > -1 && i4 < list2.size()) {
                                bundle.putFloat("float_value", list2.get(i4).floatValue());
                                bundle.putInt("index", i4);
                            } else {
                                bundle.putFloat("float_value", list2.get(0).floatValue());
                            }
                            bundle.putInt("action", 20);
                            c20065913Wk.q = 3;
                        }
                    } else {
                        bundle.putInt("action", 19);
                        bundle.putInt("int_value", effectInfo.LJ ? 1 : 0);
                        StringBuilder sb3 = StringBuilderCache.get();
                        if (effectInfo.LJ) {
                            str2 = "open";
                        } else {
                            str2 = "close";
                        }
                        sb3.append(str2);
                        sb3.append("Lut filter");
                        StringBuilderCache.release(sb3);
                        if (effectInfo.LJ) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        c20065913Wk.q = i2;
                    }
                    if (effectInfo.LIZIZ == 1) {
                        bundle.putInt("effect_type", 2);
                    }
                    player.setEffect(bundle);
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setEffect ttplayer = ");
                sb4.append(c20065913Wk);
                sb4.append(" The lut filter is not initialized!!! Coming soon");
                if (i3 == 1) {
                    str = "Active initialization";
                } else {
                    str = "Passive initialization";
                }
                sb4.append(str);
                StringBuilderCache.release(sb4);
                C13XJ player2 = c20065913Wk.b.getPlayer();
                if (player2 == null || c20065913Wk.s == 1) {
                    return;
                }
                if (effectInfo.LIZLLL == null) {
                    c20065913Wk.LJIIL();
                    return;
                }
                if (player2.getIntOption(199) == 1) {
                    z = true;
                }
                boolean zIsPrepared = player2.isPrepared();
                if (!z && c20065913Wk.LJIJJ(23, 2) != 1) {
                    String str3 = "Before calling play";
                    if (zIsPrepared && (i = Build.VERSION.SDK_INT) <= 23) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Filtered out initialization EffectInfo build version = ");
                        sb5.append(i);
                        sb5.append("Before calling play");
                        StringBuilderCache.release(sb5);
                        return;
                    }
                    player2.setIntOption(199, 1);
                    c20065913Wk.l = 1;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("build version = ");
                    sb6.append(Build.VERSION.SDK_INT);
                    if (zIsPrepared) {
                        str3 = "During playback";
                    }
                    sb6.append(str3);
                    sb6.append("Set to turn on off-screen rendering!");
                    StringBuilderCache.release(sb6);
                    c20065913Wk.LJIILLIIL(effectInfo);
                    return;
                }
                c20065913Wk.LJIILLIIL(effectInfo);
                return;
            }
            player.clearTextureRef();
        }
    }

    public final synchronized void LJJLIIIJLLLLLLLZ(final Surface surface) {
        final SurfaceHolder surfaceHolderLIZ;
        int i;
        Surface surface2;
        if (this.e == null) {
            return;
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceNew surface = ");
            sb.append(C13Y0.LJ(surface));
            sb.append(", this = ");
            sb.append(this);
            sb.append(", mPlayer.getSurfaceHolderSurface  = ");
            if (this.e.getSurfaceHolder() != null) {
                surface2 = this.e.getSurfaceHolder().getSurface();
            } else {
                surface2 = null;
            }
            sb.append(C13Y0.LJ(surface2));
            sb.append(", mPlayer.getSurface = ");
            sb.append(C13Y0.LJ(this.e.getSurface()));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        this.Z.LJIIZILJ(surface);
        final SurfaceHolder surfaceHolder = this.e.getSurfaceHolder();
        if (surface == null) {
            if (surfaceHolder == null) {
                if (this.e.getSurface() != null) {
                    this.e.setSurface(null);
                    this.j = null;
                }
            } else {
                C13XY c13xyLIZJ = C13XX.LIZJ(surfaceHolder.getSurface());
                if (c13xyLIZJ != null) {
                    c13xyLIZJ.LIZIZ = 0;
                }
                this.e.setSurfaceHolder(null);
                C13XX.LJ(surfaceHolder.getSurface());
                this.k = null;
            }
        } else {
            C13XY c13xyLIZJ2 = C13XX.LIZJ(surface);
            if (c13xyLIZJ2 != null && (surfaceHolderLIZ = c13xyLIZJ2.LIZ()) != null) {
                if (surfaceHolder != surfaceHolderLIZ) {
                    C13XY c13xyLIZJ3 = C13XX.LIZJ(surface);
                    if (c13xyLIZJ3 != null && (i = c13xyLIZJ3.LIZIZ) != 0 && i != this.e.hashCode()) {
                        if (PlayerLog.LIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setSurfaceNew, register pending operation, surface = ");
                            sb2.append(C13Y0.LJ(surface));
                            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb2));
                        }
                        C13XF c13xf = new C13XF() { // from class: X.13X0
                            @Override // X.C13XF
                            public final void LIZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                                C20066913Wu c20066913Wu = this.LIZ;
                                Surface surface3 = surface;
                                SurfaceHolder surfaceHolder2 = surfaceHolder;
                                SurfaceHolder surfaceHolder3 = surfaceHolderLIZ;
                                C13XJ c13xj = c20066913Wu.e;
                                if (c13xj != null && !c13xj.isReleased()) {
                                    if (PlayerLog.LIZ) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("setSurfaceNew, running pending setsurfaceholder operation, surface = ");
                                        sb3.append(C13XX.LJIIIIZZ(surface3));
                                        PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb3));
                                    }
                                    c20066913Wu.LJJLIIJ(surface3, surfaceHolder2, surfaceHolder3);
                                }
                            }
                        };
                        TransmitHandler transmitHandler = new TransmitHandler();
                        QmiHandler.setName2(transmitHandler, "TTPlayer_doSetSurfaceNew");
                        TransmitHandler targetHandler = transmitHandler;
                        Intrinsics.checkNotNullParameter(targetHandler, "targetHandler");
                        C13XY c13xyLIZJ4 = C13XX.LIZJ(surface);
                        if (c13xyLIZJ4 != null) {
                            c13xyLIZJ4.LIZJ = new WeakReference<>(c13xf);
                            c13xyLIZJ4.LIZLLL = targetHandler;
                        }
                    } else {
                        LJJLIIJ(surface, surfaceHolder, surfaceHolderLIZ);
                    }
                } else if (PlayerLog.LIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setSurfaceNew, already set surfaceHolder = ");
                    sb3.append(C13Y0.LJ(surfaceHolder.getSurface()));
                    sb3.append(" before, ignore this time.");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb3));
                }
            } else {
                if (surfaceHolder != null) {
                    C13XY c13xyLIZJ5 = C13XX.LIZJ(surfaceHolder.getSurface());
                    if (c13xyLIZJ5 != null) {
                        c13xyLIZJ5.LIZIZ = 0;
                    }
                    this.e.setSurfaceHolder(null);
                    this.k = null;
                }
                if (PlayerLog.LIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("setSurfaceNew, call setSurface, surface = ");
                    sb4.append(C13Y0.LJ(surface));
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb4));
                }
                if (getSurface() != surface) {
                    this.e.setSurface(surface);
                } else if (PlayerLog.LIZ) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("setSurfaceNew, already set surface = ");
                    sb5.append(C13Y0.LJ(surface));
                    sb5.append(" before, ignore this time.");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb5));
                }
                this.j = surface;
            }
        }
        this.Z.LJIILJJIL(surface);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void configManualResolution(ManualResolution manualResolution) {
        boolean z;
        if (PlayerSettingCenter.isJingXuanEnableManualSelect() && this.e != null) {
            if (manualResolution == null) {
                manualResolution = ManualResolution.Manual_Auto;
            }
            SessionManager sessionManager = SessionManager.LJJIIZ;
            Session sessionLJFF = sessionManager.LJFF(this.i);
            boolean z2 = true;
            int bitRate = 0;
            if (sessionLJFF != null && sessionLJFF.isSupportManualResolution) {
                ManualResolution manualResolutionLJI = LJI();
                if (manualResolutionLJI == manualResolution) {
                    return;
                }
                C13ZN c13znLJIIIZ = sessionManager.LJIIIZ(this.i);
                if (c13znLJIIIZ != null) {
                    ManualResolution manualResolution2 = ManualResolution.Manual_Auto;
                    if (manualResolution == manualResolution2) {
                        c13znLJIIIZ.LIZLLL++;
                        c13znLJIIIZ.LJIILL = 3;
                    } else if (manualResolutionLJI == manualResolution2) {
                        c13znLJIIIZ.LJ++;
                        c13znLJIIIZ.LJIILL = 4;
                    } else if (manualResolutionLJI.getResolutionInt() > manualResolution.getResolutionInt()) {
                        c13znLJIIIZ.LIZJ++;
                        c13znLJIIIZ.LJIILL = 2;
                    } else {
                        c13znLJIIIZ.LIZIZ++;
                        c13znLJIIIZ.LJIILL = 1;
                    }
                    c13znLJIIIZ.LJIILJJIL = System.currentTimeMillis();
                }
                sessionManager.LJJIZ(manualResolution);
                C13OG c13ogLIZIZ = C01VX.LIZ().getBitrateManager().LIZIZ(sessionLJFF.urlModel, sessionLJFF.dashVideoModel, sessionLJFF.isUserSetSuperResolution, manualResolution);
                if (c13ogLIZIZ != null && !TextUtils.isEmpty(c13ogLIZIZ.LJFF)) {
                    IResolution currentResolution = getCurrentResolution();
                    if (currentResolution != c13ogLIZIZ.LJ) {
                        HashMap map = new HashMap();
                        map.put(18, c13ogLIZIZ.LJFF);
                        if (!TextUtils.isEmpty(c13ogLIZIZ.LJI)) {
                            map.put(28, c13ogLIZIZ.LJI);
                        }
                        this.e.configParams(C20263514Ak.LIZ(c13ogLIZIZ.LJ), map);
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z3 = this.h;
                    boolean z4 = c13ogLIZIZ.LJIIIZ;
                    if (z3 != z4) {
                        C13XJ c13xj = this.e;
                        this.h = z4;
                        if (c13xj != null) {
                            if (z4) {
                                if (this.E.LJIJ(null)) {
                                    c13xj.openTextureSR(true, true);
                                }
                            } else {
                                c13xj.openTextureSR(true, false);
                            }
                        }
                    }
                    if (z) {
                        return;
                    }
                    IPlayer.IPlayerListener iPlayerListener = this.n;
                    SimBitRate simBitRate = c13ogLIZIZ.LIZ;
                    if (simBitRate != null) {
                        bitRate = simBitRate.getBitRate();
                    }
                    iPlayerListener.LJ(currentResolution, bitRate);
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config manual resolution but session is ");
            if (sessionLJFF != null) {
                z2 = false;
            }
            sb.append(z2);
            sb.append(" or is not Support");
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setSurface(Surface surface) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            Surface surface2 = c13xj.getSurface();
            String str = this.i;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            C13YE c13ye = new C13YE(str, surface2, surface, false);
            C20091713ce.LJIJI.LJIJ.onEvent$playerkit_simapicommon_release(c13ye);
            C20091813cf.LJIJI.LJIJ.onEvent$playerkit_simapicommon_release(c13ye);
            C20091913cg.LJIJI.LJIJ.onEvent$playerkit_simapicommon_release(c13ye);
            if (PlayerSettingCenter.isSyncSetSurface()) {
                try {
                    LJJLIIIJLLLLLLLZ(surface);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.ttp", "dosesur", "java/lang/Exception", ProfileManager.VERSION);
                    if (PlayerLog.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doSetSurface, surface = ");
                        sb.append(C13Y0.LJ(surface));
                        PlayerLog.LJ("TTPlayer", StringBuilderCache.release(sb), e);
                    }
                }
            } else {
                try {
                    if (this.e != null) {
                        if (PlayerLog.LIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setSurface surface = ");
                            sb2.append(C13Y0.LJ(surface));
                            sb2.append(", this = ");
                            sb2.append(this);
                            sb2.append(", mSurfaceViewSurface = ");
                            sb2.append(C13Y0.LJ(this.k));
                            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb2));
                        }
                        if (surface == null) {
                            this.Z.LJIIZILJ(surface);
                            if (this.k != null) {
                                LJJLIIIJLJLI();
                            } else {
                                if (PlayerLog.LIZ) {
                                    PlayerLog.LIZIZ("TTPlayer", "setSurface null");
                                }
                                this.e.setSurface(surface);
                                this.j = null;
                            }
                            this.Z.LJIILJJIL(surface);
                        } else {
                            SurfaceHolder surfaceHolderLIZIZ = C13XX.LIZIZ(surface);
                            if (surfaceHolderLIZIZ != null) {
                                if ((!PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() && surface != this.k) || (PlayerSettingCenter.isFixTwoCasesVideoSeemsFreeze() && this.e.getSurfaceHolder() != surfaceHolderLIZIZ)) {
                                    if (this.j != null) {
                                        if (PlayerLog.LIZ) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("setSurface, setSurfaceHolder, clear player original surface, mTextureViewSurface = ");
                                            sb3.append(this.j);
                                            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb3));
                                        }
                                        this.e.setSurface(null);
                                        this.j = null;
                                    }
                                    if (PlayerLog.LIZ) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("setSurface, call setSurfaceHolder, surface = ");
                                        sb4.append(C13Y0.LJ(surface));
                                        PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb4));
                                    }
                                    this.Z.LJIIZILJ(surface);
                                    this.e.setIntOption(611, 1);
                                    this.e.setIntOption(950, PlayerSettingCenter.INSTANCE.getSendMsgTimeoutInTTVideoEngine());
                                    if (PlayerSettingCenter.isEnableSetSurfaceGeometryForTextureRender()) {
                                        this.e.setIntOption(1503, 1);
                                    }
                                    this.e.setSurfaceHolder(surfaceHolderLIZIZ);
                                    this.k = surface;
                                    this.Z.LJIILJJIL(surface);
                                } else if (PlayerLog.LIZ) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("setSurface, already set surfaceHolder = ");
                                    sb5.append(surfaceHolderLIZIZ);
                                    sb5.append(" before, ignore this time.");
                                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb5));
                                }
                            } else {
                                if (this.k != null) {
                                    LJJLIIIJLJLI();
                                }
                                if (PlayerLog.LIZ) {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("setSurface, call setSurface, surface = ");
                                    sb6.append(surface);
                                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb6));
                                }
                                this.Z.LJIIZILJ(surface);
                                this.e.setSurface(surface);
                                this.j = surface;
                                this.Z.LJIILJJIL(surface);
                            }
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pl.sd.im.ttp", "dosesur", "java/lang/Exception", ProfileManager.VERSION);
                    SimRadar.errorScan(this, "setSurface", new UnknownError(e2), new Object[0]);
                    if (PlayerLog.LIZ) {
                        PlayerLog.LJ("TTPlayer", "setSurface exception occur", e2);
                    }
                }
            }
            String str3 = this.i;
            if (str3 != null) {
                str2 = str3;
            }
            C13YE c13ye2 = new C13YE(str2, surface2, surface, true);
            C20091713ce.LJIJI.LJIJ.onEvent$playerkit_simapicommon_release(c13ye2);
            C20091813cf.LJIJI.LJIJ.onEvent$playerkit_simapicommon_release(c13ye2);
            C20091913cg.LJIJI.LJIJ.onEvent$playerkit_simapicommon_release(c13ye2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIJ(String str, Map<String, Object> map) {
        LJJLJLI(null, str, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIJLIJ(DashPlayInfo dashPlayInfo, Map<String, Object> map) {
        LJJLJLI(dashPlayInfo, null, map);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void configCropParams(boolean z, Bundle bundle) {
        this.E.LJII(z, bundle);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.13XB] */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJIIJ(String str, ILogObtainListener iLogObtainListener) {
        C20067113Ww c20067113Ww = this.f4091J;
        c20067113Ww.d = iLogObtainListener;
        C13XJ player = c20067113Ww.b.getPlayer();
        if (player != null) {
            try {
                if (c20067113Ww.c == null) {
                    c20067113Ww.c = new C0IMR() { // from class: X.13XB
                    };
                }
                player.setExternLogListener(c20067113Ww.c, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.eng8", "sellis", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void LJJJLIIL(int i, int i2) {
        C13XJ c13xj = this.e;
        if (c13xj != null) {
            c13xj.setIntOption(24, Integer.valueOf(i).intValue());
            this.e.setIntOption(25, Integer.valueOf(i2).intValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void setVolume(float f, float f2) {
        C20065713Wi c20065713Wi = this.W;
        c20065713Wi.getClass();
        try {
            C13XJ player = c20065713Wi.b.getPlayer();
            if (player != null) {
                player.setVolume(f, f2);
            }
            c20065713Wi.d = f;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.dat3.eng11", "sevo", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.errorScan(c20065713Wi.b, "setVolume", new UnknownError(e), Float.valueOf(f), Float.valueOf(f2));
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.impl.BasePlayer, com.ss.android.ugc.aweme.player.sdk.api.IPlayer
    public final void configLayoutParams(int i, Bundle bundle) {
        C13XJ player;
        C20065913Wk c20065913Wk = this.E;
        c20065913Wk.getClass();
        if (!PlayerSettingCenter.getForceCloseEffect() && PlayerSettingCenter.INSTANCE.getOPEN_CROP_SR() && (player = c20065913Wk.b.getPlayer()) != null && c20065913Wk.s != 1) {
            player.setIntOption(4, i);
            if (bundle != null && bundle.containsKey("float_value")) {
                if (i == 0 || i == 2) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("action", 27);
                    bundle2.putInt("effect_type", 11);
                    bundle2.putFloat("float_value", bundle.getFloat("float_value"));
                    player.setEffect(bundle2);
                    c20065913Wk.p = 1;
                }
            }
        }
    }

    public final void LJJLIIJ(Surface surface, SurfaceHolder surfaceHolder, SurfaceHolder surfaceHolder2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C13XY c13xyLIZJ;
        if (getSurface() != null) {
            this.e.setSurface(null);
            this.j = null;
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSurfaceNew, call setSurfaceHolder, surface = ");
            sb.append(C13Y0.LJ(surface));
            PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
        }
        this.e.setIntOption(611, 1);
        this.e.setIntOption(950, PlayerSettingCenter.INSTANCE.getSendMsgTimeoutInTTVideoEngine());
        if (PlayerSettingCenter.isEnableSetSurfaceGeometryForTextureRender()) {
            this.e.setIntOption(1503, 1);
        }
        this.e.setSurfaceHolder(surfaceHolder2);
        this.k = surface;
        if (surfaceHolder != null && (c13xyLIZJ = C13XX.LIZJ(surfaceHolder.getSurface())) != null) {
            c13xyLIZJ.LIZIZ = 0;
        }
        int iHashCode = this.e.hashCode();
        C13XY c13xyLIZJ2 = C13XX.LIZJ(surface);
        if (c13xyLIZJ2 != null) {
            c13xyLIZJ2.LIZIZ = iHashCode;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.13Xu] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.13Ql] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.13Vn] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.13QX] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wij] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.13Qc] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.13P5] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.13Qw] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0QZu] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.13Yp] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.13Qa] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0QZq] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.13X3] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0wii] */
    public C20066913Wu(Context context, boolean z, SparseIntArray sparseIntArray, SparseArray sparseArray, PlayerConfig playerConfig) {
        List<C1757460vj3> list;
        super(context, sparseIntArray, sparseArray, playerConfig);
        this.f4095m = new VideoEngineCallback() { // from class: X.13Xu
            public int a;
            public int b;

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ String getEncryptedLocalTime() {
                return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
                VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onAVBadInterlaced(Map map) {
                VideoEngineCallback.CC.$default$onAVBadInterlaced(this, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferEnd(int i) {
                VideoEngineCallback.CC.$default$onBufferEnd(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onBufferStart(int i, int i2, int i3) {
                VideoEngineCallback.CC.$default$onBufferStart(this, i, i2, i3);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onError(Error error) {
                VideoEngineCallback.CC.$default$onError(this, error);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onFrameDraw(int i, Map map) {
                VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onInfoIdChanged(int i) {
                VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                VideoEngineCallback.CC.$default$onLoadStateChanged(this, tTVideoEngine, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onSARChanged(int i, int i2) {
                VideoEngineCallback.CC.$default$onSARChanged(this, i, i2);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStatusException(int i) {
                VideoEngineCallback.CC.$default$onVideoStatusException(this, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
                VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
                VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                this.c.n.LJIIIZ();
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onCompletion(TTVideoEngine tTVideoEngine) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCompletion() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("]");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                this.c.n.onCompletion();
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepare(TTVideoEngine tTVideoEngine) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPrepare() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("]");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                this.c.n.onPrepare();
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                C20066913Wu c20066913Wu;
                C13XJ c13xj;
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPrepared() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("]");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                this.c.n.onPrepared();
                if (TextUtils.isEmpty(this.c.g) && (c13xj = (c20066913Wu = this.c).e) != null) {
                    c20066913Wu.g = c13xj.getCurrentPlayPath();
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReadyForDisplay() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("]");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                this.c.n.LIZ();
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                boolean z2;
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRenderStart() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("] mFromResume:");
                    sb.append(this.c.f);
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                C20066913Wu c20066913Wu = this.c;
                if (c20066913Wu.f) {
                    c20066913Wu.n.LJIIJJI();
                    return;
                }
                IPlayer.IPlayerListener iPlayerListener = c20066913Wu.n;
                if (c20066913Wu.k != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iPlayerListener.LJFF(new C20069613Xv(z2));
                this.c.getDuration();
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
                this.c.n.LJIIJ(i);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onStreamChanged() called with: type = [");
                    sb.append(i);
                    sb.append("]");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onBufferingUpdate() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("], percent = [");
                    sb.append(i);
                    sb.append("], renderDevice = ");
                    sb.append(tTVideoEngine.getIntOption(1071));
                    sb.append(", isplaybackUsedSR = ");
                    sb.append(tTVideoEngine.isplaybackUsedSR());
                    sb.append(", video size = ");
                    sb.append(this.a);
                    sb.append("x");
                    sb.append(this.b);
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                long duration = (long) (this.c.getDuration() * (i / 100.0f));
                this.c.n.LJIIL(duration);
                this.c.n.LJI(i, duration);
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPlaybackStateChanged() called with: engine = [");
                    sb.append(tTVideoEngine);
                    sb.append("], playbackState = [");
                    sb.append(i);
                    sb.append("]");
                    PlayerLog.LIZIZ("TTPlayer", StringBuilderCache.release(sb));
                }
                if (i == 1) {
                    this.c.n.onPlaying();
                } else if (i == 0) {
                    this.c.n.onPlayStop();
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.c.n.onPlayPause();
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                C20066913Wu c20066913Wu = this.c;
                SimRadar.keyScan(c20066913Wu, "onVideoSizeChanged: ", c20066913Wu.i, Integer.valueOf(i), Integer.valueOf(i2));
                this.c.n.onVideoSizeChanged(i, i2);
                this.a = i;
                this.b = i2;
            }

            @Override // com.ss.ttvideoengine.VideoEngineCallback
            public final void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map<Integer, String> map) {
                this.c.n.onFrameAboutToBeRendered(i, j, j2, map);
            }
        };
        this.n = new IPlayer.IPlayerListener() { // from class: X.1Isg
            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void LIZ() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LIZIZ(int i, int i2, String str) {
                IPlayer.IPlayerListener.CC.$default$onMaskInfoCallback(this, i, i2, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LIZJ() {
                IPlayer.IPlayerListener.CC.$default$doPredemux(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LIZLLL(int i, int i2) {
                IPlayer.IPlayerListener.CC.$default$onCurrentPlaybackTimeUpdate(this, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void LJ(IResolution iResolution, int i) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void LJFF(C20069613Xv c20069613Xv) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJI(int i, long j) {
                IPlayer.IPlayerListener.CC.$default$onBuffered(this, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJII() {
                IPlayer.IPlayerListener.CC.$default$onCompleteLoaded(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void LJIIIIZZ(int i, int i2, Object obj, Map map) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJIIIZ() {
                IPlayer.IPlayerListener.CC.$default$onVideoSecondFrame(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJIIJ(int i) {
                IPlayer.IPlayerListener.CC.$default$onVideoEngineAutoReleased(this, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJIIJJI() {
                IPlayer.IPlayerListener.CC.$default$onRenderFromResume(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void LJIIL(long j) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJJZZIII(boolean z2) {
                IPlayer.IPlayerListener.CC.$default$onSeekEnd(this, z2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJLLJ(float f) {
                IPlayer.IPlayerListener.CC.$default$onSpeedChanged(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void LJLLLLLL(float f, int i) {
                IPlayer.IPlayerListener.CC.$default$onSeekStart(this, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void onBuffering(boolean z2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void onCompletion() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                IPlayer.IPlayerListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void onPlayPause() {
                IPlayer.IPlayerListener.CC.$default$onPlayPause(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void onPlayStop() {
                IPlayer.IPlayerListener.CC.$default$onPlayStop(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public /* bridge */ /* synthetic */ void onPlayerInternalEvent(int i, JSONObject jSONObject) {
                IPlayer.IPlayerListener.CC.$default$onPlayerInternalEvent(this, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void onPlaying() {
                IPlayer.IPlayerListener.CC.$default$onPlaying(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final /* synthetic */ void onPrepare() {
                IPlayer.IPlayerListener.CC.$default$onPrepare(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void onPrepared() {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.IPlayer.IPlayerListener
            public final void onVideoSizeChanged(int i, int i2) {
            }
        };
        final EngineDaspParamHelper engineDaspParamHelper = new EngineDaspParamHelper(this);
        this.o = engineDaspParamHelper;
        this.p = new C20049813Qf(this) { // from class: X.0wij
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJLIIIIJ() {
                int player_set_thread_pool_stack_size;
                PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
                if (playerConfigLJJJJL != null && 1 == playerConfigLJJJJL.LJJI && (player_set_thread_pool_stack_size = PlayerSettingCenter.INSTANCE.getPLAYER_SET_THREAD_POOL_STACK_SIZE()) > 0) {
                    try {
                        Class cls = Integer.TYPE;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(TTPlayerConfiger.class.getDeclaredMethod("setValue", cls, cls), null, new Object[]{25, Integer.valueOf(player_set_thread_pool_stack_size)});
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.eng9", "sethpoosta4si", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> map) {
                C13XJ player;
                PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
                if (playerConfigLJJJJL == null || (player = this.b.getPlayer()) == null) {
                    return;
                }
                player.setIntOption(411, playerConfigLJJJJL.LJJI);
            }
        };
        this.q = new C20065413Wf(this);
        this.r = new C20049813Qf(this) { // from class: X.13X3
            public final C469140ILd c = new C469140ILd(this);

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJIILIIL() {
                C13XJ player = this.b.getPlayer();
                if (player == null) {
                    return;
                }
                int i = this.b.getOptions().get(59, 0);
                player.setIntOption(664, i);
                if (1 == i) {
                    player.setPlayerEventListener(this.c);
                }
            }
        };
        this.s = new C13X5(this);
        this.f4096t = new C20099613dv(this);
        this.u = new C676740QZp(this);
        this.v = new C20044913Oi(this);
        this.w = new C20049813Qf(this) { // from class: X.0wii
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final int getOrder() {
                return Integer.MIN_VALUE;
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJIILIIL() {
                C13XJ player = this.b.getPlayer();
                if (player != null) {
                    player.setIntOption(566, 1);
                }
                LJFF(2);
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> map) {
                LJFF(3);
            }

            public final void LJFF(int i) {
                PlayerConfig playerConfigLJJJJL;
                List<C1757460vj3> list2;
                Object obj;
                C13XJ player = this.b.getPlayer();
                if (player != null && (playerConfigLJJJJL = this.b.LJJJJL()) != null && (list2 = playerConfigLJJJJL.LJJJJLL) != null && list2.size() > 0) {
                    synchronized (list2) {
                        for (C1757460vj3 c1757460vj3 : list2) {
                            if (c1757460vj3 != null && (obj = c1757460vj3.LIZIZ) != null && c1757460vj3.LIZLLL == i) {
                                try {
                                    int i2 = c1757460vj3.LIZJ;
                                    if (i2 == 1) {
                                        player.setIntOption(c1757460vj3.LIZ, ((Integer) obj).intValue());
                                    } else if (i2 == 2) {
                                        player.setLongOption(c1757460vj3.LIZ, ((Long) obj).longValue());
                                    } else if (i2 == 3) {
                                        player.setFloatOption(c1757460vj3.LIZ, ((Float) obj).floatValue());
                                    } else if (i2 == 4) {
                                        player.setStringOption(c1757460vj3.LIZ, (String) obj);
                                    } else if (i2 == 5) {
                                        player.setStringOption(c1757460vj3.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) obj));
                                    } else if (i2 == 6) {
                                        player.setStringOption(c1757460vj3.LIZ, ((JSONArray) obj).toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.eng14", "uplaopt5", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
            }
        };
        this.x = new C20049813Qf(this, engineDaspParamHelper) { // from class: X.13Ql
            public int d;
            public int g;
            public final EngineDaspParamHelper h;
            public boolean c = true;
            public int e = -1;
            public int f = -1;

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIIJ() {
                String str;
                HashMap map = new HashMap();
                if (this.c) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("prerender_need_check_cache_size", str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.f);
                sb.append("");
                map.put("prerender_size_form_file_offset", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.d);
                sb2.append("");
                map.put("player_read_data_mode", StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.e);
                sb3.append("");
                map.put("player_read_data_size", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.g);
                sb4.append("");
                map.put("play_init_start_time", StringBuilderCache.release(sb4));
                return map;
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> map) {
                int i;
                int dynamicPrerenderRequestSizeNoCheckMin;
                int dynamicPrerenderRequestSizeNoCheckMax;
                int i2;
                SimPlayOption simPlayOption;
                SimVideoExtra simVideoExtra;
                C13XJ player = this.b.getPlayer();
                if (player == null) {
                    return;
                }
                boolean zBooleanValue = ((Boolean) map.get("prepare_only")).booleanValue();
                PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
                if (playerConfigLJJJJL == null || (i = playerConfigLJJJJL.LJJIFFI) <= 0) {
                    i = 512000;
                }
                this.e = -1;
                this.f = -1;
                boolean zBooleanValue2 = ((Boolean) map.get("header_prepare_only_range_request")).booleanValue();
                this.c = ((Boolean) map.get("header_prepare_need_check_cache_size")).booleanValue();
                PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
                int dynamicPrerenderRequestSizeType = playerSettingCenter.getDynamicPrerenderRequestSizeType();
                int dynamicPrerenderRequestSizeOffset = playerSettingCenter.getDynamicPrerenderRequestSizeOffset();
                if (dynamicPrerenderRequestSizeType > 0 && dynamicPrerenderRequestSizeOffset > 0 && (simVideoExtra = (SimVideoExtra) C20049913Qg.LIZ("video_extra", map)) != null && simVideoExtra.getFrameOffsets() != null) {
                    int iLJ = PlayerKitUtils.LJ(simVideoExtra.getFrameOffsets(), dynamicPrerenderRequestSizeType, dynamicPrerenderRequestSizeOffset);
                    this.f = iLJ;
                    if (iLJ > 0) {
                        this.e = iLJ;
                    }
                }
                if (this.f > 0 || playerSettingCenter.getPrerenderRequestSizeAdjustWhenSizeOffsetInvalid()) {
                    if (this.c) {
                        dynamicPrerenderRequestSizeNoCheckMin = playerSettingCenter.getDynamicPrerenderRequestSizeAfterCheckMin();
                        dynamicPrerenderRequestSizeNoCheckMax = playerSettingCenter.getDynamicPrerenderRequestSizeAfterCheckMax();
                    } else {
                        dynamicPrerenderRequestSizeNoCheckMin = playerSettingCenter.getDynamicPrerenderRequestSizeNoCheckMin();
                        dynamicPrerenderRequestSizeNoCheckMax = playerSettingCenter.getDynamicPrerenderRequestSizeNoCheckMax();
                    }
                    if (dynamicPrerenderRequestSizeNoCheckMin > 0) {
                        if (dynamicPrerenderRequestSizeNoCheckMax > dynamicPrerenderRequestSizeNoCheckMin) {
                            this.e = Math.max(dynamicPrerenderRequestSizeNoCheckMin, Math.min(this.e, dynamicPrerenderRequestSizeNoCheckMax));
                        } else {
                            this.e = Math.max(dynamicPrerenderRequestSizeNoCheckMin, this.e);
                        }
                    } else if (dynamicPrerenderRequestSizeNoCheckMax > 0) {
                        this.e = Math.min(dynamicPrerenderRequestSizeNoCheckMax, this.e);
                    }
                }
                if (map.get("init_start_time_ms") != null) {
                    this.g = ((Integer) map.get("init_start_time_ms")).intValue();
                }
                if (playerSettingCenter.getPrerenderOptForNonZeroPos()) {
                    player.setIntOption(42010, zBooleanValue ? 1 : 0);
                    player.setIntOption(622, zBooleanValue ? 1 : 0);
                }
                int i3 = this.e;
                if (i3 > 0) {
                    i = i3;
                }
                this.e = i;
                if (C20049913Qg.LIZ("header_prepare_data", map) != null && (simPlayOption = ((PrepareData) C20049913Qg.LIZ("header_prepare_data", map)).LJZL) != null) {
                    String str = simPlayOption.LIZIZ;
                    if (playerSettingCenter.getPrerenderConfigForMP3().LIZ() && "mp3".equals(str)) {
                        this.e = playerSettingCenter.getPrerenderConfigForMP3().LIZJ();
                    }
                }
                this.h.LJFF(new DaspSignal("prerender_request_range_size", this.e));
                if (zBooleanValue && zBooleanValue2) {
                    i2 = 2;
                } else {
                    i2 = 0;
                }
                this.d = i2;
                player.setAutoRangeRead(i2, this.e);
            }

            {
                this.h = engineDaspParamHelper;
            }
        };
        this.y = new C677980Qbp(this);
        this.z = new C677180QaX(this);
        this.A = new C676780QZt(this);
        this.B = new C13X1(this);
        this.C = new C20049813Qf(this) { // from class: X.13Vn
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJ(java.util.Map<java.lang.String, java.lang.Object> r8) {
                /*
                    Method dump skipped, instructions count: 508
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20063613Vn.LJJ(java.util.Map):void");
            }
        };
        C20067213Wx c20067213Wx = new C20067213Wx(this);
        this.D = c20067213Wx;
        this.E = new C20065913Wk(this, c20067213Wx, engineDaspParamHelper);
        this.G = new C13XZ(this);
        this.H = new C20067313Wy(this);
        this.I = new C20049813Qf(this, engineDaspParamHelper) { // from class: X.13QX
            public static final boolean f;
            public static boolean g = true;
            public static final IPlayerExperiment h = (IPlayerExperiment) InjectedConfigManager.getConfig(IPlayerExperiment.class, new DefaultSimPlayerExperiment());
            public final EngineDaspParamHelper d;
            public final Map<String, String> c = new HashMap();
            public double e = -1.0d;

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJJJJLL() {
                return this.c;
            }

            static {
                IPlayerPluginSupplier iPlayerPluginSupplier = (IPlayerPluginSupplier) InjectedConfigManager.getConfig(IPlayerPluginSupplier.class);
                if (iPlayerPluginSupplier != null) {
                    f = iPlayerPluginSupplier.isPluginInstalled("com.ss.ttm.player.afln.plugin");
                }
            }

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIIJ() {
                if (PlayerSettingCenter.INSTANCE.getEnableStrategyCenterVolumeBalance()) {
                    HashMap map = new HashMap(this.c);
                    if (this.b.getPlayer() != null) {
                        this.e = r1.getFloatOption(344);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.e);
                        sb.append("");
                        map.put("sc_target_loudness", StringBuilderCache.release(sb));
                    }
                    return map;
                }
                return this.c;
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJIILIIL() {
                if (this.b.getPlayer() == null) {
                    return;
                }
                ArrayList<Runnable> arrayList = Cbof.LIZ;
                if (PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_VOLUME_BALANCE_DEGRADE() && !Cbof.LJI) {
                    SimRadar.keyScan(this.b, "EngineVolumeBalanceHelper", "CBOF: [VolumeBalance] EngineVolumeBalanceHelper onAfterEnsurePlayer skip");
                }
            }

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIL() {
                if (PlayerSettingCenter.INSTANCE.getEnableStrategyCenterVolumeBalance()) {
                    HashMap map = new HashMap(this.c);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.e);
                    sb.append("");
                    map.put("sc_target_loudness", StringBuilderCache.release(sb));
                    return map;
                }
                return this.c;
            }

            /* JADX WARN: Removed duplicated region for block: B:120:0x02ab  */
            /* JADX WARN: Removed duplicated region for block: B:185:0x04be  */
            /* JADX WARN: Removed duplicated region for block: B:190:0x052a  */
            /* JADX WARN: Removed duplicated region for block: B:193:0x053f  */
            /* JADX WARN: Removed duplicated region for block: B:205:0x05d8  */
            /* JADX WARN: Removed duplicated region for block: B:219:0x0647  */
            /* JADX WARN: Removed duplicated region for block: B:239:0x06c9  */
            /* JADX WARN: Removed duplicated region for block: B:262:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJ(java.util.Map<java.lang.String, java.lang.Object> r26) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1765
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C13QX.LJJ(java.util.Map):void");
            }

            {
                this.d = engineDaspParamHelper;
            }
        };
        this.f4091J = new C20067113Ww(this);
        this.K = new C20049813Qf(this) { // from class: X.13Qc
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> map) {
                DashPlayInfo dashPlayInfo;
                int iIntValue;
                C13XJ player = this.b.getPlayer();
                if (player == null) {
                    return;
                }
                SparseIntArray options = this.b.getOptions();
                PlayerConfig playerConfigLJJJJL = this.b.LJJJJL();
                C20049913Qg.LIZIZ("header_url", map);
                Object obj = map.get("header_dashinfo");
                if (obj instanceof DashPlayInfo) {
                    dashPlayInfo = (DashPlayInfo) obj;
                } else {
                    dashPlayInfo = null;
                }
                boolean zLIZJ = C20049913Qg.LIZJ(dashPlayInfo);
                if (dashPlayInfo != null && dashPlayInfo.LJIILJJIL) {
                    player.setIntOption(0, playerConfigLJJJJL.getAbrCacheTime());
                } else if (zLIZJ) {
                    if (options.indexOfKey(56) >= 0) {
                        player.setIntOption(0, options.get(56));
                    } else {
                        player.setIntOption(0, 15);
                    }
                } else if (options.indexOfKey(33) >= 0) {
                    player.setIntOption(0, options.get(33));
                } else {
                    player.setIntOption(0, 15);
                }
                try {
                    if (map.get("cache_duration") != null && (iIntValue = ((Integer) map.get("cache_duration")).intValue()) != -1) {
                        player.setIntOption(0, iIntValue);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.uti.eng12", "opre2bepl", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        this.L = new C20054913Se(this);
        this.M = new C20049813Qf(this) { // from class: X.13P5
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJLIIIJILLIZJL(boolean z2) {
                C13XJ player;
                if (!PlayerSettingCenter.INSTANCE.getEnableBarrageMask() || (player = this.b.getPlayer()) == null) {
                    return;
                }
                player.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, 0);
                player.setBarrageMaskUrlUseDataLoader("", "");
                player.setBarrageMaskHeadLen(0);
                player.setMaskInfoListener(null);
                player.setIntOption(499, 0);
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> map) {
                C13XJ player;
                MetaInfo metaInfo;
                Object barrageMaskInfo;
                if (!PlayerSettingCenter.INSTANCE.getEnableBarrageMask() || (player = this.b.getPlayer()) == null) {
                    return;
                }
                if (map.get("meta_info") != null) {
                    metaInfo = (MetaInfo) map.get("meta_info");
                } else {
                    metaInfo = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SourceId: ");
                sb.append(this.b.getSourceId());
                sb.append("，barrageMaskInfo: ");
                if (metaInfo == null) {
                    barrageMaskInfo = " null";
                } else {
                    barrageMaskInfo = metaInfo.getBarrageMaskInfo();
                }
                sb.append(barrageMaskInfo);
                StringBuilderCache.release(sb);
                if (metaInfo != null && metaInfo.getBarrageMaskInfo() != null) {
                    BarrageMaskInfo barrageMaskInfo2 = metaInfo.getBarrageMaskInfo();
                    if (!barrageMaskInfo2.isValid()) {
                        return;
                    }
                    player.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR, 1);
                    player.setIntOption(1300, 1);
                    player.setIntOption(1301, 1);
                    player.setIntOption(1302, 1);
                    player.setBarrageMaskUrlUseDataLoader(barrageMaskInfo2.getBarrageMaskUrl(), barrageMaskInfo2.getFileId());
                    if (barrageMaskInfo2.getHeadLen() > 0) {
                        player.setBarrageMaskHeadLen(barrageMaskInfo2.getHeadLen());
                    }
                    C13XJ player2 = this.b.getPlayer();
                    if (player2 != null) {
                        player2.setMaskInfoListener(new C0IM8() { // from class: X.13P6
                            @Override // X.C0IM8
                            public final void LIZIZ(int i, int i2, String str) {
                                IPlayer.IPlayerListener iPlayerListenerLJJJ = this.LIZ.b.LJJJ();
                                if (iPlayerListenerLJJJ != null) {
                                    iPlayerListenerLJJJ.LIZIZ(i, i2, str);
                                }
                            }
                        });
                    }
                }
            }
        };
        this.N = new C13RO(this);
        this.f4092O = new C20047813Pl(this);
        this.P = new C20049813Qf(this) { // from class: X.13Qw
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJL() {
                C20051313Qu c20051313Qu = C20051313Qu.LIZJ;
                if (C20051313Qu.LIZJ.LIZIZ) {
                    InterfaceC20049613Qd interfaceC20049613Qd = this.b;
                    SimRadar.keyScan(interfaceC20049613Qd, String.valueOf(interfaceC20049613Qd.getPlayer()), "resetCoreWhenStop");
                    SimPlayerConfigCenter.instance().playerConfig().getBindCpuCore().resetCoreBind();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "info");
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> headers) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                if (C20051313Qu.LIZJ.LIZ) {
                    InterfaceC20049613Qd interfaceC20049613Qd = this.b;
                    SimRadar.keyScan(interfaceC20049613Qd, String.valueOf(interfaceC20049613Qd.getPlayer()), "bindBigCoreWhenPrepare");
                    SimPlayerConfigCenter.instance().playerConfig().getBindCpuCore().bindBigCore();
                }
            }
        };
        this.Q = new C676820QZx(this);
        this.R = new C20069813Xx(this);
        this.S = new C20049813Qf(this) { // from class: X.0QZu
            public int c;

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void onSeekStart() {
                this.c++;
            }

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIL() {
                HashMap map = new HashMap();
                map.put("seek_cnt", String.valueOf(this.c));
                return map;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "info");
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> headers) {
                Intrinsics.checkNotNullParameter(headers, "headers");
                this.c = 0;
            }
        };
        this.T = new C676760QZr(this);
        this.U = new C20049813Qf(this) { // from class: X.13Yp
            public final InterfaceC20049613Qd c;

            @Override // X.C20049813Qf, X.InterfaceC20049713Qe
            public final boolean LIZLLL(PlayerCommand<?> playerCommand) {
                return playerCommand instanceof C20071213Yl;
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJLIIIJILLIZJL(boolean z2) {
                LJFF(null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "info");
                this.c = this;
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJJ(Map<String, Object> headers) {
                SimPlayOption simPlayOption;
                Intrinsics.checkNotNullParameter(headers, "headers");
                PrepareData prepareData = (PrepareData) C20049913Qg.LIZ("header_prepare_data", headers);
                SubTitle subTitle = null;
                if (prepareData != null && (simPlayOption = prepareData.LJZL) != null) {
                    subTitle = simPlayOption.LJ;
                }
                LJFF(subTitle);
            }

            public final void LJFF(final SubTitle subTitle) {
                C13XJ player = this.c.getPlayer();
                if (player != null) {
                    if (subTitle != null) {
                        player.setIntOption(534, 1);
                        player.setIntOption(533, 1);
                        player.setIntOption(530, (int) subTitle.LIZJ);
                        SubTitle.C0340SubTitle c0340SubTitle = subTitle.LIZ;
                        if (c0340SubTitle != null) {
                            player.setSubDesInfoModel(new InterfaceC469200ILj(c0340SubTitle.toJSONObject()) { // from class: X.0INj
                                public final ArrayList<InterfaceC469210ILk> LIZ = new ArrayList<>();

                                @Override // X.InterfaceC469200ILj
                                public final int LIZ() {
                                    return this.LIZ.size();
                                }

                                @Override // X.InterfaceC469200ILj
                                public final String toString() throws JSONException {
                                    if (this.LIZ.size() > 0) {
                                        JSONObject jSONObject = new JSONObject();
                                        JSONArray jSONArray = new JSONArray();
                                        for (int i = 0; i < this.LIZ.size(); i++) {
                                            JSONObject json = this.LIZ.get(i).toJson();
                                            if (json != null && json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
                                                jSONArray.put(json);
                                            }
                                        }
                                        try {
                                            jSONObject.putOpt("list", jSONArray);
                                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.s.tt.sub24", "tstr", "org/json/JSONException", ProfileManager.VERSION);
                                            TTVideoEngineLog.d(e);
                                            return null;
                                        }
                                    }
                                    return null;
                                }

                                {
                                    JSONArray jSONArrayOptJSONArray;
                                    if (!jSONObject.has("list") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("list")) == null) {
                                        return;
                                    }
                                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("language_id") && jSONObjectOptJSONObject.has("format") && jSONObjectOptJSONObject.has("url") && jSONObjectOptJSONObject.has("sub_id")) {
                                            this.LIZ.add(new C469730INk(jSONObjectOptJSONObject));
                                        }
                                    }
                                }
                            });
                        }
                        player.setSubInfoCallBack(new C469410IMe() { // from class: X.13Yr
                            @Override // X.C469410IMe
                            public final void LIZ(int i, final String str) {
                                C20071613Yp c20071613Yp = this.LIZ;
                                final SubTitle subTitle2 = subTitle;
                                c20071613Yp.a.post(new Runnable() { // from class: X.13Yt
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        InterfaceC20072113Yu interfaceC20072113Yu = subTitle2.LIZIZ;
                                        if (interfaceC20072113Yu != null) {
                                            String str2 = str;
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            interfaceC20072113Yu.onSubInfo(str2);
                                        }
                                    }
                                });
                            }
                        });
                        return;
                    }
                    player.setIntOption(534, 0);
                    player.setIntOption(533, 0);
                    player.setSubDesInfoModel(null);
                    player.setSubInfoCallBack(null);
                }
            }

            @Override // X.C20049813Qf, X.InterfaceC20049713Qe
            public final <T> T execCommand(PlayerCommand<T> command) {
                C13XJ player;
                SubTitle subTitle;
                SubTitle.C0340SubTitle c0340SubTitle;
                final SubTitle subTitle2;
                C13XJ player2;
                SubTitle subTitle3;
                C13XJ player3;
                Intrinsics.checkNotNullParameter(command, "command");
                if (!(command instanceof C20071213Yl)) {
                    return (T) command.LIZ();
                }
                C1682210tlg c1682210tlg = ((C20071213Yl) command).d;
                if ((c1682210tlg.LIZ & 1) == 1) {
                    C13XJ player4 = this.c.getPlayer();
                    if (player4 != null) {
                        player4.setIntOption(534, 1);
                    }
                    C13XJ player5 = this.c.getPlayer();
                    if (player5 != null) {
                        player5.setIntOption(533, 1);
                    }
                }
                if ((c1682210tlg.LIZ & 8) == 8 && (subTitle3 = c1682210tlg.LIZIZ) != null && (player3 = this.c.getPlayer()) != null) {
                    player3.setIntOption(530, (int) subTitle3.LIZJ);
                }
                if ((c1682210tlg.LIZ & 16) == 16 && (subTitle2 = c1682210tlg.LIZIZ) != null && (player2 = this.c.getPlayer()) != null) {
                    player2.setSubInfoCallBack(new C469410IMe() { // from class: X.13Yq
                        @Override // X.C469410IMe
                        public final void LIZ(int i, final String str) {
                            C20071613Yp c20071613Yp = this.LIZ;
                            final SubTitle subTitle4 = subTitle2;
                            c20071613Yp.a.post(new Runnable() { // from class: X.13Ys
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC20072113Yu interfaceC20072113Yu = subTitle4.LIZIZ;
                                    if (interfaceC20072113Yu != null) {
                                        String str2 = str;
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        interfaceC20072113Yu.onSubInfo(str2);
                                    }
                                }
                            });
                        }
                    });
                }
                if ((c1682210tlg.LIZ & 4) == 4 && (subTitle = c1682210tlg.LIZIZ) != null && (c0340SubTitle = subTitle.LIZ) != null) {
                    Iterator<T> it = c0340SubTitle.getList().iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObject = ((SubTitle.SubTitleInfo) it.next()).toJSONObject();
                        if (jSONObject != null) {
                            C469730INk c469730INk = new C469730INk(jSONObject);
                            C13XJ player6 = this.c.getPlayer();
                            if (player6 != null) {
                                player6.setAdditionSubModel(c469730INk);
                            }
                        }
                    }
                }
                if ((c1682210tlg.LIZ & 2) == 2 && (player = this.c.getPlayer()) != null) {
                    player.setIntOption(534, 0);
                    player.setIntOption(533, 0);
                    player.setSubDesInfoModel(null);
                    player.setSubInfoCallBack(null);
                }
                return null;
            }
        };
        this.V = new C1795680wih(this);
        this.W = new C20065713Wi(this);
        this.f4093X = new C20049813Qf(this) { // from class: X.13Qa
            public static final HashMap<Integer, Integer> e;
            public Map<String, ? extends Object> c;
            public int d;

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIIIIZZ() {
                return LJFF();
            }

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIIJ() {
                return LJFF();
            }

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIL() {
                return LJFF();
            }

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJJJJJ() {
                return LJFF();
            }

            public final Map<String, String> LJFF() {
                int iIntValue;
                HashMap map = new HashMap();
                Integer num = (Integer) C20049913Qg.LIZ("header_audio_track_content_type", this.c);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                map.put("audio_track_content_type", String.valueOf(iIntValue));
                map.put("audio_track_content_type_config", String.valueOf(this.d));
                return map;
            }

            static {
                HashMap<Integer, Integer> map = new HashMap<>();
                int audioTrackContentTypeMap = PlayerSettingCenter.INSTANCE.getAudioTrackContentTypeMap();
                map.put(0, Integer.valueOf(audioTrackContentTypeMap % 10));
                map.put(1, Integer.valueOf((audioTrackContentTypeMap / 10) % 10));
                map.put(2, Integer.valueOf((audioTrackContentTypeMap / 100) % 10));
                map.put(3, Integer.valueOf((audioTrackContentTypeMap / 1000) % 10));
                e = map;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "info");
                this.d = -1;
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJ(java.util.Map<java.lang.String, java.lang.Object> r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "headers"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    r6.c = r7
                    X.13Qd r0 = r6.b
                    X.13XJ r2 = r0.getPlayer()
                    if (r2 == 0) goto L79
                    java.lang.String r1 = "header_audio_track_content_type"
                    boolean r0 = r7.containsKey(r1)
                    r4 = 0
                    if (r0 == 0) goto L8c
                    java.lang.Object r1 = r7.get(r1)
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto L8c
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    int r5 = r1.intValue()
                L26:
                    r6.d = r5
                    com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r3 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
                    int r1 = r3.getEnableAudioTrackContentType()
                    r0 = 1
                    if (r1 == r0) goto L87
                    r0 = 2
                    if (r1 == r0) goto L7a
                    r0 = 3
                    if (r1 != r0) goto L51
                    java.util.HashMap<java.lang.Integer, java.lang.Integer> r1 = X.C20049313Qa.e
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                    java.lang.Object r0 = r1.get(r0)
                    if (r0 != 0) goto L47
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                L47:
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    if (r0 < 0) goto L51
                    r6.d = r0
                L51:
                    X.13Qd r3 = r6.b
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "EngineAudioTrackContentTypeHelper: "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = " -> "
                    r1.append(r0)
                    int r0 = r6.d
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.Object[] r0 = new java.lang.Object[r4]
                    com.ss.android.ugc.playerkit.radar.SimRadar.keyScan(r3, r1, r0)
                    r1 = 744(0x2e8, float:1.043E-42)
                    int r0 = r6.d
                    r2.setIntOption(r1, r0)
                L79:
                    return
                L7a:
                    int r0 = r3.getAudioTrackContentType()
                    if (r0 < 0) goto L51
                    int r0 = r3.getAudioTrackContentType()
                    r6.d = r0
                    goto L51
                L87:
                    if (r5 >= 0) goto L51
                    r6.d = r4
                    goto L51
                L8c:
                    r5 = 0
                    goto L26
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20049313Qa.LJJ(java.util.Map):void");
            }
        };
        this.f4094Y = new C20049813Qf(this) { // from class: X.0QZq
            public final C676730QZo c;

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final void LJIILIIL() {
                C13XJ player = this.b.getPlayer();
                if (player != null) {
                    player.LIZ(this.c);
                }
            }

            @Override // X.C20049813Qf, X.InterfaceC20067413Wz
            public final boolean isEnable() {
                Boolean boolIsAutoAppendRenderCallback = PlayerSettingCenter.isAutoAppendRenderCallback();
                Intrinsics.checkNotNullExpressionValue(boolIsAutoAppendRenderCallback, "<get-isAutoAppendRenderCallback>(...)");
                return boolIsAutoAppendRenderCallback.booleanValue();
            }

            @Override // X.C20049813Qf, X.C13X4
            public final Map<String, String> LJIL() {
                HashMap map = new HashMap();
                String str = this.c.b;
                if (str != null) {
                    map.put("render_append_by", str);
                }
                return map;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "info");
                this.c = new C676730QZo();
            }
        };
        this.Z = new C20067013Wv(this);
        int i = L0;
        L0 = i + 1;
        this.H0 = i;
        if (PlayerSettingCenter.getCcv2EnableUserconfig() && (list = playerConfig.LJJJJZ) != null && !list.isEmpty()) {
            C0INP c0inp = C0INP.LIZ;
            if (!C0INP.LIZIZ) {
                synchronized (C0INP.LIZ) {
                    if (!C0INP.LIZIZ) {
                        List<C1757460vj3> list2 = playerConfig.LJJJJZ;
                        if (list2 != null) {
                            for (C1757460vj3 c1757460vj3 : list2) {
                                Object obj = c1757460vj3.LIZIZ;
                                if (obj != null) {
                                    try {
                                        if (c1757460vj3.LIZJ == 1) {
                                            C469280ILr c469280ILr = C0INP.LIZJ;
                                            int i2 = c1757460vj3.LIZ;
                                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                                            c469280ILr.LJ(i2, ((Integer) obj).intValue());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.pla120", "in", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                            C0INP.LIZIZ = true;
                        } else {
                            C0INP.LIZIZ = true;
                        }
                    }
                }
            }
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(C20080213an.LIZLLL, C20080213an.LJ);
        C20080213an.LIZLLL++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTPlayer#");
        sb.append(C20080213an.LIZ(iCoerceAtLeast));
        this.l = StringBuilderCache.release(sb);
        C20058213Tl c20058213Tl = new C20058213Tl(this, z);
        this.F = c20058213Tl;
        this.Z.LIZ(this.p);
        this.Z.LIZ(this.q);
        this.Z.LIZ(this.r);
        this.Z.LIZ(this.f4096t);
        this.Z.LIZ(this.u);
        this.Z.LIZ(this.v);
        this.Z.LIZ(this.w);
        this.Z.LIZ(this.y);
        this.Z.LIZ(this.x);
        this.Z.LIZ(this.z);
        this.Z.LIZ(this.A);
        this.Z.LIZ(this.B);
        this.Z.LIZ(this.C);
        this.Z.LIZ(this.D);
        this.Z.LIZ(c20058213Tl);
        this.Z.LIZ(this.G);
        this.Z.LIZ(this.H);
        this.Z.LIZ(this.I);
        this.Z.LIZ(this.f4091J);
        this.Z.LIZ(this.K);
        this.Z.LIZ(this.L);
        this.Z.LIZ(this.M);
        this.Z.LIZ(this.N);
        this.Z.LIZ(this.f4092O);
        this.Z.LIZ(this.P);
        this.Z.LIZ(this.Q);
        this.Z.LIZ(this.E);
        this.Z.LIZ(this.R);
        this.Z.LIZ(this.S);
        this.Z.LIZ(this.T);
        this.Z.LIZ(this.U);
        this.Z.LIZ(this.V);
        this.Z.LIZ(this.W);
        this.Z.LIZ(this.o);
        this.Z.LIZ(this.f4093X);
        this.Z.LIZ(this.f4094Y);
        C20067013Wv c20067013Wv = this.Z;
        c20067013Wv.getClass();
        try {
            ArrayList arrayList = new ArrayList(c20067013Wv.b);
            Collections.sort(arrayList, new AComparatorS90S0000000_40(5));
            ((CopyOnWriteArrayList) c20067013Wv.b).clear();
            ((CopyOnWriteArrayList) c20067013Wv.b).addAll(arrayList);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pl.sd.im.uti.pla107", "sor", "java/lang/Exception", ProfileManager.VERSION);
            SimRadar.keyScan(c20067013Wv.a, "PlayerObservers.sort Error", new Object[0]);
        }
        LJJLIL();
    }
}
