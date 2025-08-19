package X;

import Y.ACListenerS545S0100000_18;
import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.CheckTitleSensitivityResult;
import com.ss.android.ugc.aweme.shortvideo.PostPrompts;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDialogType;
import com.ss.android.ugc.aweme.shortvideo.publish.TitleSensitivityChecker;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TKF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKF {
    public static final C0TKF LIZ = new C0TKF();
    public static PublishDialogType LIZIZ;

    public static void LIZ(Context context, TitleSensitivityChecker titleSensitivityChecker, Function0 clickPostAnyway, Function0 clickCancel) {
        PostPrompts postPrompts;
        String goBack;
        PostPrompts postPrompts2;
        String text;
        PostPrompts postPrompts3;
        String postAnyway;
        String text2;
        String dialogTitle;
        String postAnyway2;
        String dialogTitle2;
        PostPrompts postPrompts4;
        Intrinsics.checkNotNullParameter(titleSensitivityChecker, "titleSensitivityChecker");
        Intrinsics.checkNotNullParameter(clickPostAnyway, "clickPostAnyway");
        Intrinsics.checkNotNullParameter(clickCancel, "clickCancel");
        if (context != null && LIZIZ != PublishDialogType.PRIVACY_DIALOG && LIZIZ != PublishDialogType.POST_FREQUENCY_LIMIT_DIALOG && Intrinsics.areEqual(titleSensitivityChecker.LIZ, Boolean.TRUE)) {
            CheckTitleSensitivityResult checkTitleSensitivityResult = titleSensitivityChecker.LIZIZ;
            String goBack2 = null;
            if (checkTitleSensitivityResult != null && checkTitleSensitivityResult.getPostPrompts() != null && (postPrompts = checkTitleSensitivityResult.getPostPrompts()) != null && (goBack = postPrompts.getGoBack()) != null && goBack.length() != 0 && (postPrompts2 = checkTitleSensitivityResult.getPostPrompts()) != null && (text = postPrompts2.getText()) != null && text.length() != 0 && (postPrompts3 = checkTitleSensitivityResult.getPostPrompts()) != null && (postAnyway = postPrompts3.getPostAnyway()) != null && postAnyway.length() != 0) {
                CheckTitleSensitivityResult checkTitleSensitivityResult2 = titleSensitivityChecker.LIZIZ;
                if (checkTitleSensitivityResult2 != null) {
                    C1DRD c1drd = new C1DRD();
                    PostPrompts postPrompts5 = checkTitleSensitivityResult2.getPostPrompts();
                    if (postPrompts5 != null) {
                        text2 = postPrompts5.getText();
                    } else {
                        text2 = null;
                    }
                    c1drd.LIZ.LIZ = text2;
                    PostPrompts postPrompts6 = checkTitleSensitivityResult2.getPostPrompts();
                    if (postPrompts6 != null && (dialogTitle2 = postPrompts6.getDialogTitle()) != null && dialogTitle2.length() != 0 && (postPrompts4 = checkTitleSensitivityResult2.getPostPrompts()) != null) {
                        dialogTitle = postPrompts4.getDialogTitle();
                    } else {
                        dialogTitle = null;
                    }
                    c1drd.LIZ.LIZIZ = dialogTitle;
                    PostPrompts postPrompts7 = checkTitleSensitivityResult2.getPostPrompts();
                    if (postPrompts7 != null) {
                        postAnyway2 = postPrompts7.getPostAnyway();
                    } else {
                        postAnyway2 = null;
                    }
                    c1drd.LIZIZ(postAnyway2, new ACListenerS545S0100000_18(clickPostAnyway, 5));
                    PostPrompts postPrompts8 = checkTitleSensitivityResult2.getPostPrompts();
                    if (postPrompts8 != null) {
                        goBack2 = postPrompts8.getGoBack();
                    }
                    c1drd.LIZ(goBack2, new ACListenerS545S0100000_18(clickCancel, 6));
                    C2260271DSc c2260271DSc = c1drd.LIZ;
                    c2260271DSc.LJIILL = true;
                    c2260271DSc.LJIILLIIL = false;
                    CreativeStyleDialogFactory.LIZ(context, 1803, c1drd).show();
                }
                LIZIZ = PublishDialogType.SENSITIVE_TITLE_DIALOG;
            }
        }
    }
}
