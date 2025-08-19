package X;

import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.13fO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20108713fO {
    public static final C20108213fJ LIZIZ(PlaySessionV3 playSessionV3, Function1<? super PlaySessionV3, Unit> function1) {
        return new C20108213fJ(true, playSessionV3, function1, -1, -1);
    }

    public static C20108213fJ LIZ(Function1 function1, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            function1 = null;
        }
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        return new C20108213fJ(false, null, function1, i, i2);
    }
}
