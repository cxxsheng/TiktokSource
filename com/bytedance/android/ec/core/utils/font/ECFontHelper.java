package com.bytedance.android.ec.core.utils.font;

import X.InterfaceC1212040hXL;
import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ECFontHelper {
    public static final ECFontHelper LIZ = new ECFontHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(11));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(10));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(12));
    public static boolean LJ;

    public final void LIZ() {
        try {
            getClass();
            LIZIZ("DouyinNumberABC", 600, false);
            getClass();
            LIZIZ("DouyinNumberABC", LivePhotoEditExperiments.DEFAULT, false);
            getClass();
            LIZIZ("DouyinNumberABC", 400, false);
            ECLogService.INSTANCE.tag("ECFontHelper").i("ECFontHelper#doPreload method execution end");
            LJ = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.fon.ecf14", "dopre", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(boolean z) {
        if (LJ) {
            return;
        }
        if (z) {
            Object value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Executor) value).execute(new Runnable() { // from class: X.1ETw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECFontHelper.LIZ.LIZ();
                }
            });
            return;
        }
        LIZ();
    }

    public static Typeface LIZIZ(String fontFamily, int i, boolean z) {
        InterfaceC1212040hXL interfaceC1212040hXL;
        Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
        Context context = (Context) LIZJ.getValue();
        if (context == null || (interfaceC1212040hXL = (InterfaceC1212040hXL) ((ConcurrentHashMap) LIZLLL.getValue()).get(fontFamily)) == null) {
            return null;
        }
        return interfaceC1212040hXL.LIZ(i, context);
    }
}
