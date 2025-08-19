package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.utils.ReplayDanmakuUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1899807Pl {
    public final int LIZ;
    public final DataCenter LIZIZ;
    public Function0<Unit> LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public String LJFF;
    public boolean LJI;
    public Function1<? super C1726906im, Unit> LJII;
    public final int LJIIIIZZ;
    public final Pair<Integer, Integer> LJIIIZ;
    public final int LJIIJ;
    public int LJIIJJI;
    public final int LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;

    public C1899807Pl(int i, Episode episode, DataCenter bindDataCenter) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(bindDataCenter, "bindDataCenter");
        this.LIZ = i;
        this.LIZIZ = bindDataCenter;
        this.LJ = "";
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b2e5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        this.LJFF = strLJJIII;
        this.LJI = true;
        this.LJIIIIZZ = R.layout.__res_0x7f0d3a84;
        this.LJIIIZ = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f086ac4), Integer.valueOf(R.drawable.__res_0x7f086ac5));
        ReplayDanmakuUtilsKt.LIZJ("FFFFFF");
        ReplayDanmakuUtilsKt.LIZJ("000000");
        this.LJIIJ = C1621630sBy.LJ(R.color.__res_0x7f062382);
        this.LJIIJJI = 2;
        this.LJIIL = 50;
        this.LJIILIIL = "default";
        this.LJIILJJIL = "";
        this.LJIILL = "";
    }
}
