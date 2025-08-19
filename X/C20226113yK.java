package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer$playStatus$1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13yK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20226113yK<T> implements InterfaceC791210Uu4 {
    public static final C20226113yK<T> a = new C20226113yK<>();

    @Override // X.InterfaceC791210Uu4
    public final void accept(Object obj) {
        C20081813b3 c20081813b3 = (C20081813b3) obj;
        String str = SnapShotPlayer.LJIIIZ;
        Intrinsics.checkNotNull(str);
        GoldBoosterKtxKt.LIZ(new SnapShotPlayer$playStatus$1("onFailed", str));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("快照 onFailed: ");
        sb.append(c20081813b3.LIZIZ);
        sb.append(", ");
        sb.append(c20081813b3.LIZJ);
        C1267060iy5.LIZ(StringBuilderCache.release(sb));
        String string = c20081813b3.LIZJ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1296000jil.LIZIZ(false, string, 0L, 4);
        String str2 = c20081813b3.LIZIZ;
        C20091713ce c20091713ce = C20091713ce.LJIJI;
        c20091713ce.LIZ.LIZLLL(str2, SnapShotPlayer.LJIIJ);
        c20091713ce.LIZJ.LIZLLL(str2, SnapShotPlayer.LJIIJJI);
        c20091713ce.LJII.LIZLLL(str2, SnapShotPlayer.LJIIL);
    }
}
