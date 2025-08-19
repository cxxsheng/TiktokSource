package X;

import O.O;
import Y.AContinuationS691S0100000_47;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.livewallpaper.AmeLiveWallpaper;
import com.ss.android.ugc.aweme.livewallpaper.WallPaperDataProvider;
import java.io.IOException;
import java.util.Calendar;

/* renamed from: X.1BrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222151BrO {
    public final InterfaceC2222071BrG LIZ;
    public C1785050wRY LIZIZ;
    public MediaPlayer LIZJ;
    public RunnableC1785040wRX LIZLLL;
    public SurfaceHolder LJ;
    public Surface LJFF;
    public String LJI;
    public C1894850zIe LJII;
    public Boolean LJIIIIZZ = Boolean.FALSE;
    public Long LJIIIZ = 0L;

    public final void LIZLLL() {
        MediaPlayer mediaPlayer = this.LIZJ;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.LIZJ = null;
        }
        Surface surface = this.LJFF;
        if (surface != null) {
            surface.release();
            this.LJFF = null;
        }
        RunnableC1785040wRX runnableC1785040wRX = this.LIZLLL;
        if (runnableC1785040wRX != null) {
            runnableC1785040wRX.LJFF();
        }
        C1785050wRY c1785050wRY = this.LIZIZ;
        if (c1785050wRY != null) {
            c1785050wRY.release();
        }
        this.LJ = null;
    }

    public final void LJ() {
        this.LJIIIZ = Long.valueOf(this.LJIIIZ.longValue() + 1);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("active_day", this.LJIIIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("live_wall_paper_active", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.livewallpaper.WallPaperPlayerEngine", "com.ss.android.ugc.aweme.livewallpaper.WallPaperPlayerEngine", "scheduleNextEvent", "()V", "0");
        C1894850zIe c1894850zIe = new C1894850zIe();
        this.LJII = c1894850zIe;
        C1894860zIf c1894860zIfLIZ = c1894850zIe.LIZ();
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.add(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Task.delay(Long.valueOf(Long.valueOf(calendar.getTimeInMillis()).longValue() - lValueOf.longValue()).longValue()).continueWith(new AContinuationS691S0100000_47(this, 1), Task.BACKGROUND_EXECUTOR, c1894860zIfLIZ);
    }

    public C2222151BrO(InterfaceC2222071BrG interfaceC2222071BrG) {
        this.LIZ = interfaceC2222071BrG;
    }

    public final void LIZIZ(String str, boolean z) {
        InterfaceC2222071BrG interfaceC2222071BrG = this.LIZ;
        if (interfaceC2222071BrG != null) {
            String str2 = this.LJI;
            AmeLiveWallpaper ameLiveWallpaper = (AmeLiveWallpaper) interfaceC2222071BrG;
            if (ameLiveWallpaper.e != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("result", Boolean.valueOf(z));
                contentValues.put("source", str2);
                contentValues.put("message", str);
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(ameLiveWallpaper.e, WallPaperDataProvider.CONTENT_URI_SET_WP_RESULT, contentValues);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.ame", "nosewalres", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    CrashlyticsWrapper.log(O.C("LiveWallPaper insert failed ", e.getMessage()));
                }
            }
        }
    }

    public static Pair LIZ(int i, int i2, int i3, int i4) {
        float f;
        float f2 = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        if (i4 > 0 && i3 > 0 && i2 > 0 && i > 0) {
            float f3 = i3 / i4;
            float f4 = i / i2;
            if (f3 < f4) {
                f = f4 / f3;
            } else {
                float f5 = f3 / f4;
                f = 1.0f;
                f2 = f5;
            }
            return new Pair(Float.valueOf(f2), Float.valueOf(f));
        }
        return new Pair(fValueOf, fValueOf);
    }

    public final void LIZJ(SurfaceHolder surfaceHolder, String str, int i, int i2, Context context) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.LJ = surfaceHolder;
        if (surfaceHolder == null) {
            return;
        }
        Surface surface = surfaceHolder.getSurface();
        Rect surfaceFrame = this.LJ.getSurfaceFrame();
        int iHeight = surfaceFrame.height();
        int iWidth = surfaceFrame.width();
        Pair<Float, Float> pairLIZ = LIZ(iWidth, iHeight, i, i2);
        MediaPlayer mediaPlayer = this.LIZJ;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.LIZJ = null;
        }
        Surface surface2 = this.LJFF;
        if (surface2 != null) {
            surface2.release();
            this.LJFF = null;
        }
        RunnableC1785040wRX runnableC1785040wRX = this.LIZLLL;
        if (runnableC1785040wRX != null) {
            runnableC1785040wRX.LJFF();
        }
        C1785050wRY c1785050wRY = this.LIZIZ;
        if (c1785050wRY != null) {
            c1785050wRY.release();
        }
        RunnableC1785040wRX runnableC1785040wRX2 = new RunnableC1785040wRX(surface);
        this.LIZLLL = runnableC1785040wRX2;
        runnableC1785040wRX2.s = pairLIZ;
        runnableC1785040wRX2.f.sendEmptyMessage(5);
        C1785050wRY c1785050wRYLIZIZ = this.LIZLLL.LIZIZ();
        this.LIZIZ = c1785050wRYLIZIZ;
        if (c1785050wRYLIZIZ != null) {
            c1785050wRYLIZIZ.setDefaultBufferSize(iWidth, iHeight);
            surface = new Surface(this.LIZIZ);
        }
        this.LJFF = surface;
        MediaPlayer mediaPlayer2 = new MediaPlayer();
        this.LIZJ = mediaPlayer2;
        try {
            mediaPlayer2.setSurface(surface);
            this.LIZJ.setDataSource(str);
            this.LIZJ.setLooping(true);
            this.LIZJ.setVolume(0.0f, 0.0f);
            this.LIZJ.prepare();
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.LIZJ);
            this.LIZJ.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1BrQ
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i3, int i4) {
                    C2222151BrO c2222151BrO = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSurfaceCreated media play error what = ");
                    sb.append(i3);
                    sb.append(" extra = ");
                    sb.append(i4);
                    c2222151BrO.LIZIZ(StringBuilderCache.release(sb), false);
                    return false;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.wal3", "osurcr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceCreated media play exception ");
            sb.append(e.getMessage());
            LIZIZ(StringBuilderCache.release(sb), false);
        }
        if (Boolean.valueOf(C20715015uz.LJI(context, context.getPackageName())).booleanValue() && !this.LJIIIIZZ.booleanValue()) {
            this.LJIIIIZZ = Boolean.TRUE;
            LJ();
        }
    }
}
