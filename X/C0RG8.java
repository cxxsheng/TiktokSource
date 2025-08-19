package X;

import android.app.Application;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS4S4100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RG8, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RG8 {
    public static final /* synthetic */ int LIZ = 0;

    public static C0GU1 LIZ(ShortVideoContext shortVideoContext, Function1 function1) {
        String str;
        String str2;
        String shootWay;
        String str3 = null;
        if (shortVideoContext != null) {
            str = shortVideoContext.N5;
            str2 = shortVideoContext.m5;
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            }
            str3 = shortVideoContext.F;
            return LIZIZ(str, str2, shootWay, str3, function1);
        }
        str = null;
        str2 = null;
        shootWay = null;
        if (shortVideoContext != null) {
            str3 = shortVideoContext.F;
        }
        return LIZIZ(str, str2, shootWay, str3, function1);
    }

    public static C0GU1 LIZIZ(String str, String str2, String str3, String str4, Function1 function1) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        return EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, new ALambdaS4S4100000_50(str, str2, str3, str4, (String) function1, (Function1<? super HashMap<String, String>, Unit>) 2));
    }
}
