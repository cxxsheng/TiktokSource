package X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.format.utils.FormatQuerySourceSettings;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711360uWh {
    public static final C1711360uWh LIZ = new C1711360uWh();

    public static String LIZIZ(String str) {
        try {
            JSONObject jSONObject = new JSONObject(FormatQuerySourceSettings.getValue());
            if (str == null) {
                str = "";
            }
            return JSONObjectProtectorUtils.getString(jSONObject, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.ut.for39", "getQuerySource", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|(1:4)(1:10)|5|(1:7)(1:9)|8|(3:103|11|12)|(1:106)|(12:14|(1:16)|17|(1:19)|20|(1:22)|23|107|24|(1:26)|104|27)(4:30|(4:32|(1:34)(1:38)|35|(4:37|39|101|88)(2:40|(1:86)(4:44|(1:46)(1:56)|47|(0)(4:49|(1:51)(1:55)|52|(13:54|(1:58)|59|(1:61)|62|(2:64|(1:66))|99|67|(1:69)|70|(3:72|(1:111)(4:74|(1:78)|79|110)|80)|109|81)(0)))))(0)|97|98)|87|101|88|97|98|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1707750uQs LIZLLL(X.C1711350uWg r17) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1711360uWh.LIZLLL(X.0uWg):X.0uQs");
    }

    public static boolean LIZJ(String str, String str2) {
        if (str == null || str.length() == 0) {
            return false;
        }
        LIZ.getClass();
        String strLIZIZ = LIZIZ(str2);
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            return true;
        }
        return false;
    }

    public static DmtTextView LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060c3e));
        dmtTextView.setText(i);
        return dmtTextView;
    }
}
