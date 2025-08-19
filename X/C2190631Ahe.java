package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;

/* renamed from: X.1Ahe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190631Ahe {
    public static final C2190651Ahg LIZ(C2194521Anv c2194521Anv) {
        String str = c2194521Anv.LJIIJJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c2194521Anv.LJIIL;
        if (str3 != null) {
            str2 = str3;
        }
        String originMusicId = c2194521Anv.getOriginMusicId();
        C2188471AeA c2188471AeA = NetMediaType.Companion;
        String str4 = c2194521Anv.LIZLLL;
        c2188471AeA.getClass();
        NetMediaType netMediaTypeLIZ = C2188471AeA.LIZ(str4);
        if (netMediaTypeLIZ == null) {
            netMediaTypeLIZ = NetMediaType.UGC_CLIP;
        }
        return new C2190651Ahg(str, str2, originMusicId, netMediaTypeLIZ);
    }

    public static final C2190641Ahf LIZIZ(C2194521Anv c2194521Anv) {
        if (c2194521Anv != null) {
            String str = c2194521Anv.LJIIJJI;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = c2194521Anv.LJIIL;
            if (str3 != null) {
                str2 = str3;
            }
            return new C2190641Ahf(new C2190651Ahg(str, str2, c2194521Anv.getOriginMusicId(), NetMediaType.UGC_CLIP), c2194521Anv);
        }
        return null;
    }
}
