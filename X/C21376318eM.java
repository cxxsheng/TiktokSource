package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashRemoveAudioLogicAb;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18eM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21376318eM {
    public static final Map<String, TTVideoEngine> LIZ = new ConcurrentHashMap();
    public static final Map<String, Boolean> LIZIZ = new ConcurrentHashMap();

    @JvmStatic
    public static final TTVideoEngine LIZ(String videoUrl, int i, boolean z, boolean z2, String decryptKey, int i2) {
        TTVideoEngine tTVideoEngine;
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(decryptKey, "decryptKey");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        Object obj = concurrentHashMap.get(videoUrl);
        Object obj2 = obj;
        if (obj == null) {
            if (i == -1) {
                tTVideoEngine = new TTVideoEngine(C18WZ.LJII, 0);
            } else {
                tTVideoEngine = new TTVideoEngine(C18WZ.LJII, i);
            }
            tTVideoEngine.setIsMute(true);
            tTVideoEngine.setTag("splash_ad");
            tTVideoEngine.setIntOption(4, 2);
            C18WZ.LIZLLL().getClass();
            if (C18WZ.LJJIL != null && ((Number) SplashRemoveAudioLogicAb.LIZ.getValue()).intValue() == 1 && Intrinsics.areEqual("1128", C18WZ.LIZ().LIZIZ())) {
                tTVideoEngine.setIntOption(42138, 1);
            }
            if (i2 != 0) {
                if (i2 != 1) {
                    int i3 = C18WZ.LIZLLL().LJIILL;
                    tTVideoEngine.setIntOption(322, 1);
                    tTVideoEngine.setIntOption(118, i3);
                    tTVideoEngine.setIntOption(202, i3 + 1000);
                    tTVideoEngine.setDirectURL(videoUrl);
                } else {
                    tTVideoEngine.setDirectURL(videoUrl);
                }
            } else {
                tTVideoEngine.setLocalURL(videoUrl);
            }
            if (z) {
                tTVideoEngine.setAsyncInit(true, 1);
            } else {
                tTVideoEngine.setAsyncInit(false, 0);
            }
            C21340418Wp c21340418Wp = C18WZ.LIZLLL().LJIIL;
            Intrinsics.checkNotNullExpressionValue(c21340418Wp, "getSplashAdSettings().splashVideoConfig");
            C18XJ.LIZ(c21340418Wp, tTVideoEngine);
            if (!TextUtils.isEmpty(decryptKey)) {
                tTVideoEngine.setDecryptionKey(decryptKey);
            }
            tTVideoEngine.setStartTime(0);
            tTVideoEngine.setLooping(z2);
            concurrentHashMap.put(videoUrl, tTVideoEngine);
            obj2 = tTVideoEngine;
        }
        return (TTVideoEngine) obj2;
    }
}
