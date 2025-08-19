package X;

import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeDitoResponse;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976780bPt {
    public static final C976780bPt LIZ = new C976780bPt();
    public static final Keva LIZIZ = Keva.getRepo("life_mall_guess_like_cache");
    public static final Map<String, Pair<C976830bPy, GuessLikeDitoResponse>> LIZJ = new LinkedHashMap();

    public static void LIZ(final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0bPv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C976780bPt.LIZ.LIZIZ(scene);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C976780bPt.LIZIZ(java.lang.String):void");
    }
}
