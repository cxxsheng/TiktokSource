package X;

import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168240gOh {
    public final Word LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final JSONObject LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final int LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final int LJIJ;

    public C1168240gOh(Word word, String type, String str, String str2, int i, JSONObject jSONObject, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, String str11, String str12, String str13, int i3, int i4) {
        String str14 = str9;
        String str15 = str8;
        String str16 = str6;
        int i5 = i3;
        String str17 = str13;
        String searchLogExtra = str11;
        int i6 = i2;
        String str18 = str10;
        String str19 = (i4 & 256) != 0 ? "" : str5;
        str16 = (i4 & 512) != 0 ? "" : str16;
        str15 = (i4 & 2048) != 0 ? "" : str15;
        str14 = (i4 & 4096) != 0 ? "" : str14;
        str18 = (i4 & 8192) != 0 ? "" : str18;
        i6 = (i4 & 16384) != 0 ? 0 : i6;
        searchLogExtra = (32768 & i4) != 0 ? "" : searchLogExtra;
        String passThroughParams = (65536 & i4) == 0 ? str12 : "";
        str17 = (131072 & i4) != 0 ? null : str17;
        i5 = (i4 & 262144) != 0 ? -1 : i5;
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(searchLogExtra, "searchLogExtra");
        Intrinsics.checkNotNullParameter(passThroughParams, "passThroughParams");
        this.LIZ = word;
        this.LIZIZ = type;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i;
        this.LJFF = jSONObject;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str19;
        this.LJIIIZ = str16;
        this.LJIIJ = str7;
        this.LJIIJJI = str15;
        this.LJIIL = str14;
        this.LJIILIIL = str18;
        this.LJIILJJIL = i6;
        this.LJIILL = searchLogExtra;
        this.LJIILLIIL = passThroughParams;
        this.LJIIZILJ = str17;
        this.LJIJ = i5;
    }
}
