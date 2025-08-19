package X;

import android.app.Dialog;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.view.TouchWatcherDmtEditText;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758960Tj9 {
    public static final Object LIZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<this>");
        try {
            dialog.dismiss();
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            return unit;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.ViewExtKt", "dissaf1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
    }

    public static final View LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                View viewLIZIZ = LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (viewLIZIZ != null) {
                    return viewLIZIZ;
                }
            }
            return null;
        }
        if (view.isFocused()) {
            return view;
        }
        return null;
    }

    public static final String LIZJ(TouchWatcherDmtEditText touchWatcherDmtEditText) {
        Intrinsics.checkNotNullParameter(touchWatcherDmtEditText, "<this>");
        Editable text = touchWatcherDmtEditText.getText();
        if (text == null) {
            return null;
        }
        String string = text.toString();
        int length = string.length();
        int i = 0;
        while (i < length && Intrinsics.compare((int) string.charAt(i), 32) <= 0) {
            i++;
        }
        int i2 = length;
        while (i2 > i) {
            int i3 = i2 - 1;
            if (Intrinsics.compare((int) string.charAt(i3), 32) > 0) {
                break;
            }
            i2 = i3;
        }
        if (i < i2) {
            int i4 = i2 + 1;
            if (i4 < length) {
                text.delete(i4, length);
            }
            text.delete(0, i);
        } else {
            touchWatcherDmtEditText.setText("");
        }
        Editable text2 = touchWatcherDmtEditText.getText();
        if (text2 == null) {
            return null;
        }
        return text2.toString();
    }
}
