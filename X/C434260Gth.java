package X;

import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.liveplayer.ILiveListener;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.log.LiveError;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.model.a;
import com.ss.videoarch.liveplayer.w;
import com.ss.videoarch.liveplayer.x;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434260Gth {
    public static final SparseArray<String> LJJ;
    public final InterfaceC434560GuB LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ = 5000;
    public int LJFF = 50;
    public final AtomicInteger LJI;
    public int LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final C434240Gtf LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public int LJIJJ;
    public boolean LJIJJLI;
    public final HandlerC434300Gtl LJIL;

    public final void LJIIIZ() {
        if (this.LJIILJJIL != -1) {
            if (QmiHandler.hasMessages2(this.LJIL, 10005)) {
                QmiHandler.removeMessages2(this.LJIL, 10005);
            }
            sendEmptyMessageDelayed(10005, this.LJIILJJIL);
        }
    }

    public final void LIZLLL() {
        this.LJI.set(0);
        this.LIZJ = 0L;
        this.LJII = 7;
        this.LJIIIZ = false;
        this.LJIIJ = 0L;
        this.LJIIJJI = false;
        this.LJIILL = false;
        this.LJIILLIIL = 2;
        this.LJIJJ = -1;
        QmiHandler.removeCallbacksAndMessages2(this.LJIL, null);
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseArray<String> sparseArray = new SparseArray<>();
        LJJ = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        SparseArray sparseArray3 = new SparseArray();
        sparseIntArray.put(-100002, 3);
        sparseIntArray.put(-100006, 3);
        sparseIntArray.put(-100007, 3);
        sparseIntArray.put(-100008, 3);
        sparseIntArray.put(-100009, 3);
        sparseIntArray.put(-100013, 3);
        sparseIntArray.put(-100014, 3);
        sparseArray.put(-499988, "media player: setting uri is null error");
        sparseArray.put(-499987, "media player: setting uri is error");
        sparseArray.put(-499986, "media player: url is not mp4 error");
        sparseArray.put(-499985, "media player: invalid data error");
        sparseArray.put(-499899, "media player: http bad request error");
        sparseArray.put(-499898, "media player: http unauthorized error");
        sparseArray.put(-499897, "media player: http forbidden error");
        sparseArray.put(-499896, "media player: http not found error");
        sparseArray.put(-499894, "media player: http other 4xx error");
        sparseArray.put(-499893, "media player: http server error");
        sparseArray.put(-499891, "media player: http content type invalid");
        sparseArray.put(-499890, "media info http redirect");
        sparseArray.put(-499799, "media player: tcp failed to resolve hostname");
        sparseArray.put(-499795, "media player: tcp send data failed");
        sparseArray.put(-499794, "media player: tcp receive data failed");
        sparseArray.put(-499793, "media player: tcp read network timeout");
        sparseArray.put(-499792, "media player: tcp write network timeout");
        sparseArray2.put(-499999, "media player setting is null");
        sparseArray2.put(-499997, "media player start decoder error");
        sparseArray2.put(-499996, "media player open decoder error");
        sparseArray2.put(-499992, "media player open outlet error");
        sparseArray2.put(-499991, "media player start outputer error");
        sparseArray2.put(-499990, "media player start outlet error");
        sparseArray2.put(-499989, "media player open device error");
        sparseArray2.put(1, "android media player unknown");
        sparseArray3.put(-1, "not retry, report to application");
        sparseArray3.put(1, "try next url from live info");
        sparseArray3.put(2, "reset player");
    }

    public final void LJ(boolean z) {
        this.LJIJJLI = z;
    }

    public final void LJI(int i) {
        this.LJIILJJIL = i;
    }

    public final void LJII(int i) {
        this.LJ = i;
    }

    public final void LJIIIIZZ(long j) {
        this.LIZLLL = j;
    }

    public final void LJFF(JSONObject jSONObject) {
        boolean z = false;
        if (jSONObject == null) {
            this.LJIJI = false;
            return;
        }
        if (jSONObject.optInt("enable") == 1) {
            z = true;
        }
        this.LJIJI = z;
        if (z) {
            this.LJIIZILJ = jSONObject.optInt("errorStartup");
            this.LJIJ = jSONObject.optInt("errorSteps");
            long jOptInt = jSONObject.optInt("stallTimeThres");
            if (jOptInt > 0) {
                this.LIZLLL = jOptInt;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable switch line: ");
        sb.append(this.LJIJI);
        sb.append(", start up switch error count: ");
        sb.append(this.LJIIZILJ);
        sb.append(", step switch error count: ");
        sb.append(this.LJIJ);
        sb.append(", stall time thres: ");
        sb.append(this.LIZLLL);
        MyLog.i("RetryProcessor", StringBuilderCache.release(sb));
    }

    public final void LJIIJ(int i) throws JSONException {
        VideoLiveManager videoLiveManager;
        if (!this.LJIIIZ || System.currentTimeMillis() - this.LJIIJ >= 1000) {
            C434240Gtf c434240Gtf = this.LJIILIIL;
            if (!c434240Gtf.G4 && (videoLiveManager = c434240Gtf.f) != null) {
                videoLiveManager.getLogInfo(c434240Gtf.e, 2);
                JSONObject jSONObjectLJIILL = c434240Gtf.LJIILL();
                if (jSONObjectLJIILL != null) {
                    try {
                        jSONObjectLJIILL.put("event_key", "first_frame_failed").put("start_time", System.currentTimeMillis()).put(MiPushCommandMessage.KEY_REASON, i);
                        c434240Gtf.LJLLI(jSONObjectLJIILL);
                        c434240Gtf.LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                        long j = c434240Gtf.M4;
                        if (j > 0) {
                            c434240Gtf.M4 = j + 1;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onFirstFrameFail", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            this.LJIILIIL.LJJLIIJ(i);
            this.LJIIIZ = true;
            this.LJIIJ = System.currentTimeMillis();
        }
    }

    public final void LIZJ(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStall ");
        sb.append(z);
        MyLog.i("RetryProcessor", StringBuilderCache.release(sb));
        if (z) {
            this.LIZJ = System.currentTimeMillis();
            if (z2) {
                ((VideoLiveManager.n0) this.LIZ).LIZ(true);
                LJIIJ(-100018);
            }
            if (!QmiHandler.hasMessages2(this.LJIL, 10001)) {
                sendEmptyMessageDelayed(10001, this.LIZLLL);
                return;
            }
            return;
        }
        LIZLLL();
    }

    public final void LIZ(int i, LiveError liveError) throws JSONException, NumberFormatException, SecurityException {
        MediaPlayer mediaPlayer;
        String retryAutoResolution;
        String retryAutoResolution2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRetryForError action=");
        sb.append(i);
        MyLog.i("RetryProcessor", StringBuilderCache.release(sb));
        int i2 = 0;
        String strLJIILLIIL = null;
        long j = 0;
        switch (i) {
            case -1:
                MyLog.d("RetryProcessor", "ACTION_REPORT_OUTSIDE");
                VideoLiveManager videoLiveManager = ((VideoLiveManager.n0) this.LIZ).LIZ.get();
                if (videoLiveManager != null && videoLiveManager.mPlayer != null) {
                    MyLog.i("VideoLiveManager", "onReportOutToApplication");
                    ILiveListener iLiveListener = videoLiveManager.mListener;
                    if (iLiveListener != null) {
                        iLiveListener.onError(liveError);
                    }
                    videoLiveManager.mFetcher.getClass();
                    videoLiveManager.mRetryProcessor.LIZLLL();
                    x xVar = videoLiveManager.mObserver;
                    if (xVar != null) {
                        xVar.LJIILLIIL(new w(-103));
                        break;
                    }
                }
                break;
            case 1:
                MyLog.i("RetryProcessor", "ACTION_NEXT_URL");
                VideoLiveManager videoLiveManager2 = ((VideoLiveManager.n0) this.LIZ).LIZ.get();
                if (videoLiveManager2 != null && videoLiveManager2.mPlayer != null) {
                    MyLog.i("VideoLiveManager", "onRetryNextPlayURL");
                    videoLiveManager2.updateDownloadSizeStat();
                    videoLiveManager2.mLogService.LJJZZIII();
                    videoLiveManager2.getLastRenderTime();
                    videoLiveManager2.mIsRetrying = true;
                    a aVar = videoLiveManager2.mURLSource;
                    int i3 = aVar.LIZLLL;
                    if (i3 == 1) {
                        int i4 = aVar.LJ + 1;
                        aVar.LJ = i4;
                        String[] strArr = aVar.LIZJ;
                        if (strArr != null && strArr.length != 0) {
                            if (i4 < strArr.length) {
                                i2 = i4;
                            }
                            strLJIILLIIL = strArr[i2];
                        }
                    } else if (i3 == 2) {
                        if (videoLiveManager2.mResolution.equals("auto")) {
                            retryAutoResolution2 = videoLiveManager2.getRetryAutoResolution();
                        } else {
                            retryAutoResolution2 = videoLiveManager2.mResolution;
                        }
                        strLJIILLIIL = videoLiveManager2.mURLSource.LJIILLIIL(retryAutoResolution2, videoLiveManager2.mStreamFormat, videoLiveManager2.mLevel);
                    }
                    C434240Gtf c434240Gtf = videoLiveManager2.mLogService;
                    c434240Gtf.s = strLJIILLIIL;
                    if (!videoLiveManager2.mHasRetry) {
                        videoLiveManager2.mHasRetry = true;
                        c434240Gtf.LLFF(videoLiveManager2.mPlayer.getLongOption(314, 0L));
                    }
                    videoLiveManager2._stopPlayer();
                    videoLiveManager2.mLogService.E9 = System.currentTimeMillis();
                    if (videoLiveManager2.mUsePullSuccessV2 == 1) {
                        C434240Gtf c434240Gtf2 = videoLiveManager2.mLogService;
                        String strLIZIZ = C434290Gtk.LIZIZ(videoLiveManager2.mCreateSessionIDVersion, VideoLiveManager.mUuid);
                        c434240Gtf2.q4 = strLIZIZ;
                        videoLiveManager2.mSessionId = strLIZIZ;
                        videoLiveManager2.mLogService.LJJZZI(-200004, strLJIILLIIL);
                    }
                    if (videoLiveManager2.mPrepareState == VideoLiveManager.PlayerState.PREPARED) {
                        videoLiveManager2.parsePlayDNS(strLJIILLIIL);
                        break;
                    } else {
                        videoLiveManager2._resetPlayer();
                        videoLiveManager2.parsePlayDNS(strLJIILLIIL);
                        break;
                    }
                }
                break;
            case 2:
                MyLog.i("RetryProcessor", "ACTION_RESET_PLAYER");
                ((VideoLiveManager.n0) this.LIZ).LIZ(false);
                break;
            case 3:
                MyLog.i("RetryProcessor", "ACTION_RESET_LATER");
                if (!QmiHandler.hasMessages2(this.LJIL, BuildConfig.VERSION_CODE)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start ");
                    sb2.append(this.LJI);
                    MyLog.i("RETRY", StringBuilderCache.release(sb2));
                    HandlerC434300Gtl handlerC434300Gtl = this.LJIL;
                    if (this.LJI.get() > 3) {
                        j = this.LJ;
                    }
                    handlerC434300Gtl.sendEmptyMessageDelayed(BuildConfig.VERSION_CODE, j);
                    break;
                }
                break;
            case 4:
            case 8:
                MyLog.i("RetryProcessor", "ACTION_RTC_FALLBACK");
                VideoLiveManager videoLiveManager3 = ((VideoLiveManager.n0) this.LIZ).LIZ.get();
                if (videoLiveManager3 != null && videoLiveManager3.mPlayer != null) {
                    videoLiveManager3.rtmFallback(true);
                    break;
                }
                break;
            case 5:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ACTION_RTC_RESET_LATER start ");
                sb3.append(this.LJI);
                sb3.append(", max retry count ");
                sb3.append(this.LJIILIIL.V8);
                sb3.append(",fallback threshold:");
                sb3.append(this.LJIILIIL.W8);
                sb3.append(", retry interval:");
                sb3.append(this.LJIILIIL.X8);
                MyLog.i("RetryProcessor", StringBuilderCache.release(sb3));
                sendEmptyMessageDelayed(10003, this.LJIILIIL.X8);
                break;
            case 6:
                MyLog.i("RetryProcessor", "ACTION_NEXT_URL later");
                if (!QmiHandler.hasMessages2(this.LJIL, 10004)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("start ");
                    sb4.append(this.LJI);
                    MyLog.i("RETRY", StringBuilderCache.release(sb4));
                    HandlerC434300Gtl handlerC434300Gtl2 = this.LJIL;
                    if (this.LJI.get() > 3) {
                        j = this.LJ;
                    }
                    handlerC434300Gtl2.sendEmptyMessageDelayed(10004, j);
                    break;
                }
                break;
            case 7:
                MyLog.i("RetryProcessor", "ACTION_RESOLUTION_DEGRADE");
                InterfaceC434560GuB interfaceC434560GuB = this.LIZ;
                boolean z = this.LJIILL;
                VideoLiveManager videoLiveManager4 = ((VideoLiveManager.n0) interfaceC434560GuB).LIZ.get();
                if (videoLiveManager4 != null && (mediaPlayer = videoLiveManager4.mPlayer) != null) {
                    if (videoLiveManager4.mIsRetrying && !z) {
                        videoLiveManager4.mRetryProcessor.LJIIIZ();
                    } else {
                        if (!videoLiveManager4.mHasRetry) {
                            videoLiveManager4.mHasRetry = true;
                            videoLiveManager4.mLogService.LLFF(mediaPlayer.getLongOption(314, 0L));
                        }
                        videoLiveManager4.mIsRetrying = true;
                        videoLiveManager4.degradeResolution();
                        if (videoLiveManager4.mURLSource.LJIL(videoLiveManager4.mResolution) >= videoLiveManager4.mStartUpResolutionDegradeShortEdge) {
                            videoLiveManager4.mRetryProcessor.LJIIIZ();
                        }
                    }
                }
                this.LJIILL = true;
                break;
            case 9:
                MyLog.i("RetryProcessor", "ACTION_SWITCH_NETWORK");
                VideoLiveManager videoLiveManager5 = ((VideoLiveManager.n0) this.LIZ).LIZ.get();
                if (videoLiveManager5 != null && videoLiveManager5.mPlayer != null) {
                    videoLiveManager5.updateDownloadSizeStat();
                    boolean zIsRtmSessionStopEnable = videoLiveManager5.isRtmSessionStopEnable();
                    if (!zIsRtmSessionStopEnable) {
                        videoLiveManager5.mLogService.LJJZZIII();
                    }
                    videoLiveManager5.mLogService.LJJIJIL();
                    videoLiveManager5.getLastRenderTime();
                    videoLiveManager5.mIsRetrying = true;
                    if (videoLiveManager5.isABR()) {
                        videoLiveManager5.mLogService.O7 = 2;
                    }
                    if (!videoLiveManager5.mHasRetry) {
                        videoLiveManager5.mHasRetry = true;
                        videoLiveManager5.mLogService.LLFF(videoLiveManager5.mPlayer.getLongOption(314, 0L));
                    }
                    videoLiveManager5._stopPlayer();
                    if (zIsRtmSessionStopEnable) {
                        videoLiveManager5.mLogService.LJJZZIII();
                    }
                    C434240Gtf c434240Gtf3 = videoLiveManager5.mLogService;
                    c434240Gtf3.Q8.LIZ();
                    c434240Gtf3.R8 = 0;
                    a aVar2 = videoLiveManager5.mURLSource;
                    int i5 = aVar2.LIZLLL;
                    if (i5 == 1) {
                        if (aVar2.LJIILJJIL() != null) {
                            strLJIILLIIL = videoLiveManager5.mURLSource.LJIILJJIL().mainURL;
                        }
                    } else if (i5 == 2) {
                        if (videoLiveManager5.mResolution.equals("auto")) {
                            retryAutoResolution = videoLiveManager5.getRetryAutoResolution();
                        } else {
                            retryAutoResolution = videoLiveManager5.mResolution;
                        }
                        strLJIILLIIL = videoLiveManager5.mURLSource.LJIILLIIL(retryAutoResolution, videoLiveManager5.mStreamFormat, videoLiveManager5.mLevel);
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("retry url: ");
                    sb5.append(strLJIILLIIL);
                    MyLog.i("VideoLiveManager", StringBuilderCache.release(sb5));
                    videoLiveManager5.mLogService.s = strLJIILLIIL;
                    videoLiveManager5.mRetryStartTime = System.currentTimeMillis();
                    videoLiveManager5.mLogService.E9 = System.currentTimeMillis();
                    if (videoLiveManager5.mUsePullSuccessV2 == 1) {
                        C434240Gtf c434240Gtf4 = videoLiveManager5.mLogService;
                        String strLIZIZ2 = C434290Gtk.LIZIZ(videoLiveManager5.mCreateSessionIDVersion, VideoLiveManager.mUuid);
                        c434240Gtf4.q4 = strLIZIZ2;
                        videoLiveManager5.mSessionId = strLIZIZ2;
                        videoLiveManager5.mLogService.LJJZZI(-200005, strLJIILLIIL);
                    }
                    if (videoLiveManager5.mPrepareState == VideoLiveManager.PlayerState.PREPARED) {
                        videoLiveManager5.parsePlayDNS(strLJIILLIIL);
                        break;
                    } else {
                        videoLiveManager5._resetPlayer();
                        videoLiveManager5.parsePlayDNS(strLJIILLIIL);
                        break;
                    }
                }
                break;
            case 10:
                MyLog.i("RetryProcessor", "ACTION_SWITCH_LINE");
                ((VideoLiveManager.n0) this.LIZ).LIZIZ(liveError);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.videoarch.liveplayer.log.LiveError r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434260Gth.LIZIZ(com.ss.videoarch.liveplayer.log.LiveError, boolean):void");
    }

    public C434260Gth(VideoLiveManager.n0 n0Var, int i, long j, C434240Gtf c434240Gtf) {
        this.LIZLLL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.LJI = atomicInteger;
        this.LJII = 7;
        this.LJIIIIZZ = null;
        this.LJIIIZ = false;
        this.LJIIJ = 0L;
        this.LJIIJJI = false;
        this.LJIIL = false;
        this.LJIILJJIL = -1;
        this.LJIILL = false;
        this.LJIILLIIL = 2;
        this.LJIIZILJ = -1;
        this.LJIJ = -1;
        this.LJIJI = false;
        this.LJIJJ = -1;
        this.LJIJJLI = false;
        final Looper looperMyLooper = Looper.myLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper) { // from class: X.0Gtl
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) throws JSONException, NumberFormatException, SecurityException {
                switch (message.what) {
                    case 10001:
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C434260Gth c434260Gth = this.r;
                        if (jCurrentTimeMillis - c434260Gth.LIZJ < c434260Gth.LIZIZ) {
                            c434260Gth.LJIIJ(-100015);
                            MyLog.i("RetryProcessor", "stall timeout, trigger retry");
                            C434260Gth c434260Gth2 = this.r;
                            if (!c434260Gth2.LJIJI) {
                                ((VideoLiveManager.n0) c434260Gth2.LIZ).LIZ(false);
                            } else {
                                ((VideoLiveManager.n0) this.r.LIZ).LIZIZ(new LiveError(-100015, null, null));
                            }
                            C434260Gth c434260Gth3 = this.r;
                            c434260Gth3.LJIL.sendEmptyMessageDelayed(10001, c434260Gth3.LIZLLL);
                            break;
                        } else {
                            HashMap map = new HashMap();
                            map.put("stallTime", Long.valueOf(jCurrentTimeMillis - this.r.LIZJ));
                            this.r.LIZ(-1, new LiveError(-100007, "Stall retry timeout", map));
                            break;
                        }
                    case BuildConfig.VERSION_CODE /* 10002 */:
                    case 10003:
                        this.r.LIZ(2, null);
                        break;
                    case 10004:
                        this.r.LIZ(1, null);
                        break;
                    case 10005:
                        this.r.LIZ(7, null);
                        break;
                    case 10006:
                        this.r.LIZ(9, null);
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "RetryProcessor_<init>_mHandler");
        this.LJIL = (HandlerC434300Gtl) transmitHandler;
        this.LIZ = n0Var;
        this.LIZIZ = i * 1000;
        this.LIZLLL = j;
        atomicInteger.set(0);
        this.LJIILIIL = c434240Gtf;
    }
}
