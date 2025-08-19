package X;

import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722500SFp {
    public static C722540SFt LIZIZ() {
        return new C722540SFt(InfiniMusicPreloadApi.LoadState.LOADING, null, null, 6);
    }

    public static C722540SFt LIZJ() {
        return new C722540SFt(InfiniMusicPreloadApi.LoadState.SKIP, null, null, 6);
    }

    public static C722540SFt LIZ(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new C722540SFt(InfiniMusicPreloadApi.LoadState.FAIL, null, exception, 2);
    }

    public static C722540SFt LIZLLL(C722550SFu value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return new C722540SFt(InfiniMusicPreloadApi.LoadState.SUCCESS, value, null, 4);
    }
}
