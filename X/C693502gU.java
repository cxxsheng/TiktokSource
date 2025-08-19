package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02gU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C693502gU {
    public static final void LIZ(String tips, Function0 block) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.saf16", "fac3saf2ru", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tips: ");
            sb.append(tips);
            sb.append(", safetyRun error: ");
            sb.append(stackTraceString);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            if (SpringFacialSettings.LIZ().getEnableErrorMob()) {
                C1866710yZG.LJFF("im_facial_guess", MapsKt__MapsKt.mutableMapOf(new Pair("error_stack", stackTraceString)));
            }
        }
    }
}
