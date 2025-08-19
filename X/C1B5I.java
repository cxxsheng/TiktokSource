package X;

import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayScene;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5I, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B5I implements InterfaceC534800KrT {
    public final SessionPlayState LIZ;
    public final SessionPlayScene LIZIZ;

    public C1B5I(SessionPlayState state, SessionPlayScene scene) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = state;
        this.LIZIZ = scene;
    }
}
