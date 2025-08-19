package X;

import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ChorusVideoSinkManager;
import com.bytedance.live.livelink.kmp.impl.extend.spatialaudio.SpatialAudioManager;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.ss.bytertc.engine.video.IVideoSink;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642490P1w {
    public static final C0P22 LJII(C0P4R c0p4r) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        return c0p4r.LIZJ().LJI;
    }

    public static final C0P1M LIZIZ(C0P4R c0p4r) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        return c0p4r.LIZJ().LJIIJJI.invoke();
    }

    public static final C0P33 LIZJ(C0P4R c0p4r) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        return (C0P33) c0p4r.LIZJ().LJIILIIL.getValue();
    }

    public static final C0P20 LIZLLL(C0P4R c0p4r) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        InterfaceC642710P2s interfaceC642710P2s = c0p4r.LIZJ().LJ;
        if (interfaceC642710P2s != null) {
            return interfaceC642710P2s.LIZJ(LJ(c0p4r));
        }
        return null;
    }

    public static final String LJ(C0P4R c0p4r) {
        C0P2M c0p2m;
        String str;
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        C0P2N c0p2nLJI = LJI(c0p4r);
        if (c0p2nLJI == null || (c0p2m = c0p2nLJI.LIZJ) == null || (str = c0p2m.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    public static final InterfaceC642410P1o LJFF(C0P4R c0p4r) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        InterfaceC642090P0i interfaceC642090P0i = c0p4r.LIZJ().LJFF;
        if (interfaceC642090P0i != null) {
            return interfaceC642090P0i.LIZ();
        }
        return null;
    }

    public static final C0P2N LJI(C0P4R c0p4r) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        C0P35 c0p35 = c0p4r.LIZJ().LIZJ;
        if (c0p35 != null) {
            return (C0P2N) c0p35.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class));
        }
        return null;
    }

    public static final ISpatialAudio LJIIJ(SpatialAudioManager spatialAudioManager, String roomID) {
        C0P20 c0p20LIZJ;
        Intrinsics.checkNotNullParameter(spatialAudioManager, "<this>");
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        InterfaceC642710P2s interfaceC642710P2s = spatialAudioManager.LIZ.LJ;
        if (interfaceC642710P2s != null && (c0p20LIZJ = interfaceC642710P2s.LIZJ(roomID)) != null) {
            return c0p20LIZJ.LJFF();
        }
        return null;
    }

    public static final void LJIIL(C0P4R c0p4r, CustomWorkThread customWorkThread) {
        C0P3F c0p3f;
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        if (customWorkThread != null && (c0p3f = c0p4r.LIZJ().LIZIZ) != null) {
            c0p3f.LJ(customWorkThread);
        }
    }

    public static final boolean LJIIIIZZ(ChorusVideoSinkManager chorusVideoSinkManager, String interactID) {
        C0P1O c0p1oLJFF;
        ConcurrentHashMap<String, C642180P0r> concurrentHashMap;
        Intrinsics.checkNotNullParameter(chorusVideoSinkManager, "<this>");
        Intrinsics.checkNotNullParameter(interactID, "interactID");
        C0P1Y c0p1y = chorusVideoSinkManager.LIZ.LJIIJ;
        if (c0p1y != null && (c0p1oLJFF = c0p1y.LJFF()) != null && (concurrentHashMap = c0p1oLJFF.LJI) != null) {
            return concurrentHashMap.containsKey(interactID);
        }
        return false;
    }

    public static final IVideoSink LJIIJJI(C0P4R c0p4r, String interactID) {
        C642180P0r c642180P0r;
        C0P1O c0p1oLJFF;
        ConcurrentHashMap<String, C642180P0r> concurrentHashMap;
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        Intrinsics.checkNotNullParameter(interactID, "interactID");
        C0P1Y c0p1y = c0p4r.LIZJ().LJIIJ;
        if (c0p1y != null && (c0p1oLJFF = c0p1y.LJFF()) != null && (concurrentHashMap = c0p1oLJFF.LJI) != null) {
            c642180P0r = concurrentHashMap.get(interactID);
        } else {
            c642180P0r = null;
        }
        if (!(c642180P0r instanceof IVideoSink)) {
            return null;
        }
        return c642180P0r;
    }

    public static final long LIZ(C0P28 roomConfig, C0P4R c0p4r, Function1 function1) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        Intrinsics.checkNotNullParameter(roomConfig, "roomConfig");
        return LJIILIIL(c0p4r, "ExtendContextHolder createAndEnter", new ALambdaS289S0300000_15(roomConfig, (C0P28) c0p4r, (C0P4R) function1, (Function1<? super C0P20, Unit>) 24));
    }

    public static void LJIIIZ(C0P4R c0p4r, String apiName, String parameterInfo) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(parameterInfo, "parameterInfo");
        InterfaceC642730P2u interfaceC642730P2u = c0p4r.LIZJ().LIZ;
        if (interfaceC642730P2u != null) {
            interfaceC642730P2u.LJII(apiName, parameterInfo, null, null);
        }
    }

    public static long LJIILIIL(C0P4R c0p4r, String taskInfo, Function0 task) {
        Intrinsics.checkNotNullParameter(c0p4r, "<this>");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(task, "task");
        C0P3F c0p3f = c0p4r.LIZJ().LIZIZ;
        if (c0p3f != null) {
            return c0p3f.LIZIZ(0L, taskInfo, task);
        }
        return -1L;
    }
}
