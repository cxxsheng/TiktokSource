package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.bytertc.engine.live.MixedStreamVideoConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OyE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640910OyE extends C640920OyF {
    public final RTCEngine LIZLLL;
    public final C641100OyX LJ;
    public final C641990Ozy LJFF;
    public final C641780Ozd LJI;
    public final String LJII;
    public final C641020OyP LJIIIIZZ;
    public MixedStreamPushTargetConfig LJIIIZ;
    public final C641000OyN LJIIJ;
    public MixedStreamConfig LJIIJJI;
    public final boolean LJIIL;

    @Override // X.C640920OyF
    public final void LIZ() {
        C641000OyN c641000OyN = this.LJIIJ;
        c641000OyN.LIZ = false;
        c641000OyN.LIZIZ.clear();
        ((HashMap) c641000OyN.LIZJ).clear();
        LJII(this.LJIIJJI);
    }

    @Override // X.C640920OyF
    public final void LJ() {
        this.LIZ = false;
        this.LIZLLL.stopPushMixedStream(this.LJII, MixedStreamPushTargetType.PUSH_TO_CDN);
        C641000OyN c641000OyN = this.LJIIJ;
        c641000OyN.LIZIZ.clear();
        c641000OyN.LIZ = false;
        ((HashMap) c641000OyN.LIZJ).clear();
        ((HashMap) c641000OyN.LJ).clear();
    }

    @Override // X.C640920OyF
    public final void LJI(List<String> list) {
        this.LJIIJ.LIZJ(list);
    }

    @Override // X.C640920OyF
    public final void LIZJ(String str) {
        C641000OyN c641000OyN = this.LJIIJ;
        c641000OyN.LJFF = str;
        c641000OyN.LIZIZ();
        LJII(this.LJIIJJI);
    }

    public final void LJII(MixedStreamConfig mixedStreamConfig) {
        MixedStreamVideoConfig mixedStreamVideoConfig;
        int i = this.LJI.LJII;
        if (i > 0 && mixedStreamConfig != null && (mixedStreamVideoConfig = mixedStreamConfig.videoConfig) != null) {
            mixedStreamVideoConfig.bitrate = i;
        }
        this.LJIIJJI = mixedStreamConfig;
        this.LJIIJ.LIZ(mixedStreamConfig);
        this.LIZLLL.updatePushMixedStream(this.LJII, this.LJIIIZ, mixedStreamConfig);
    }

    @Override // X.C640920OyF
    public final void LIZLLL(MixedStreamConfig mixedStreamConfig) {
        String strLIZLLL;
        int i;
        MixedStreamVideoConfig mixedStreamVideoConfig;
        this.LIZ = true;
        if (this.LJFF.LJIILIIL.LJII == C641720OzX.LIZ && (i = this.LJI.LJII) > 0 && (mixedStreamVideoConfig = mixedStreamConfig.videoConfig) != null) {
            mixedStreamVideoConfig.bitrate = i;
        }
        this.LJIIIZ = new MixedStreamPushTargetConfig();
        C641020OyP c641020OyP = this.LJIIIIZZ;
        if (c641020OyP != null) {
            if (this.LJIIL) {
                C0CCD c0ccd = (C0CCD) ((ConcurrentHashMap) c641020OyP.LJJZZIII).get(this.LJII);
                if (c0ccd != null) {
                    strLIZLLL = c0ccd.LIZIZ;
                } else {
                    strLIZLLL = null;
                }
            } else {
                strLIZLLL = c641020OyP.LIZ().LIZLLL();
            }
            this.LJIIIZ.pushCDNURL = strLIZLLL;
            this.LJIIJJI = mixedStreamConfig;
            this.LJIIJ.LIZ(mixedStreamConfig);
            this.LIZLLL.startPushMixedStream(this.LJII, this.LJIIIZ, mixedStreamConfig);
        }
    }

    @Override // X.C640920OyF
    public final void LIZIZ(Client.ChorusSpatialAudioLayout chorusSpatialAudioLayout, int i) {
        C641000OyN c641000OyN = this.LJIIJ;
        c641000OyN.LIZ = true;
        float f = i;
        if (chorusSpatialAudioLayout == Client.ChorusSpatialAudioLayout.RING_LAYOUT) {
            float f2 = -f;
            ((HashMap) c641000OyN.LJ).put(0, new C640980OyL(new Position(100.0f, f2, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(1, new C640980OyL(new Position(100.0f, f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(2, new C640980OyL(new Position(101.0f, f2 * 0.8f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(3, new C640980OyL(new Position(101.0f, 0.8f * f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(4, new C640980OyL(new Position(102.0f, f2 * 0.6f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(5, new C640980OyL(new Position(102.0f, 0.6f * f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(6, new C640980OyL(new Position(103.0f, f2 * 0.4f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(7, new C640980OyL(new Position(103.0f, 0.4f * f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(8, new C640980OyL(new Position(104.0f, f2 * 0.2f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(9, new C640980OyL(new Position(104.0f, f * 0.2f, 0.0f)));
        } else {
            float f3 = -f;
            ((HashMap) c641000OyN.LJ).put(0, new C640980OyL(new Position(100.0f, f3, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(1, new C640980OyL(new Position(100.0f, f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(2, new C640980OyL(new Position(105.0f, f3, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(3, new C640980OyL(new Position(105.0f, f, 0.0f)));
            float f4 = f3 / 2.0f;
            ((HashMap) c641000OyN.LJ).put(4, new C640980OyL(new Position(100.0f, f4, 0.0f)));
            float f5 = f / 2.0f;
            ((HashMap) c641000OyN.LJ).put(5, new C640980OyL(new Position(100.0f, f5, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(6, new C640980OyL(new Position(105.0f, f4, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(7, new C640980OyL(new Position(105.0f, f5, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(8, new C640980OyL(new Position(100.0f, 0.0f, 0.0f)));
            ((HashMap) c641000OyN.LJ).put(9, new C640980OyL(new Position(105.0f, 0.0f, 0.0f)));
        }
        c641000OyN.LIZJ(c641000OyN.LIZIZ);
        LJII(this.LJIIJJI);
    }

    public C640910OyE(RTCEngine rTCEngine, C641100OyX c641100OyX, String str, C641020OyP c641020OyP, boolean z) {
        this.LJII = "";
        this.LIZLLL = rTCEngine;
        this.LJ = c641100OyX;
        this.LIZIZ = Config.MixStreamType.SERVER_MIX;
        C641990Ozy c641990Ozy = c641100OyX.LJIIZILJ;
        this.LJFF = c641990Ozy;
        this.LJI = c641990Ozy.LJ;
        this.LJII = str;
        this.LJIIIIZZ = c641020OyP;
        this.LJIIJ = new C641000OyN(c641100OyX);
        this.LJIIL = z;
    }

    @Override // X.C640920OyF
    public final void LJFF(final List<C641740OzZ> list, final String str, final boolean z, final boolean z2, final Map<String, Client.RTCWaterMarkRegion> map) throws JSONException {
        MixedStreamConfig mixedStreamConfigLJII;
        String str2;
        String strLIZLLL;
        C641100OyX c641100OyX = this.LJ;
        C641020OyP c641020OyP = c641100OyX.LIZ;
        JSONObject jSONObjectLJIIIIZZ = c641100OyX.LJIIIIZZ(this.LJII);
        if (c641020OyP.LJIIJJI == Config.Character.ANCHOR && c641020OyP.LJJIJIIJI == Config.MixStreamType.SERVER_MIX && !TextUtils.isEmpty(c641020OyP.LIZ().LIZLLL())) {
            if (c641020OyP.LIZ != null && ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(c641020OyP.LIZ.getLooper())) {
                c641020OyP.LIZ.post(new Runnable() { // from class: X.0OyH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f.LJFF(list, str, z, z2, map);
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMixStream, isExtraMixer=");
            sb.append(this.LJIIL);
            AVLog.iow("ServerStreamMixer", StringBuilderCache.release(sb));
            if (this.LJIIL) {
                mixedStreamConfigLJII = this.LJ.LJI((C0CCD) ((ConcurrentHashMap) c641020OyP.LJJZZIII).get(this.LJII), false);
            } else {
                mixedStreamConfigLJII = this.LJ.LJII(false);
            }
            if (mixedStreamConfigLJII == null) {
                return;
            }
            AVLog.debugTrace(list, str);
            this.LJ.LJFF(list, mixedStreamConfigLJII);
            if (str != null) {
                str2 = str;
            } else {
                str2 = "";
            }
            AVLog.i("ServerStreamMixer", str2);
            mixedStreamConfigLJII.userConfigExtraInfo = str;
            if (this.LJIIL) {
                C0CCD c0ccd = (C0CCD) ((ConcurrentHashMap) c641020OyP.LJJZZIII).get(this.LJII);
                if (c0ccd != null) {
                    strLIZLLL = c0ccd.LIZIZ;
                } else {
                    strLIZLLL = null;
                }
            } else {
                strLIZLLL = c641020OyP.LIZ().LIZLLL();
            }
            if (jSONObjectLJIIIIZZ != null && !TextUtils.isEmpty(strLIZLLL)) {
                try {
                    Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("stream-[0-9]+([0-9]{5})").matcher(c641020OyP.LIZ().LIZLLL());
                    if (matcher.find()) {
                        jSONObjectLJIIIIZZ.put("streamName", matcher.group());
                        mixedStreamConfigLJII.authInfo = jSONObjectLJIIIIZZ;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.ServerStreamMixer", "updateMixStream", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (map != null) {
                this.LJ.LIZLLL(z2, map, mixedStreamConfigLJII);
            }
            LJII(mixedStreamConfigLJII);
        }
    }
}
