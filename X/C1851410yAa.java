package X;

import com.bytedance.keva.Keva;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851410yAa extends AbstractC1851800yBD {
    public final Keva LIZJ = Keva.getRepo("TOGETHER_WATCH_BIG_ROOM");

    @Override // X.AbstractC1851800yBD
    public final Integer LJFF() {
        return null;
    }

    @Override // X.AbstractC1851800yBD
    public final String LJIIIIZZ(int i, String str) {
        return "";
    }

    @Override // X.AbstractC1851800yBD
    public final String LJIIIZ() {
        return "co_play_watch";
    }

    @Override // X.AbstractC1851800yBD
    public final boolean LJIIL() {
        return true;
    }

    @Override // X.AbstractC1851800yBD
    public final boolean LJIILIIL(C1851420yAb params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // X.AbstractC1851800yBD
    public final int LJII() {
        return TopWindowType.TogetherWatchBigRoom.getType();
    }

    @Override // X.AbstractC1851800yBD
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.im_bg_im_online_list_cell_red_dot_large);
    }

    @Override // X.AbstractC1851800yBD
    public final boolean LJIILJJIL() {
        return !LJIILL();
    }

    public final boolean LJIILL() {
        return this.LIZJ.getBoolean(PlatformAbility.LIZIZ.getAccount().getCurUserId(), false);
    }

    @Override // X.AbstractC1851800yBD
    public final void LIZLLL(C1389070m8s params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C16ET c16etLIZ = C1726060uuP.LIZ(params.LIZJ, "top_window");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }
}
