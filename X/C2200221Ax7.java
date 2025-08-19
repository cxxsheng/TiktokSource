package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ax7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200221Ax7 {
    public final NetLyricType LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final NetLyricsLanguage LIZLLL;

    public C2200221Ax7(NetLyricType lyricType, String lineTxt, int i, NetLyricsLanguage netLyricsLanguage) {
        Intrinsics.checkNotNullParameter(lyricType, "lyricType");
        Intrinsics.checkNotNullParameter(lineTxt, "lineTxt");
        this.LIZ = lyricType;
        this.LIZIZ = lineTxt;
        this.LIZJ = i;
        this.LIZLLL = netLyricsLanguage;
    }
}
