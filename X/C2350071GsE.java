package X;

import O.O;
import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import java.io.FileDescriptor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1GsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350071GsE implements InterfaceC2349961Gs3 {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final InterfaceC2350101GsH LIZ;
    public final int LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public volatile long LJII;

    @Override // X.InterfaceC2349961Gs3
    public final long LIZJ() {
        return LJI().getLongOption(60);
    }

    @Override // X.InterfaceC2349961Gs3
    public final int LJFF() {
        return LJI().getLoadedProgress();
    }

    public final TTVideoEngine LJI() {
        return (TTVideoEngine) this.LIZJ.getValue();
    }

    public final void LJII() {
        this.LJ = false;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = 0L;
    }

    @Override // X.InterfaceC2349961Gs3
    public final long getCurrentPlaybackTime() {
        return LJI().getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC2349961Gs3
    public final long getDuration() {
        return LJI().getDuration();
    }

    @Override // X.InterfaceC2349961Gs3
    public final PlaybackState getPlaybackState() {
        return C2349781Grl.LIZ(LJI().getPlaybackState());
    }

    @Override // X.InterfaceC2349961Gs3
    public final void pause() {
        boolean z;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> stop(),  already pause ?: ");
        if (LJI().getPlaybackState() == 2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        if (LJI().getPlaybackState() == 2) {
            return;
        }
        LJI().pause();
    }

    @Override // X.InterfaceC2349961Gs3
    public final void release() {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> release(),  mIsEngineInstantiate ?: ");
        sb.append(this.LIZLLL);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        if (this.LIZLLL) {
            LJI().setListener(null);
            LJI().release();
        } else {
            c2349701Grd.LIZIZ("TTAudioEngineImpl", "TTVideoEngine is not instantiate, ignore release.");
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void resume() {
        boolean z;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> resume(),  isPlaying ?: ");
        if (LJI().getPlaybackState() == 1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        if (LJI().getPlaybackState() == 2) {
            LJI().play();
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void stop() {
        boolean z;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> stop(),  already stop ?: ");
        if (LJI().getPlaybackState() == 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        if (LJI().getPlaybackState() == 0) {
            return;
        }
        LJI().stop();
    }

    @Override // X.InterfaceC2349961Gs3
    public final boolean LIZLLL() {
        Object objLIZ;
        try {
            try {
                objLIZ = C626102Po.LIZ(LJI());
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.def3.pl.eng.im.com.Reflect", "gfie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                objLIZ = null;
                Intrinsics.checkNotNullExpressionValue(objLIZ, "getField(mTTEngine, \"mIsPlayComplete\")");
                return ((Boolean) objLIZ).booleanValue();
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.def3.pl.eng.im.com.Reflect", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                objLIZ = null;
                Intrinsics.checkNotNullExpressionValue(objLIZ, "getField(mTTEngine, \"mIsPlayComplete\")");
                return ((Boolean) objLIZ).booleanValue();
            }
            Intrinsics.checkNotNullExpressionValue(objLIZ, "getField(mTTEngine, \"mIsPlayComplete\")");
            return ((Boolean) objLIZ).booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.def3.pl.eng.im.pl.eng.tta2", "ispla2com22", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.e("TTAudioEngineImpl", O.C("isPlayingCompletion: ", Log.getStackTraceString(th)));
            return false;
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void LIZ(long j) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> play(),  startPlayTime is ");
        sb.append(j);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        this.LJI = true;
        if (this.LJFF) {
            LJI().play();
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setDirectURL(String str) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> setDirectURL(),  playUrl is ");
        sb.append(str);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        LJII();
        LJI().setDirectURL(str);
        LJI().prepare();
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setLocalURL(String str) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> setLocalURL(),  localFilePath is ");
        sb.append(str);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        LJII();
        LJI().setLocalURL(str);
        LJI().prepare();
    }

    public C2350071GsE(Context context, C2349931Gs0 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = 300;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS576S0200000_51(context, this, 45));
    }

    @Override // X.InterfaceC2349961Gs3
    public final void LIZIZ(Resolution resolution, VideoModel videoModel) {
        LJII();
        if (videoModel == null) {
            C2349701Grd.LIZ.LIZJ("TTAudioEngineImpl", "videoMode is empty");
            return;
        }
        LJI().setVideoModel(videoModel);
        LJI().configResolution(resolution);
        LJI().prepare();
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setDirectUrlUseDataLoader(String str, String str2) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> setDirectUrlUseDataLoader(),  playUrl is ");
        sb.append(str);
        sb.append(",   cacheKey is ");
        sb.append(str2);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        LJII();
        LJI().setDirectUrlUseDataLoader(str, str2);
        LJI().prepare();
    }

    @Override // X.InterfaceC2349961Gs3
    public final void LJ(final long j, final C2349981Gs5 c2349981Gs5) {
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> seekToTime(),  time is ?: ");
        sb.append(j);
        sb.append(",   mIsSeeking : ");
        sb.append(this.LJ);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        if (!this.LJ && j >= 0) {
            this.LJ = true;
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0L, getDuration() - 2000);
            if (j > jCoerceAtLeast) {
                j = jCoerceAtLeast;
            }
            LJI().seekTo((int) j, new SeekCompletionListener() { // from class: X.1GsD
                @Override // com.ss.ttvideoengine.SeekCompletionListener
                public final void onCompletion(boolean z) {
                    InterfaceC2350051GsC interfaceC2350051GsC = c2349981Gs5;
                    long j2 = j;
                    C2350071GsE this$0 = this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (interfaceC2350051GsC != null) {
                        interfaceC2350051GsC.LIZ(j2, z);
                    }
                    this$0.LJ = false;
                }
            });
            return;
        }
        if (c2349981Gs5 != null) {
            c2349981Gs5.LIZ(j, false);
        }
    }

    @Override // X.InterfaceC2349961Gs3
    public final void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        String string;
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> setDataSource(),  FileDescriptor is ");
        if (fileDescriptor != null) {
            string = fileDescriptor.toString();
        } else {
            string = null;
        }
        sb.append(string);
        c2349701Grd.LIZJ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        LJII();
        LJI().setDataSource(fileDescriptor, j, j2);
    }
}
