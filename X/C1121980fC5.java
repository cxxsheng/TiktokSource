package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fC5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121980fC5 {
    public static boolean LIZ;
    public static AudioManager LIZIZ;
    public static AudioFocusRequest LIZJ;
    public static final CopyOnWriteArrayList<WeakReference<InterfaceC1122000fC7>> LIZLLL = new CopyOnWriteArrayList<>();
    public static final C1121990fC6 LJ = C1121990fC6.a;

    public static void LIZ() {
        AudioManager audioManager;
        try {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    AudioFocusRequest audioFocusRequest = LIZJ;
                    if (audioFocusRequest != null && (audioManager = LIZIZ) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocusRequest(audioManager, audioFocusRequest);
                    }
                    LIZJ = null;
                } else {
                    C1121990fC6 c1121990fC6 = LJ;
                    AudioManager audioManager2 = LIZIZ;
                    if (audioManager2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager2, c1121990fC6);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.uti.pad23", "abaaufoc", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            LIZIZ = null;
            LIZLLL.clear();
            LIZ = false;
        }
    }

    public static void LIZJ(InterfaceC1122000fC7 interfaceC1122000fC7) {
        Iterator<WeakReference<InterfaceC1122000fC7>> it = LIZLLL.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC1122000fC7> next = it.next();
            if (Intrinsics.areEqual(next.get(), interfaceC1122000fC7)) {
                LIZLLL.remove(next);
            }
        }
    }

    public static boolean LIZIZ(Context context) {
        Object systemService;
        AudioManager audioManager;
        Integer numValueOf;
        boolean z = true;
        if (LIZ) {
            return true;
        }
        if (context == null) {
            systemService = null;
        } else {
            try {
                systemService = context.getSystemService("audio");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.uti.pad23", "reaufoc", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        LIZIZ = audioManager;
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(2).build()).setAcceptsDelayedFocusGain(true);
            C1121990fC6 c1121990fC6 = LJ;
            if (c1121990fC6 != null) {
                CallbackContextCarrier.captureAndSet(c1121990fC6);
            }
            AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(c1121990fC6).setWillPauseWhenDucked(true).build();
            LIZJ = audioFocusRequestBuild;
            AudioManager audioManager2 = LIZIZ;
            if (audioManager2 == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager2, audioFocusRequestBuild) != 1) {
                z = false;
            }
            LIZ = z;
            return z;
        }
        AudioManager audioManager3 = LIZIZ;
        if (audioManager3 == null || (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager3, LJ, 3, 1))) == null || numValueOf.intValue() != 1) {
            z = false;
        }
        LIZ = z;
        return z;
    }
}
