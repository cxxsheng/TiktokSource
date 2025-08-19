package X;

import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZZ2, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZZ2 {
    public static volatile Map<Integer, ConcurrentLinkedQueue<String>> LIZ = new LinkedHashMap();
    public static final Map<Integer, Integer> LIZIZ = new LinkedHashMap();

    @JvmStatic
    public static final void LIZIZ(String str) {
        ILivePlayerALogger iLivePlayerALoggerAlog;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService.alog()) != null) {
            iLivePlayerALoggerAlog.d("tt_live_player", str);
        } else {
            Intrinsics.checkNotNull(str);
        }
    }

    @JvmStatic
    public static final void LIZLLL(String str) {
        ILivePlayerALogger iLivePlayerALoggerAlog;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService.alog()) != null) {
            iLivePlayerALoggerAlog.e("tt_live_player", str);
        } else {
            Intrinsics.checkNotNull(str);
        }
    }

    @JvmStatic
    public static final void LJ(String str) {
        ILivePlayerALogger iLivePlayerALoggerAlog;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService.alog()) != null) {
            iLivePlayerALoggerAlog.e("LiveVrEffect_VrEffectDownloader", str);
        } else {
            Intrinsics.checkNotNull(str);
        }
    }

    @JvmStatic
    public static final String LJFF(int i) {
        String string;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) ((LinkedHashMap) LIZ).get(Integer.valueOf(i));
        if (concurrentLinkedQueue == null || (string = concurrentLinkedQueue.toString()) == null) {
            return "";
        }
        return string;
    }

    @JvmStatic
    public static final void LJI(String str) {
        ILivePlayerALogger iLivePlayerALoggerAlog;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService.alog()) != null) {
            iLivePlayerALoggerAlog.i("tt_live_player", str);
        } else {
            Intrinsics.checkNotNull(str);
        }
    }

    @JvmStatic
    public static final void LIZJ(String tag, String str) {
        ILivePlayerALogger iLivePlayerALoggerAlog;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService.alog()) != null) {
            iLivePlayerALoggerAlog.d(tag, str);
        } else {
            Intrinsics.checkNotNull(str);
        }
    }

    @JvmStatic
    public static final void LJII(String tag, String str) {
        ILivePlayerALogger iLivePlayerALoggerAlog;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService.alog()) != null) {
            iLivePlayerALoggerAlog.i(tag, str);
        } else {
            Intrinsics.checkNotNull(str);
        }
    }

    @JvmStatic
    public static final void LIZ(int i, String str) {
        if (((LinkedHashMap) LIZ).get(Integer.valueOf(i)) == null) {
            Map<Integer, ConcurrentLinkedQueue<String>> map = LIZ;
            Map<Integer, Integer> map2 = LIZIZ;
            if (((LinkedHashMap) map).get(((LinkedHashMap) map2).get(Integer.valueOf(i))) == null) {
                ConcurrentLinkedQueue<String> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                concurrentLinkedQueue.add(String.valueOf(str));
                LIZ.put(Integer.valueOf(i), concurrentLinkedQueue);
                return;
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
            ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) linkedHashMap.get(((LinkedHashMap) map2).get(Integer.valueOf(i)));
            if (concurrentLinkedQueue2 == null) {
                return;
            }
            concurrentLinkedQueue2.add(String.valueOf(str));
            return;
        }
        ConcurrentLinkedQueue concurrentLinkedQueue3 = (ConcurrentLinkedQueue) ((LinkedHashMap) LIZ).get(Integer.valueOf(i));
        if (concurrentLinkedQueue3 == null) {
            return;
        }
        concurrentLinkedQueue3.add(String.valueOf(str));
    }
}
