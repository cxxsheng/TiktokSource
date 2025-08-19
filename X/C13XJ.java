package X;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.radar.UnknownError;
import com.ss.android.ugc.playerkit.radar.trace.TraceDumpManager;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13XJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XJ extends C13XL implements InterfaceC788800UqB {
    public static final WeakHashMap<Surface, C13XJ> n = new WeakHashMap<>();
    public static final WeakHashMap<Surface, C13XJ> o = new WeakHashMap<>();
    public static final WeakHashMap<Surface, Object> p = new WeakHashMap<>();
    public static final C13XK q = new C13XK();
    public static final C13SO r = new C13SO(PlayerSettingCenter.getDisableDuplicateConfig());
    public static WeakReference<C13XJ> s;
    public final Map<Integer, Object> e;
    public final C13XN f;
    public final C13XH g;
    public String h;
    public boolean i;
    public final String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Surface f4097m;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return this.j;
    }

    public final String toString() {
        return this.j;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final synchronized void createPlayer() {
        SimRadar.keyScan(this, "createPlayer", this, ((C20066913Wu) this.g).i);
        super.createPlayer();
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void start() {
        SimRadar.keyScan(this, "start", this, ((C20066913Wu) this.g).i);
        super.start();
    }

    static {
        if (!C13XV.LIZIZ) {
            VideoEventManager.instance.setMergeListener(C13XV.LIZ);
            C13XV.LIZIZ = true;
        }
        s = new WeakReference<>(null);
    }

    public final void LIZJ() {
        Surface surface = getSurface();
        if (surface != null) {
            WeakHashMap<Surface, C13XJ> weakHashMap = n;
            synchronized (weakHashMap) {
                weakHashMap.remove(surface);
            }
        }
        if (this.f4097m != null) {
            WeakHashMap<Surface, C13XJ> weakHashMap2 = o;
            synchronized (weakHashMap2) {
                weakHashMap2.remove(this.f4097m);
            }
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final synchronized void releaseAsync() {
        SimRadar.keyScan(this, "releaseAsync", this, ((C20066913Wu) this.g).i);
        LIZJ();
        super.releaseAsync();
        q.LIZIZ(this);
        C13XN c13xn = this.f;
        c13xn.LIZ = 1.0f;
        c13xn.LIZIZ = 1.0f;
        int i = C20066913Wu.L0;
        PlaybackParams playbackParams = new PlaybackParams();
        playbackParams.setSpeed(1.0f);
        c13xn.LIZJ = playbackParams;
        c13xn.LIZLLL = null;
        LIZLLL(false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void stop() {
        SimRadar.keyScan(this, "stop", this, ((C20066913Wu) this.g).i);
        C13XM c13xmAnalyzer = SimRadar.analyzer();
        String str = ((C20066913Wu) this.g).i;
        c13xmAnalyzer.getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LJIIIZ();
        }
        super.stop();
        LIZLLL(false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub-tag:");
        sb.append(this.f.LIZLLL);
        SimRadar.keyScan(this, "pause", this, StringBuilderCache.release(sb), ((C20066913Wu) this.g).i);
        C13XM c13xmAnalyzer = SimRadar.analyzer();
        String str = ((C20066913Wu) this.g).i;
        c13xmAnalyzer.getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LIZLLL();
        }
        super.pause();
        LIZLLL(false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void preDemux() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub-tag:");
        sb.append(this.f.LIZLLL);
        SimRadar.keyScan(this, "preDemux", this, StringBuilderCache.release(sb), ((C20066913Wu) this.g).i);
        C13XM c13xmAnalyzer = SimRadar.analyzer();
        String str = ((C20066913Wu) this.g).i;
        c13xmAnalyzer.getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LIZLLL();
        }
        super.preDemux();
        LIZLLL(false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final synchronized void release() {
        C13XM c13xmAnalyzer = SimRadar.analyzer();
        String str = ((C20066913Wu) this.g).i;
        c13xmAnalyzer.getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LJIIIIZZ();
        }
        SimRadar.keyScan(this, BuildConfig.BUILD_TYPE, this, ((C20066913Wu) this.g).i);
        LIZJ();
        super.release();
        q.LIZIZ(this);
        C13XN c13xn = this.f;
        c13xn.LIZ = 1.0f;
        c13xn.LIZIZ = 1.0f;
        int i = C20066913Wu.L0;
        PlaybackParams playbackParams = new PlaybackParams();
        playbackParams.setSpeed(1.0f);
        c13xn.LIZJ = playbackParams;
        c13xn.LIZLLL = null;
        LIZLLL(false);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void play() {
        SimRadar.keyScan(this, "play", this, ((C20066913Wu) this.g).i, Boolean.valueOf(this.i));
        super.play();
        C13XM c13xmAnalyzer = SimRadar.analyzer();
        String str = ((C20066913Wu) this.g).i;
        c13xmAnalyzer.getClass();
        C13Y1 c13y1LIZ = C13XM.LIZ(str);
        if (c13y1LIZ != null) {
            c13y1LIZ.LJI();
        }
        C13XK c13xk = q;
        c13xk.LIZ();
        Iterator it = ((CopyOnWriteArrayList) c13xk.LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                if (((Reference) it.next()).get() == this) {
                    break;
                }
            } else {
                ((CopyOnWriteArrayList) c13xk.LIZ).add(new WeakReference(this));
                SimRadar.keyScan("EngineInstanceWatcher", c13xk.toString(), new Object[0]);
                break;
            }
        }
        if (!this.i) {
            LIZLLL(true);
        }
        SimRadar.eventScan("scalpel_engine_play", new C137N() { // from class: X.13XI
            @Override // X.C137N
            public final JSONObject write() throws JSONException {
                C13XJ c13xj = this.LIZ;
                c13xj.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("source_id", ((C20066913Wu) c13xj.g).i);
                    jSONObject.put("network_quality", C20059413Tx.LJIIIIZZ().networkQualityType());
                    jSONObject.put("network_quality_str", C13Y0.LIZIZ());
                    jSONObject.put("option_image_layout", c13xj.getIntOption(4));
                    jSONObject.put("engine_info", c13xj);
                    jSONObject.put("prepare_only", c13xj.i);
                    jSONObject.put("is_prepared", c13xj.isPrepared());
                    return jSONObject;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.im.mtt", "lam6engpla16", "java/lang/Exception", ProfileManager.VERSION);
                    return jSONObject;
                }
            }
        });
        if (TraceDumpManager.LIZ && !this.i) {
            TraceDumpManager.LJFF(Boolean.valueOf(isPrepared()), ((C20066913Wu) this.g).i, "is_prepared");
            TraceDumpManager.LJFF(Boolean.valueOf(this.i), ((C20066913Wu) this.g).i, "prepare_only");
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setSubTag(String str) {
        super.setSubTag(str);
        this.f.LIZLLL = str;
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setTag(String str) {
        super.setTag(str);
        this.f.getClass();
    }

    public final void LIZLLL(boolean z) {
        int fixCrossTalkStrategy = PlayerSettingCenter.INSTANCE.getFixCrossTalkStrategy();
        if (fixCrossTalkStrategy != 0) {
            C13XJ c13xj = s.get();
            if (z) {
                if (c13xj != null && c13xj.hashCode() != hashCode()) {
                    if (fixCrossTalkStrategy == 1) {
                        c13xj.pause();
                        return;
                    }
                    if (fixCrossTalkStrategy != 2) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("last engine: ");
                    sb.append(c13xj.h);
                    sb.append("\ncurrent engine: ");
                    sb.append(this.h);
                    throw new Error(StringBuilderCache.release(sb));
                }
                s = new WeakReference<>(this);
                return;
            }
            if (c13xj == null || c13xj.hashCode() != hashCode()) {
                return;
            }
            s.clear();
        }
    }

    @Override // X.C13XL, com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setPlaybackParams(PlaybackParams playbackParams) {
        C13XN c13xn = this.f;
        PlaybackParams playbackParams2 = c13xn.LIZJ;
        if (playbackParams2 != null && playbackParams != null && playbackParams2.getSpeed() == playbackParams.getSpeed() && c13xn.LIZJ.getPitch() == playbackParams.getPitch() && c13xn.LIZJ.describeContents() == playbackParams.describeContents() && c13xn.LIZJ.getAudioFallbackMode() == playbackParams.getAudioFallbackMode()) {
            if (!(true ^ r.LIZJ)) {
                return;
            }
        } else {
            c13xn.LIZJ = playbackParams;
        }
        super.setPlaybackParams(playbackParams);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setSurface(Surface surface) {
        boolean z;
        boolean z2;
        if (surface != null) {
            if (!surface.isValid()) {
                SimRadar.errorScan(this, "setSurface", new UnknownError("Surface is invalid"), new Object[0]);
                return;
            }
            C13XM c13xmAnalyzer = SimRadar.analyzer();
            String hexString = Integer.toHexString(surface.hashCode());
            c13xmAnalyzer.getClass();
            C13Y1 c13y1LIZ = C13XM.LIZ(C13XM.LIZJ);
            if (c13y1LIZ != null) {
                c13y1LIZ.LIZ(hexString);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source_id:");
        sb.append(((C20066913Wu) this.g).i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("surface:");
        sb2.append(surface);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("engine:");
        sb3.append(this);
        SimRadar.keyScan(this, "setSurface", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        if (PlayerSettingCenter.getTryFixMultiPlayerSameSurface().booleanValue()) {
            WeakHashMap<Surface, C13XJ> weakHashMap = n;
            synchronized (weakHashMap) {
                Surface surface2 = getSurface();
                C13XJ c13xj = weakHashMap.get(surface);
                if (PlayerSettingCenter.getTryFixMultiPlayerSameSurfaceV2().booleanValue()) {
                    if (surface2 != surface || surface == null) {
                        if (surface2 != null) {
                            weakHashMap.remove(surface2);
                        }
                        if (surface != null) {
                            weakHashMap.put(surface, this);
                        }
                    }
                    if (c13xj != null && c13xj != this) {
                        SimRadar.keyScan(this, "setSurface: clear Last Engine Surface v2", c13xj, surface2);
                        c13xj.setSurface(null);
                    }
                } else {
                    if (surface2 != null) {
                        weakHashMap.remove(surface2);
                    }
                    if (surface != null) {
                        weakHashMap.put(surface, this);
                    }
                    if (surface2 == surface && surface != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (c13xj != null && c13xj != this) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && z2) {
                        SimRadar.keyScan(this, "setSurface: clear Last Engine Surface", c13xj, surface2);
                        c13xj.setSurface(null);
                    }
                }
            }
        }
        super.setSurface(surface);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        Surface surface;
        Surface surface2;
        Surface surface3;
        String hexString;
        Surface surface4 = null;
        if (surfaceHolder != null) {
            if (surfaceHolder.getSurface() != null && !surfaceHolder.getSurface().isValid()) {
                SimRadar.errorScan(this, "setSurfaceHolder", new UnknownError("Surface is invalid"), new Object[0]);
            }
            C13XM c13xmAnalyzer = SimRadar.analyzer();
            if (surfaceHolder.getSurface() == null) {
                hexString = null;
            } else {
                hexString = Integer.toHexString(surfaceHolder.getSurface().hashCode());
            }
            c13xmAnalyzer.getClass();
            C13Y1 c13y1LIZ = C13XM.LIZ(C13XM.LIZJ);
            if (c13y1LIZ != null) {
                c13y1LIZ.LIZ(hexString);
            }
        }
        Object[] objArr = new Object[3];
        if (surfaceHolder != null) {
            surface = surfaceHolder.getSurface();
        } else {
            surface = null;
        }
        objArr[0] = surface;
        objArr[1] = this;
        objArr[2] = ((C20066913Wu) this.g).i;
        SimRadar.keyScan(this, "setSurfaceHolder", objArr);
        if (PlayerSettingCenter.isEnableSetSurfaceOptimize()) {
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setSurfaceHolderNew, set new surface = ");
                if (surfaceHolder != null) {
                    surface2 = surfaceHolder.getSurface();
                } else {
                    surface2 = null;
                }
                sb.append(C13Y0.LJ(surface2));
                sb.append(", original surface = ");
                if (getSurfaceHolder() != null) {
                    surface3 = getSurfaceHolder().getSurface();
                } else {
                    surface3 = null;
                }
                sb.append(C13Y0.LJ(surface3));
                sb.append(", this = ");
                sb.append(this);
                PlayerLog.LIZIZ("MTTVideoEngine", StringBuilderCache.release(sb));
            }
            if (surfaceHolder == null) {
                super.setIntOption(654, 1);
                super.setSurfaceHolder(null);
                super.setIntOption(654, 0);
                return;
            }
            super.setSurfaceHolder(surfaceHolder);
            return;
        }
        if (PlayerSettingCenter.getTryFixMultiPlayerSameSurfaceView()) {
            WeakHashMap<Surface, C13XJ> weakHashMap = o;
            synchronized (weakHashMap) {
                if (surfaceHolder != null) {
                    Surface surface5 = surfaceHolder.getSurface();
                    if (this.f4097m != surface5 && weakHashMap.containsValue(this)) {
                        if (PlayerLog.LIZ) {
                            PlayerLog.LIZIZ("SurfaceView", "MTTVideoEngine.setSurfaceHolder, this engine use a different surface, clear previous");
                        }
                        weakHashMap.remove(this.f4097m);
                        setSurfaceHolder(null);
                        this.l = true;
                    }
                    C13XJ c13xj = weakHashMap.get(surface5);
                    if (PlayerLog.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MTTVideoEngine.setSurfaceHolder, lastEngine = ");
                        sb2.append(c13xj);
                        sb2.append(", this = ");
                        sb2.append(this);
                        PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb2));
                    }
                    if (c13xj != null && c13xj != this) {
                        SimRadar.keyScan(this, "setSurfaceHolder: clear Last Engine Surface", c13xj, surface5);
                        weakHashMap.remove(surface5);
                        c13xj.setSurfaceHolder(null);
                        this.k = true;
                    }
                    if (PlayerSettingCenter.getTryFixMultiPlayerSameSurfaceViewV2()) {
                        if (surface5 != null) {
                            weakHashMap.put(surface5, this);
                        }
                    } else if (c13xj != this) {
                        weakHashMap.put(surface5, this);
                    }
                } else {
                    Surface surface6 = this.f4097m;
                    if (surface6 != null) {
                        weakHashMap.remove(surface6);
                    }
                }
            }
            if (PlayerSettingCenter.getTrySyncPassNullSurfaceForTextureRender()) {
                if (surfaceHolder == null) {
                    super.setIntOption(654, 1);
                    if (this.f4097m != null) {
                        if (PlayerLog.LIZ) {
                            PlayerLog.LIZIZ("SurfaceView", "MTTVideoEngine.setSurfaceHolder, block other thread which want to reuse the surface");
                        }
                        Object obj = new Object();
                        WeakHashMap<Surface, Object> weakHashMap2 = p;
                        weakHashMap2.put(this.f4097m, obj);
                        synchronized (obj) {
                            super.setSurfaceHolder(surfaceHolder);
                        }
                        weakHashMap2.remove(this.f4097m);
                        if (PlayerLog.LIZ) {
                            PlayerLog.LIZIZ("SurfaceView", "MTTVideoEngine.setSurfaceHolder, block over");
                        }
                    } else {
                        super.setSurfaceHolder(surfaceHolder);
                    }
                    super.setIntOption(654, 0);
                } else {
                    Object obj2 = p.get(surfaceHolder.getSurface());
                    if (obj2 != null) {
                        if (PlayerLog.LIZ) {
                            PlayerLog.LIZIZ("SurfaceView", "MTTVideoEngine.setSurfaceHolder, wait other thread setSurfaceHolder null finished");
                        }
                        synchronized (obj2) {
                            super.setSurfaceHolder(surfaceHolder);
                        }
                        if (PlayerLog.LIZ) {
                            PlayerLog.LIZIZ("SurfaceView", "MTTVideoEngine.setSurfaceHolder, wait over, continue");
                        }
                    } else {
                        super.setSurfaceHolder(surfaceHolder);
                    }
                    surface4 = surfaceHolder.getSurface();
                }
            } else if (surfaceHolder != null) {
                surface4 = surfaceHolder.getSurface();
            }
            this.f4097m = surface4;
            return;
        }
        super.setSurfaceHolder(surfaceHolder);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setFloatOption(int i, float f) {
        if (LIZIZ(i, Float.valueOf(f))) {
            super.setFloatOption(i, f);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setIntOption(int i, int i2) {
        if (LIZIZ(i, Integer.valueOf(i2))) {
            super.setIntOption(i, i2);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setLongOption(int i, long j) {
        if (LIZIZ(i, Long.valueOf(j))) {
            super.setLongOption(i, j);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setStringOption(int i, String str) {
        if (LIZIZ(i, str)) {
            super.setStringOption(i, str);
        }
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void seekTo(int i, SeekCompletionListener seekCompletionListener) {
        SimRadar.keyScan(this, "seekTo", this, Integer.valueOf(i), ((C20066913Wu) this.g).i);
        super.seekTo(i, seekCompletionListener);
    }

    @Override // com.ss.ttvideoengine.TTVideoEngine, X.InterfaceC2178721A8l
    public final void setVolume(float f, float f2) {
        C13XN c13xn = this.f;
        if (c13xn.LIZ == f && c13xn.LIZIZ == f2) {
            if (!(true ^ r.LIZIZ)) {
                return;
            }
        } else {
            c13xn.LIZIZ = f2;
            c13xn.LIZ = f;
        }
        super.setVolume(f, f2);
    }

    public final boolean LIZIZ(int i, Object obj) {
        if (((ConcurrentHashMap) this.e).containsKey(Integer.valueOf(i))) {
            if (((ConcurrentHashMap) this.e).get(Integer.valueOf(i)) != obj) {
                return true;
            }
            return !r.LIZ;
        }
        ((ConcurrentHashMap) this.e).put(Integer.valueOf(i), obj);
        return true;
    }

    public C13XJ(Context context, int i, Map map, C13XH c13xh) {
        super(context, i, map);
        this.e = new ConcurrentHashMap();
        this.f = new C13XN();
        this.k = false;
        this.l = false;
        this.f4097m = null;
        this.g = c13xh;
        int i2 = C20080213an.LJ;
        C20080213an.LJ = i2 + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MTTVideoEngine#");
        sb.append(C20080213an.LIZ(i2));
        this.j = StringBuilderCache.release(sb);
    }
}
