package X;

import android.app.Activity;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0wFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777820wFt {
    public static final Long LIZ(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        Long lValueOf = null;
        if (StringsKt__StringsJVMKt.startsWith$default(color, "#", false, 2, null)) {
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(color, "#", "", false, 4, (Object) null);
            if (strReplace$default.length() != 8 && strReplace$default.length() != 6) {
                return null;
            }
            if (strReplace$default.length() == 6) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strReplace$default);
                sb.append("FF");
                strReplace$default = StringBuilderCache.release(sb);
            }
            try {
                CharsKt.checkRadix(16);
                long j = Long.parseLong(strReplace$default, 16);
                lValueOf = Long.valueOf(((j >> 8) & 16777215) | ((j << 24) & EnvExperiment.NORMAL_THREAD_COUNT_MASK));
                return lValueOf;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic5.css.CssRecipientKt", "calculateColor", "java/lang/Exception", ProfileManager.VERSION);
                return lValueOf;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.xe.pic5.css.CssRecipientKt", "calculateColor", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return lValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int LIZJ(LynxContext lynxContext) {
        Object systemService;
        WindowManager windowManager;
        Display defaultDisplay = null;
        if (lynxContext instanceof Activity) {
            windowManager = ((Activity) lynxContext).getWindowManager();
        } else if (lynxContext != 0 && (systemService = lynxContext.getSystemService("window")) != null) {
            windowManager = (WindowManager) systemService;
        } else {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        if (windowManager != null) {
            defaultDisplay = windowManager.getDefaultDisplay();
        }
        int i = 0;
        if (defaultDisplay == null) {
            return 0;
        }
        try {
            Point point = new Point();
            defaultDisplay.getSize(point);
            i = point.x;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic5.css.CssRecipientKt", "gscrwid1", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static final int LIZIZ(LynxContext lynxContext, String size) throws NumberFormatException {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(size, "size");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic5.css.CssRecipientKt", "calculateSize", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (StringsKt__StringsJVMKt.endsWith$default(size, "rpx", false, 2, null)) {
            try {
                f2 = (Float.parseFloat(StringsKt__StringsJVMKt.replace$default(size, "rpx", "", false, 4, (Object) null)) * LIZJ(lynxContext)) / 750;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.pic5.css.CssRecipientKt", "calculateSize", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            }
        } else {
            if (StringsKt__StringsJVMKt.endsWith$default(size, "px", false, 2, null)) {
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(size, "px", "", false, 4, (Object) null);
                Intrinsics.checkNotNull(lynxContext);
                if (lynxContext == null) {
                    f = 2.0f;
                } else {
                    f = lynxContext.getResources().getDisplayMetrics().density;
                }
                f2 = Float.parseFloat(strReplace$default) * f;
            }
            return 0;
        }
        return (int) f2;
    }
}
