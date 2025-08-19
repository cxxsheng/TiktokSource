package X;

import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324911Fsk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;

    public final void LIZ(Function2<? super String, Object, Unit> interator) {
        Intrinsics.checkNotNullParameter(interator, "interator");
        String str = this.LIZ;
        if (str != null) {
            interator.invoke("session_id", str);
        }
        String str2 = this.LJFF;
        if (str2 != null) {
            interator.invoke("message_id", str2);
        }
        String str3 = this.LIZJ;
        if (str3 != null) {
            interator.invoke(PushMessageHelper.MESSAGE_TYPE, str3);
        }
        String str4 = this.LJ;
        if (str4 != null) {
            interator.invoke("search_result_type", str4);
        }
        String str5 = this.LIZLLL;
        if (str5 != null) {
            interator.invoke("search_result_form", str5);
        }
        String str6 = this.LJI;
        if (str6 != null) {
            interator.invoke("strategy_type", str6);
        }
        String str7 = this.LJII;
        if (str7 != null) {
            interator.invoke("raw_query", str7);
        }
        String str8 = this.LJIIIIZZ;
        if (str8 != null) {
            interator.invoke("query_text", str8);
        }
        String str9 = this.LJIIIZ;
        if (str9 != null) {
            interator.invoke("query_type", str9);
        }
        String str10 = this.LJIIJ;
        if (str10 != null) {
            interator.invoke("query_text_id", str10);
        }
    }

    public C2324911Fsk(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = str11;
        this.LJIIJJI = str12;
        this.LJIIL = str13;
    }
}
