package X;

import Y.ACListenerS242S0200000_6;
import Y.ACListenerS535S0100000_6;
import android.content.Context;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0BTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292960BTn {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0178, code lost:
    
        if (X.C307120Bu7.LJIIIIZZ() != false) goto L115;
     */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r11, kotlin.jvm.functions.Function0 r12, X.C292970BTo r13, X.C292900BTh r14) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C292960BTn.LIZ(android.content.Context, kotlin.jvm.functions.Function0, X.0BTo, X.0BTh):void");
    }

    public static void LIZIZ(Context context, Integer num, int i, Function0 function0, C292900BTh c292900BTh) {
        if (c292900BTh != null) {
            c292900BTh.LIZLLL();
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 0);
        if (num == null) {
            builder.LIZ.LIZ = 4;
        } else {
            builder.LIZ.LIZ = 5;
            builder.LJI(num.intValue());
        }
        builder.LJFF(i);
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS535S0100000_6(c292900BTh, 55));
        builder.LIZIZ(0, R.string.__res_0x7f119d21, new ACListenerS242S0200000_6(function0, c292900BTh, 21));
        builder.LIZ.LJIIJ = false;
        builder.LJII();
    }
}
