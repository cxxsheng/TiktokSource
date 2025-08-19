package X;

import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.13fJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20108213fJ {
    public final boolean LIZ;
    public final PlaySessionV3 LIZIZ;
    public final Function1<PlaySessionV3, Unit> LIZJ;
    public final int LIZLLL;
    public final int LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C20108213fJ(boolean z, PlaySessionV3 playSessionV3, Function1<? super PlaySessionV3, Unit> function1, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = playSessionV3;
        this.LIZJ = function1;
        this.LIZLLL = i;
        this.LJ = i2;
        if (function1 != 0) {
            function1.invoke(playSessionV3);
        }
    }
}
