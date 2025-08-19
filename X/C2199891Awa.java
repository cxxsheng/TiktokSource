package X;

import Y.AFunctionS462S0100000_29;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Awa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199891Awa implements InterfaceC1900830zSI {
    public final IAIChooseMusicManager LIZ = MusicServiceV2Impl.LIZJ().LJJIII();
    public final InterfaceC2199901Awb LIZIZ = MusicServiceV2Impl.LIZJ().LJIILJJIL();

    public final String LIZJ() {
        return this.LIZIZ.LJII();
    }

    public final void LIZLLL() {
        this.LIZ.LJFF();
    }

    public final void LJ() {
        this.LIZ.reset();
    }

    public final Observable LIZIZ(HashMap map) {
        return LIZ(20, 0, null, map, false);
    }

    public final void LJFF(String str, C11HA c11ha, String str2) {
        this.LIZIZ.LIZ(str, c11ha, str2);
    }

    @Override // X.InterfaceC1900830zSI
    public final Observable LIZ(int i, int i2, Integer num, HashMap map, boolean z) {
        Observable map2 = this.LIZ.LIZIZ(0, i, i2, num, map, z).map(new AFunctionS462S0100000_29((Function1) AFLambdaS405S0000000_46.get$arr$(275), 23));
        Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
        return map2;
    }
}
