package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.utils.SCLauncherUtilKt;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetrySingleEditReopen;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ttn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765560Ttn {
    public static WeakReference<InterfaceC2273981Dsn> LIZ;

    public static SCreationPageTag LIZ() {
        InterfaceC2273981Dsn interfaceC2273981Dsn;
        AbstractC2274071Dsw abstractC2274071DswLLZLL;
        WeakReference<InterfaceC2273981Dsn> weakReference = LIZ;
        if (weakReference != null && (interfaceC2273981Dsn = weakReference.get()) != null && (abstractC2274071DswLLZLL = interfaceC2273981Dsn.LLZLL()) != null) {
            return abstractC2274071DswLLZLL.LLJJJ();
        }
        return null;
    }

    @Deprecated(message = "不建议使用", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.shortvideo.navigation.CameraClientNavigator.openRecordPage", imports = {}))
    @JvmStatic
    public static final void LIZJ(Context context, Bundle bundle, Integer num, InterfaceC2276261DwT interfaceC2276261DwT) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_creation launchVideoRecord args: ");
        sb.append(bundle);
        ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
        LJ(interfaceC2276261DwT, context, bundle, SCreationPageTag.RECORD, num);
    }

    public static void LIZIZ(Context context, Bundle bundle, Integer num, int i) {
        if ((i & 4) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        C1898460zOT c1898460zOT = C1898460zOT.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("single_creation launchPublishPage args: ");
        sb.append(bundle);
        ToolsLogUtil.i(c1898460zOT, StringBuilderCache.release(sb));
        LJ(null, context, bundle, SCreationPageTag.PUBLISH, num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(InterfaceC2276261DwT interfaceC2276261DwT, Context context, Bundle bundle, SCreationPageTag sceneTag, final Integer num) {
        C2268861DkX c2268861DkX;
        final String str = null;
        if (interfaceC2276261DwT != null) {
            c2268861DkX = new C2268861DkX();
            c2268861DkX.LIZIZ = interfaceC2276261DwT;
        } else {
            c2268861DkX = null;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        final Activity activityLIZ = C421590GYg.LIZ(context);
        if (((Number) AIGCRetrySingleEditReopen.LIZ.getValue()).intValue() == 1 && activityLIZ != 0 && activityLIZ.isFinishing()) {
            SCLauncherUtilKt.LIZJ(context, sceneTag, bundle, num, null);
            return;
        }
        if ((activityLIZ instanceof InterfaceC2273981Dsn) && ((C0R65) activityLIZ).LJJJJZI()) {
            if (num != null) {
                if (c2268861DkX == null) {
                    c2268861DkX = new C2268861DkX();
                }
                Lazy lazy = SCreationConfig.LIZ;
                if (((Number) SCreationConfig.LJIIL.getValue()).floatValue() > 0.0f) {
                    AbstractC2274071Dsw abstractC2274071DswLLZLL = ((InterfaceC2273981Dsn) activityLIZ).LLZLL();
                    if (abstractC2274071DswLLZLL != null) {
                        str = abstractC2274071DswLLZLL.c;
                    }
                    c2268861DkX.LIZIZ = new InterfaceC2276261DwT() { // from class: X.0Tto
                        @Override // X.InterfaceC2276261DwT
                        public final void onResult(Object obj) {
                            SCLauncherUtilKt.LIZ((InterfaceC2273981Dsn) activityLIZ, str, obj, num.intValue());
                        }
                    };
                } else {
                    c2268861DkX.LIZIZ = new InterfaceC2276261DwT() { // from class: X.0Ttp
                        @Override // X.InterfaceC2276261DwT
                        public final void onResult(Object obj) {
                            SCLauncherUtilKt.LIZ((InterfaceC2273981Dsn) activityLIZ, null, obj, num.intValue());
                        }
                    };
                }
                SCLauncherUtilKt.LIZIZ((InterfaceC2273981Dsn) activityLIZ, sceneTag, bundle, c2268861DkX);
                return;
            }
            SCLauncherUtilKt.LIZIZ((InterfaceC2273981Dsn) activityLIZ, sceneTag, bundle, c2268861DkX);
            return;
        }
        SCLauncherUtilKt.LIZJ(context, sceneTag, bundle, num, null);
    }
}
