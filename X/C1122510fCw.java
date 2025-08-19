package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122510fCw {
    public static boolean LIZ;
    public static AudioManager LIZIZ;
    public static AudioFocusRequest LIZJ;
    public static final List<WeakReference<InterfaceC1122530fCy>> LIZLLL = new ArrayList();
    public static final C1122520fCx LJ = C1122520fCx.a;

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
                    C1122520fCx c1122520fCx = LJ;
                    AudioManager audioManager2 = LIZIZ;
                    if (audioManager2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager2, c1122520fCx);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.pip.uti.pin3", "abaaufoc", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("abandonAudioFocus exception :");
                sb.append(e);
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("PinchAudioManagerHelper", strRelease, null);
            }
        } finally {
            LIZIZ = null;
            ((ArrayList) LIZLLL).clear();
            LIZ = false;
        }
    }

    public static void LIZIZ(InterfaceC1122530fCy interfaceC1122530fCy) {
        if (interfaceC1122530fCy != null) {
            ((ArrayList) LIZLLL).add(new WeakReference(interfaceC1122530fCy));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerAudioFocusListener ");
            sb.append(interfaceC1122530fCy);
            StringBuilderCache.release(sb);
        }
    }

    public static void LIZLLL(InterfaceC1122530fCy interfaceC1122530fCy) {
        Iterator it = ((ArrayList) LIZLLL).iterator();
        if (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj == null || Intrinsics.areEqual(obj, interfaceC1122530fCy)) {
                it.remove();
            }
        }
    }

    public static boolean LIZJ(Context context) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.pip.uti.pin3", "reaufoc", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestAudioFocus exception :");
                sb.append(e);
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("PinchAudioManagerHelper", strRelease, null);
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
            C1122520fCx c1122520fCx = LJ;
            if (c1122520fCx != null) {
                CallbackContextCarrier.captureAndSet(c1122520fCx);
            }
            AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(c1122520fCx).build();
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
