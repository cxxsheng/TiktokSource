package X;

import O.O;
import Y.ARunnableS347S0100000_11;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.cacheModule.PlayTaskKeyManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.mediakit.fetcher.AVMDLURLFetcherBridge;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C468770IJs extends C468960IKl implements InterfaceC469340ILx {
    public static C469600IMx LJIILLIIL;
    public final Context LJ;
    public C0IK3 LJFF;
    public String LJI;
    public C0IM7 LJII;
    public C0IMP LJIIIIZZ;
    public final ArrayList<String> LJIIIZ;
    public final ArrayList<String> LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public long LJIILL;

    @Override // X.InterfaceC468880IKd
    public final void LIZ() {
    }

    @Override // X.InterfaceC468880IKd
    public final void LJII() {
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIILJJIL() {
        this.LJI = null;
    }

    @Override // X.InterfaceC469340ILx
    public final String getGroupId() {
        return this.LJI;
    }

    @Override // X.InterfaceC468880IKd
    public final void onRelease() {
        LJIILL();
    }

    @Override // X.InterfaceC468880IKd
    public final void onStop() {
        LJIILL();
    }

    @Override // X.InterfaceC468880IKd
    public final void LIZJ() {
        LJJ(5, 0L);
    }

    @Override // X.C0IM9
    public final String getStringValue() {
        getClass();
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJJJL(6);
    }

    @Override // X.InterfaceC468880IKd
    public final void onRenderStart() {
        LJJ(0, this.LIZJ.LJII);
    }

    public final boolean LJIIZILJ() {
        if (EngineGlobalConfig.getInstance().LJIIJJI == 1) {
            if (this.LJIIL != 1) {
                return false;
            }
            return true;
        }
        if (this.LJIILIIL <= 0) {
            return false;
        }
        return true;
    }

    public final void LJIJJLI() {
        this.LJIIIZ.clear();
        this.LJIIJ.clear();
        this.LJIIJJI = null;
        ((ConcurrentHashMap) this.LIZJ.LJJIIJ).clear();
    }

    public final void LJIJ() {
        getClass();
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        int i2 = dataLoaderHelper.LJJLIIIJILLIZJL;
        if (i2 == IVideoEventLogger.MdlInitializeState.InitializeError.ordinal()) {
            getClass();
            String str = dataLoaderHelper.LJJLIIIJJIZ;
            if (str == null) {
                str = null;
            } else {
                dataLoaderHelper.LJJLIIIJJIZ = null;
            }
            ((C2378381Hwn) this.LIZIZ).LJLL(176, str);
        }
        ((C2378381Hwn) this.LIZIZ).LJJZZI(175, i2);
    }

    public final void LJIILL() {
        C0IM7 c0im7 = this.LJII;
        TTVideoEngine tTVideoEngine = this.LIZLLL;
        String str = this.LJIIJJI;
        c0im7.getClass();
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJIILLIIL(str, tTVideoEngine);
        if (this.LJIIIZ != null) {
            for (int i2 = 0; i2 < this.LJIIIZ.size(); i2++) {
                C0IM7 c0im72 = this.LJII;
                String str2 = this.LJIIIZ.get(i2);
                c0im72.getClass();
                int i3 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJI.LJFF(str2);
            }
            getClass();
            int i4 = DataLoaderHelper.LJJLIL;
            if (C0IQ1.LIZ.LJJJJ(9016) == 1) {
                for (int i5 = 0; i5 < this.LJIIIZ.size(); i5++) {
                    PlayTaskKeyManager.getInstance().removePlayTask(this.LJIIIZ.get(i5));
                }
            }
        }
        LJIJJLI();
        C0IKU c0iku = ((C0ILU) this.LIZ).LIZ.y;
        if (c0iku.LIZLLL()) {
            ((C0IKR) c0iku).LJIIJ.clear();
        }
    }

    public final void LJJI() {
        long jMax;
        C468760IJr c468760IJr = ((C0ILU) this.LIZ).LIZ;
        MediaPlayer mediaPlayer = c468760IJr.pb;
        if (mediaPlayer != null || (mediaPlayer = c468760IJr.e) != null) {
            if (!LJIIZILJ()) {
                getClass();
                int i = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                if (dataLoaderHelper.LJJJIL > 0) {
                    C2378561Hx5 c2378561Hx5 = dataLoaderHelper.LJJJJLI;
                    if (c2378561Hx5.LIZ <= 0 || c2378561Hx5.LIZIZ <= 0) {
                        return;
                    }
                } else {
                    return;
                }
            }
            C0IKE c0ike = this.LIZJ;
            if (!c0ike.LJIILL && !c0ike.LJIILLIIL) {
                long longOption = mediaPlayer.getLongOption(73, -1L);
                long longOption2 = mediaPlayer.getLongOption(72, -1L);
                int intOption = mediaPlayer.getIntOption(62, 0);
                int intOption2 = mediaPlayer.getIntOption(61, 0);
                if (intOption == 1 && intOption2 == 1) {
                    jMax = Math.max(0L, Math.min(longOption, longOption2));
                } else if (intOption2 == 1) {
                    jMax = Math.max(0L, longOption);
                } else if (intOption != 1) {
                    return;
                } else {
                    jMax = Math.max(0L, longOption2);
                }
                LJJ(5, jMax);
                return;
            }
            TTVideoEngineLog.d("DataLoaderComponentImpl", "_syncPlayInfoToMdl complete");
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJFF(int i) {
        LJJ(6, 1L);
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIL(int i) {
        LJJ(1, i);
    }

    @Override // X.InterfaceC469340ILx
    public final String LIZLLL(String str) {
        getClass();
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJJJJ(str);
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIJJI(boolean z) {
        if (this.LJFF == null) {
            final Looper looperLJIIJJI = TTHelper.LJIIJJI();
            TransmitHandler transmitHandler = new TransmitHandler(looperLJIIJJI) { // from class: X.0IK3
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message message) {
                    HashMap<String, String> map;
                    IVideoEventLogger iVideoEventLogger;
                    C0IMP c0imp;
                    C2378391Hwo c2378391Hwo;
                    C0IMP c0imp2;
                    super.handleMessage(message);
                    if (message.what == 10) {
                        String str = (String) message.obj;
                        long j = message.arg1;
                        int i = message.arg2;
                        C0IKU c0iku = ((C0ILU) this.r.LIZ).LIZ.y;
                        if (c0iku.LIZLLL()) {
                            map = ((C0IKR) c0iku).LJIIJ;
                        } else {
                            map = new HashMap<>();
                        }
                        String str2 = map.get(UGCMonitor.TYPE_VIDEO);
                        String str3 = map.get("audio");
                        if (this.r.LIZJ.LIZIZ == 5) {
                            return;
                        }
                        if (!TextUtils.isEmpty(str3) && str3.equals(str)) {
                            IVideoEventLogger iVideoEventLogger2 = this.r.LIZIZ;
                            if (iVideoEventLogger2 != null) {
                                C2378391Hwo c2378391Hwo2 = ((C2378381Hwn) iVideoEventLogger2).LIZIZ;
                                if (c2378391Hwo2 != null) {
                                    c2378391Hwo2.LLLIL = j;
                                }
                                ((C2378381Hwn) iVideoEventLogger2).LJJZZI(183, i);
                            }
                        } else if (!TextUtils.isEmpty(str2) && str2.equals(str) && (iVideoEventLogger = this.r.LIZIZ) != null) {
                            C2378391Hwo c2378391Hwo3 = ((C2378381Hwn) iVideoEventLogger).LIZIZ;
                            if (c2378391Hwo3 != null) {
                                c2378391Hwo3.LLLIILIL = j;
                            }
                            ((C2378381Hwn) iVideoEventLogger).LJJZZI(182, i);
                        }
                        ArrayList<String> arrayList = this.r.LJIIJ;
                        String str4 = "";
                        if (arrayList != null && arrayList.contains(str)) {
                            C468770IJs c468770IJs = this.r;
                            long j2 = c468770IJs.LJIILL + j;
                            c468770IJs.LJIILL = j2;
                            IVideoEventLogger iVideoEventLogger3 = c468770IJs.LIZIZ;
                            if (iVideoEventLogger3 != null) {
                                C2378391Hwo c2378391Hwo4 = ((C2378381Hwn) iVideoEventLogger3).LIZIZ;
                                if (c2378391Hwo4 != null) {
                                    c2378391Hwo4.LLLIIL = j2;
                                }
                                ((C2378381Hwn) iVideoEventLogger3).LJJZZI(181, i);
                            }
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("using mdl cache, key :");
                                sb.append(str);
                                sb.append(" size = ");
                                sb.append(j);
                                sb.append(" groupid = ");
                                if (!TextUtils.isEmpty(this.r.LJI)) {
                                    str4 = this.r.LJI;
                                }
                                sb.append(str4);
                                sb.append(" miss reason = ");
                                sb.append(i);
                                TTVideoEngineLog.i("DataLoaderComponentImpl", StringBuilderCache.release(sb));
                            }
                            if ((map.size() < 2 || map.containsValue(str)) && (c0imp2 = this.r.LJIIIIZZ) != null) {
                                ((C468760IJr) c0imp2).LLJJL(j, "mdlfilepathhitcachesize", str);
                                return;
                            }
                            return;
                        }
                        ArrayList<String> arrayList2 = this.r.LJIIIZ;
                        if (arrayList2 == null || !arrayList2.contains(str)) {
                            return;
                        }
                        C468770IJs c468770IJs2 = this.r;
                        long j3 = c468770IJs2.LJIILL + j;
                        c468770IJs2.LJIILL = j3;
                        IVideoEventLogger iVideoEventLogger4 = c468770IJs2.LIZIZ;
                        if (iVideoEventLogger4 != null && (c2378391Hwo = ((C2378381Hwn) iVideoEventLogger4).LIZIZ) != null) {
                            c2378391Hwo.LLLIIL = j3;
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("using mdl cache, key :");
                            sb2.append(str);
                            sb2.append(" size = ");
                            sb2.append(j);
                            sb2.append(" groupid = ");
                            if (!TextUtils.isEmpty(this.r.LJI)) {
                                str4 = this.r.LJI;
                            }
                            sb2.append(str4);
                            sb2.append(" miss reason = ");
                            sb2.append(i);
                            TTVideoEngineLog.i("DataLoaderComponentImpl", StringBuilderCache.release(sb2));
                        }
                        if ((map.size() >= 2 && !map.containsValue(str)) || (c0imp = this.r.LJIIIIZZ) == null) {
                            return;
                        }
                        ((C468760IJr) c0imp).LLJJL(j, "mdlhitcachesize", str);
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "DataLoaderComponentImpl__initUsingHandle_mHandler");
            this.LJFF = (C0IK3) transmitHandler;
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJ(int i) {
        C0IKE c0ike = this.LIZJ;
        if (c0ike.LIZJ != 3 && i == 0 && c0ike.LJIILJJIL && !c0ike.LJIILIIL) {
            long jLJJIIJZLJL = ((C2378381Hwn) this.LIZIZ).LJJIIJZLJL();
            LJJ(3, jLJJIIJZLJL);
            C0IM7 c0im7 = this.LJII;
            String str = this.LIZJ.LJJIFFI;
            String str2 = ((C0ILU) this.LIZ).LIZ.y.LIZ;
            c0im7.getClass();
            int i2 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJLLLLLLLZ(25, jLJJIIJZLJL, str, str2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0IM7] */
    @Override // X.InterfaceC468880IKd
    public final void LJI(Map<String, Object> map) {
        TTVideoEngineLog.i("DataLoaderComponentImpl", "dataLoaderBridge is linked");
        this.LJII = new Object() { // from class: X.0IM7
        };
        Context context = this.LJ;
        if (LJIILLIIL == null) {
            LJIILLIIL = new C469600IMx(context);
        }
        AVMDLURLFetcherBridge.setFetcherMaker(LJIILLIIL);
    }

    public final int LJIILLIIL(int i) {
        if (i != 12) {
            if (i != 301) {
                if (i != 1150 && i != 9009 && i != 9016 && i != 9018 && i != 9020) {
                    return -1;
                }
            } else {
                return this.LJIILIIL;
            }
        }
        getClass();
        int i2 = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJJJ(i);
    }

    public final String LJIJJ(C468970IKm c468970IKm) {
        C0IM7 c0im7 = this.LJII;
        String str = c468970IKm.LIZ;
        String str2 = c468970IKm.LIZIZ;
        long j = c468970IKm.LIZJ;
        String[] strArr = c468970IKm.LIZLLL;
        Resolution resolution = c468970IKm.LJ;
        String str3 = c468970IKm.LJFF;
        VideoInfo videoInfo = c468970IKm.LJI;
        String str4 = c468970IKm.LJII;
        String str5 = c468970IKm.LJIIIIZZ;
        boolean z = c468970IKm.LJIIIZ;
        boolean z2 = c468970IKm.LJIIJ;
        String str6 = c468970IKm.LJIIJJI;
        int i = c468970IKm.LJIIL;
        c0im7.getClass();
        int i2 = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJIILL(str, str2, j, strArr, resolution, str3, videoInfo, str4, str5, z, z2, str6, i);
    }

    @Override // X.InterfaceC468880IKd
    public final void onBufferEnd(int i) {
        if (i == 0 && this.LIZJ.LJIIJ > 0 && SystemClock.elapsedRealtime() >= this.LIZJ.LJIIJ) {
            LJJ(4, 1L);
            C0IM7 c0im7 = this.LJII;
            String str = this.LIZJ.LJJIFFI;
            String str2 = ((C0ILU) this.LIZ).LIZ.y.LIZ;
            c0im7.getClass();
            int i2 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJLLLLLLLZ(26, 1L, str, str2);
        }
    }

    @Override // X.InterfaceC469340ILx
    public final String LJIIJ(String str) {
        getClass();
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        String strLJJJJJL = dataLoaderHelper.LJJJJJL(str);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get preloadTraceId = ");
            sb.append(strLJJJJJL);
            TTVideoEngineLog.i("DataLoaderComponentImpl", StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(strLJJJJJL)) {
            getClass();
            dataLoaderHelper.LJJLIIIJILLIZJL(str);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reset preloadTraceId = ");
                sb2.append(strLJJJJJL);
                TTVideoEngineLog.i("DataLoaderComponentImpl", StringBuilderCache.release(sb2));
            }
        }
        return strLJJJJJL;
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIILIIL(boolean z) {
        long jMax;
        C468760IJr c468760IJr = ((C0ILU) this.LIZ).LIZ;
        MediaPlayer mediaPlayer = c468760IJr.pb;
        if ((mediaPlayer != null || (mediaPlayer = c468760IJr.e) != null) && LJIIZILJ()) {
            long longOption = mediaPlayer.getLongOption(73, -1L);
            long longOption2 = mediaPlayer.getLongOption(72, -1L);
            int intOption = mediaPlayer.getIntOption(62, 0);
            int intOption2 = mediaPlayer.getIntOption(61, 0);
            if (intOption == 1 && intOption2 == 1) {
                jMax = Math.max(0L, Math.min(longOption, longOption2));
            } else if (intOption2 == 1) {
                jMax = Math.max(0L, longOption);
            } else if (intOption != 1) {
                return;
            } else {
                jMax = Math.max(0L, longOption2);
            }
            LJJ(5, jMax);
        }
    }

    public final void LJJIFFI(int i) {
        if (!PlayerSettingCenter.isDisableUpdateCurrentPosToMDL().booleanValue()) {
            LJJ(1, i);
        }
        if (PlayerSettingCenter.getSyncPlayInfoToMdlAsync() && ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1C7B.LIZ(new ARunnableS347S0100000_11(this, 49), false);
            return;
        }
        if (((C0ILU) this.LIZ).LIZ.be) {
            return;
        }
        LJJI();
        if (this.LJIILJJIL <= 0) {
            return;
        }
        getClass();
        int i2 = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJZZIII();
    }

    @Override // X.InterfaceC468880IKd
    public final void LIZIZ(Error error) {
        String str;
        C469110ILa c469110ILa = this.LIZJ.LJJII;
        if (c469110ILa.LIZJ) {
            str = c469110ILa.LIZIZ;
        } else {
            str = c469110ILa.LIZ;
        }
        if ((error.domain.equals("kTTVideoErrorDomainVideoOSPlayer") || error.equals("kTTVideoErrorDomainVideoExoPlayer") || error.code == -499975) && !TextUtils.isEmpty(str) && str.startsWith("mdl")) {
            C0IKU c0iku = ((C0ILU) this.LIZ).LIZ.y;
            if (c0iku.LIZJ() && c0iku.getUrl().startsWith("mdl")) {
                getClass();
                int i = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
                dataLoaderHelper.LJJLIIIJLJLI(1004, -1);
                C0IM7 c0im7 = this.LJII;
                String url = c0iku.getUrl();
                c0im7.getClass();
                c0iku.setUrl(dataLoaderHelper.LJIIIZ(url));
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mdl failed: mIsDirectURL: ");
                    sb.append(c0iku.LIZJ());
                    sb.append(", mDirectUrlSrc: ");
                    sb.append(c0iku.getUrl());
                    TTVideoEngineLog.i("DataLoaderComponentImpl", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            if (!TextUtils.isEmpty(str) && str.startsWith("mdl")) {
                getClass();
                int i2 = DataLoaderHelper.LJJLIL;
                DataLoaderHelper dataLoaderHelper2 = C0IQ1.LIZ;
                dataLoaderHelper2.LJJLIIIJLJLI(1004, -1);
                getClass();
                String strLJIIIZ = dataLoaderHelper2.LJIIIZ(str);
                C469110ILa c469110ILa2 = this.LIZJ.LJJII;
                c469110ILa2.LIZ = strLJIIIZ;
                c469110ILa2.LIZJ = false;
                if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mdl failed: urlInfo: ");
                sb2.append(str);
                TTVideoEngineLog.i("DataLoaderComponentImpl", StringBuilderCache.release(sb2));
                return;
            }
            if (!error.domain.equals("kTTVideoErrorDomainVideoOSPlayer") && !error.domain.equals("kTTVideoErrorDomainVideoExoPlayer")) {
                return;
            }
            getClass();
            int i3 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJLJLI(1004, -1);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIIIZZ(Error error) {
        String strLIZLLL;
        if (this.LJIILJJIL != 0) {
            int i = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            if (dataLoaderHelper.LJJJJ(9018) != 0) {
                if (dataLoaderHelper.LJJJJ(9020) == 0) {
                    if (!dataLoaderHelper.LJJLIIIIJ.contains(Integer.valueOf(error.code))) {
                        return;
                    }
                }
                HashMap map = null;
                if (this.LJIILJJIL != 0) {
                    map = new HashMap();
                    synchronized (this) {
                        strLIZLLL = LIZLLL(this.LIZJ.LJJIFFI);
                    }
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("DataLoaderComponentImpl", O.C("get mdl info: ", strLIZLLL));
                    }
                    if (strLIZLLL != null && !TextUtils.isEmpty(strLIZLLL)) {
                        try {
                            JSONObject jSONObject = new JSONObject(strLIZLLL);
                            try {
                                if (!jSONObject.isNull("err_code")) {
                                    map.put("mdl_err_code", Integer.valueOf(((Number) jSONObject.get("err_code")).intValue()));
                                }
                                if (!jSONObject.isNull("sub_err_code")) {
                                    map.put("mdl_sub_err_code", Integer.valueOf(((Number) jSONObject.get("sub_err_code")).intValue()));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.tt.com3.dat30", "get29", "java/lang/Exception", ProfileManager.VERSION);
                                TTVideoEngineLog.d(e);
                            }
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.tt.com3.dat30", "get29", "org/json/JSONException", ProfileManager.VERSION);
                            TTVideoEngineLog.e("DataLoaderComponentImpl", e2.toString());
                        }
                    }
                }
                error.parameters.putAll(map);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIJI(X.C468970IKm r8) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468770IJs.LJIJI(X.0IKm):java.lang.String");
    }

    public final void LJJII(long j, JSONObject jSONObject) {
        getClass();
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJL(j, jSONObject);
    }

    public C468770IJs(Context context, C0ILU c0ilu) {
        super(c0ilu);
        this.LJIIIZ = new ArrayList<>();
        this.LJIIJ = new ArrayList<>();
        this.LJIIL = 1;
        this.LJIILIIL = 0;
        this.LJIILL = 0L;
        this.LJ = context;
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIIZ(String str, Map<String, String> map) {
        if (this.LJIIL == 1 && !C0IKG.LIZIZ(str)) {
            this.LJIIL = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not may use p2p, change enablesetplayinfo to 0, url");
            sb.append(str);
            TTVideoEngineLog.d("DataLoaderComponentImpl", StringBuilderCache.release(sb));
        }
    }

    public final void LJIL(int i, int i2) {
        if (i != 160) {
            if (i != 301) {
                getClass();
                int i3 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJLIIIJLJLI(i, i2);
                return;
            } else {
                this.LJIILIIL = i2;
                getClass();
                int i4 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJIJIIJI(i2);
                return;
            }
        }
        this.LJIILJJIL = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(int r12, long r13) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C468770IJs.LJJ(int, long):void");
    }
}
