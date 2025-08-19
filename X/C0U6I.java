package X;

import com.bytedance.creationkit.jni.NPApplyTarget;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.SwitchFrom;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6I, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6I {
    public NPApplyTarget LIZ;
    public final InterfaceC741680SwN LIZIZ;
    public final C0U6Y LIZJ;
    public Function0<Unit> LIZLLL;
    public final SwitchFrom LJ;

    public C0U6I(NPApplyTarget nleTarget, InterfaceC741680SwN pack, C0U6Y scene, SwitchFrom from, int i) {
        from = (i & 16) != 0 ? SwitchFrom.NONE : from;
        Intrinsics.checkNotNullParameter(nleTarget, "nleTarget");
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = nleTarget;
        this.LIZIZ = pack;
        this.LIZJ = scene;
        this.LIZLLL = null;
        this.LJ = from;
    }
}
