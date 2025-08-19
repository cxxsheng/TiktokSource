package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11PX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11PX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C19545211Sd downloadInfo, C11PW c11pw, Integer num) {
        long j;
        long j2;
        String str;
        long j3;
        int i;
        JSONObject jSONObject;
        long j4;
        long j5;
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        C19542011Qx c19542011Qx = downloadInfo.LJLJJLL;
        if (c11pw != null) {
            j = c11pw.LIZ;
            j2 = c11pw.LIZJ;
        } else {
            j = -1;
            j2 = -1;
        }
        String str2 = null;
        if (c11pw != null) {
            str = c11pw.LJ;
            j3 = c11pw.LJIIIZ;
            i = c11pw.LJIIJ;
            jSONObject = c11pw.LJIIJJI;
            str2 = c11pw.LJIIL;
        } else {
            str = null;
            j3 = -1;
            i = 0;
            jSONObject = null;
        }
        c19542011Qx.LIZ = new C11RP(j, j2, str, j3, i, jSONObject, str2);
        if (num != null) {
            downloadInfo.LJJZZIII = num.intValue();
        }
        C19542011Qx c19542011Qx2 = downloadInfo.LJLJJLL;
        if (c11pw != null) {
            j4 = c11pw.LIZJ;
        } else {
            j4 = -1;
        }
        c19542011Qx2.LIZIZ = j4;
        if (c11pw != null) {
            j5 = c11pw.LJIIIZ;
        } else {
            j5 = -1;
        }
        c19542011Qx2.LIZJ = j5;
        if (c11pw != null) {
            long j6 = c11pw.LJII;
            if (j6 > 0) {
                c19542011Qx2.LJIILIIL = j6;
            }
        }
    }
}
