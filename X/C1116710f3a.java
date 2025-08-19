package X;

import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.example.ug.explore.api.widget.guide.picture.InquiryGuideDialog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116710f3a {
    public static void LIZ(Context context, C1116390f34 config) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        InquiryGuideDialog inquiryGuideDialog = new InquiryGuideDialog();
        inquiryGuideDialog.config = config;
        inquiryGuideDialog.listener = config.LJIIJ;
        C1117040f47 c1117040f47 = new C1117040f47(config.LIZ, "widget_inquiry_guide");
        c1117040f47.LIZJ = SystemClock.elapsedRealtime();
        inquiryGuideDialog.monitorModel = c1117040f47;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            try {
                if (!supportFragmentManager.isStateSaved()) {
                    inquiryGuideDialog.show(supportFragmentManager, "InquiryGuideDialog");
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        c1117040f47.LIZIZ("not_fragmentActivity");
    }
}
