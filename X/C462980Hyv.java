package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Arrays;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Hyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462980Hyv {
    public final JSONObject LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public final int LJIJJLI;
    public final boolean LJIL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IconWidgetUIConfig:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C462980Hyv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C462980Hyv) obj).LIZ}, new Object[]{this.LIZ});
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C462980Hyv(org.json.JSONObject r15) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C462980Hyv.<init>(org.json.JSONObject):void");
    }

    public final int LIZ(Context context, String str, JSONObject jSONObject) {
        float fFloatValue;
        Object originValue = jSONObject.opt(str);
        if (originValue instanceof String) {
            int iLIZ = C445160HQx.LIZ(context, (String) originValue);
            String str2 = this.LIZIZ;
            String str3 = String.format("[getValue-RsUtils] %s-%s:%s", Arrays.copyOf(new Object[]{str, originValue, Integer.valueOf(iLIZ)}, 3));
            Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
            C463080Hz5.LIZ(str2, str3);
            return iLIZ;
        }
        try {
            if (originValue instanceof Integer) {
                fFloatValue = ((Number) originValue).intValue();
            } else if (originValue instanceof Double) {
                fFloatValue = (float) ((Number) originValue).doubleValue();
            } else if (originValue instanceof Long) {
                fFloatValue = ((Number) originValue).longValue();
            } else if (originValue instanceof Float) {
                Intrinsics.checkNotNullExpressionValue(originValue, "originValue");
                fFloatValue = ((Number) originValue).floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            int iLIZ2 = C463010Hyy.LIZ(context, fFloatValue);
            String str4 = this.LIZIZ;
            String str5 = String.format("[getValue-DpUtils] %s:%s", Arrays.copyOf(new Object[]{str, Integer.valueOf(iLIZ2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str5, "format(format, *args)");
            C463080Hz5.LIZ(str4, str5);
            return iLIZ2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.w.mo.IconWidgetUIConfig", "getPxValueFromDpOrResDimension", "java/lang/Throwable", ProfileManager.VERSION);
            String str6 = this.LIZIZ;
            String str7 = String.format("[getValue-DpUtils]error when parse %s:", Arrays.copyOf(new Object[]{originValue, th.getLocalizedMessage()}, 2));
            Intrinsics.checkNotNullExpressionValue(str7, "format(format, *args)");
            C463080Hz5.LIZIZ(str6, str7);
            return 0;
        }
    }
}
