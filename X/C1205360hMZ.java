package X;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.BottomAnimatorOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hMZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205360hMZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    public static void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    public static void LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (BottomAnimatorOpt.LIZ()) {
            LIZIZ(0, 0, view);
        } else {
            LIZIZ(0, 0, view);
        }
    }

    public static void LIZ(Activity activity, View view) {
        if (activity != null && view != null) {
            try {
                Object systemService = activity.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
                C1181120gjT.LIZJ("SearchAiLog", "hideIme", null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.ut.ViewUtils", "hiime1", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("ViewUtils", "hideIme error", e);
            }
        }
    }

    public static void LIZIZ(final int i, final int i2, final View view) {
        if (i2 >= 5) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realShowIme count ");
            sb.append(i2);
            sb.append(" not show");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1181120gjT.LIZJ("SearchAiLog", msg, null);
            return;
        }
        Object systemService = view.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        final InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (!inputMethodManager.showSoftInput(view, i)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("realShowIme count ");
            sb2.append(i2);
            sb2.append(" hasShow = ");
            sb2.append(inputMethodManager.showSoftInput(view, i));
            String msg2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(msg2, "msg");
            C1181120gjT.LIZJ("SearchAiLog", msg2, null);
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0hMa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    inputMethodManager.showSoftInput(view, i);
                    if (!inputMethodManager.showSoftInput(view, i)) {
                        C1205360hMZ.LIZIZ(i, i2 + 1, view);
                    }
                }
            }, 100L);
            return;
        }
        C1181120gjT.LIZJ("SearchAiLog", "has showSoftInput", null);
    }
}
