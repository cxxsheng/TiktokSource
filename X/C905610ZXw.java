package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905610ZXw {
    public final ConcurrentHashMap<String, C0ZYE> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C0ZYE> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZJ(name, LiveAudienceAvatarConfig.DEFAULT);
    }

    public final void LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LJ(name, LiveAudienceAvatarConfig.DEFAULT);
    }

    public static void LJFF(String str, ConcurrentHashMap concurrentHashMap) {
        C0ZYE c0zye = (C0ZYE) concurrentHashMap.get(str);
        if (c0zye == null) {
            c0zye = new C0ZYE();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c0zye.LIZ = str;
            concurrentHashMap.put(str, c0zye);
        }
        c0zye.LIZIZ = SystemClock.elapsedRealtime();
    }

    public final void LIZJ(String name, String type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "sei")) {
            LIZ(name, this.LIZIZ);
        } else {
            LIZ(name, this.LIZ);
        }
    }

    public final void LJ(String name, String type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "sei")) {
            LJFF(name, this.LIZIZ);
        } else {
            LJFF(name, this.LIZ);
        }
    }

    public static void LIZ(String str, ConcurrentHashMap concurrentHashMap) {
        C0ZYE c0zye = (C0ZYE) concurrentHashMap.get(str);
        if (c0zye != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int i = c0zye.LJ + 1;
            c0zye.LJ = i;
            long j = (jElapsedRealtime - c0zye.LIZIZ) + c0zye.LIZJ;
            c0zye.LIZJ = j;
            c0zye.LIZLLL = (long) ((j * 1.0f) / i);
        }
    }
}
