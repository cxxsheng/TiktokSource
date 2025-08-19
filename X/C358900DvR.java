package X;

import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.render.SlcBasicTypesKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C358900DvR {
    public static final void LIZJ(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        C360400Dxr.LIZ.LIZLLL(new Runnable() { // from class: X.068Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputMethodManager inputMethodManager;
                Object systemService = view.getContext().getSystemService("input_method");
                if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                    inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        }, "hideSoftKeyBoard");
    }

    public static final Integer LIZ(Object obj) {
        try {
            if (obj instanceof Number) {
                return Integer.valueOf(((Number) obj).intValue());
            }
            if (!(obj instanceof String)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt((String) obj));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.ut.car17", "asint3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final RecyclerView LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        viewLIZIZ = null;
        if (view instanceof ViewGroup) {
            for (View viewLIZIZ : ViewKt.getChildren(view)) {
                if ((viewLIZIZ instanceof RecyclerView) || (viewLIZIZ = LIZIZ(viewLIZIZ)) != null) {
                    break;
                }
            }
        }
        return (RecyclerView) viewLIZIZ;
    }

    public static final void LIZLLL(TextView textView, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 400;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setTypeface(Typeface.create(textView.getTypeface(), iIntValue, textView.getTypeface().isItalic()));
        } else if (SlcBasicTypesKt.isFontBold(Integer.valueOf(iIntValue))) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null, 0);
        }
    }
}
