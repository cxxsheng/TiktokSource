package X;

import android.os.Build;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818350Vwk {
    public static int LIZ() {
        return KeyboardUtils.getKeyBoardHeightInPx();
    }

    public static String LIZIZ() {
        InputMethodSubtype currentInputMethodSubtype;
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
            if (inputMethodManager != null && (currentInputMethodSubtype = inputMethodManager.getCurrentInputMethodSubtype()) != null) {
                String mode = currentInputMethodSubtype.getMode();
                if (mode != null) {
                    return mode;
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mli", "glaskeymod1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZJ() {
        String languageTag;
        boolean z;
        InputMethodSubtype currentInputMethodSubtype;
        InputMethodSubtype currentInputMethodSubtype2;
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
            String locale = null;
            if (Build.VERSION.SDK_INT >= 24 && inputMethodManager != null && (currentInputMethodSubtype2 = inputMethodManager.getCurrentInputMethodSubtype()) != null) {
                languageTag = currentInputMethodSubtype2.getLanguageTag();
            } else {
                languageTag = null;
            }
            if (languageTag != null && languageTag.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (inputMethodManager != null && (currentInputMethodSubtype = inputMethodManager.getCurrentInputMethodSubtype()) != null) {
                    locale = currentInputMethodSubtype.getLocale();
                }
                languageTag = locale;
            }
            if (languageTag == null) {
                return "";
            }
            return languageTag;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mli", "glaskeytag", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZLLL() {
        InputMethodManager inputMethodManager;
        try {
            Object systemService = AppContextManager.INSTANCE.getApplicationContext().getSystemService("input_method");
            if (systemService instanceof InputMethodManager) {
                inputMethodManager = (InputMethodManager) systemService;
            } else {
                inputMethodManager = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mli", "glaskeyty", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (inputMethodManager == null) {
            return "";
        }
        for (InputMethodInfo inputMethodInfo : inputMethodManager.getEnabledInputMethodList()) {
            int subtypeCount = inputMethodInfo.getSubtypeCount();
            for (int i = 0; i < subtypeCount; i++) {
                if (Intrinsics.areEqual(inputMethodInfo.getSubtypeAt(i), inputMethodManager.getCurrentInputMethodSubtype())) {
                    String id = inputMethodInfo.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    return id;
                }
            }
        }
        return "";
    }
}
