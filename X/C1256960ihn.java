package X;

import Y.ARunnableS48S1100000_27;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.experiment.XTTTokenPreInitExperiment;
import com.ss.android.ugc.aweme.app.application.task.TokenSdkPreInitTask;
import com.ss.android.ugc.aweme.app.launch.AppInitProvider;
import com.ss.android.ugc.aweme.legoImp.task.NoABTask;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.TTNetWrapTask;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ihn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256960ihn {
    @JvmStatic
    public static void LIZ(Context application, Context context) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(context, "context");
        if (AppInitProvider.hasRun.compareAndSet(false, true) && !PreinstallUtils.LIZIZ(application)) {
            new NoABTask().run(application);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(CommonConstants.LIZIZ);
            sb.append("/aweme/v2/feed/");
            ThreadPoolHelper.getIOExecutor().execute(new ARunnableS48S1100000_27(StringBuilderCache.release(sb), context, 1));
            if (C1256970iho.LIZ) {
                if (((Number) XTTTokenPreInitExperiment.LIZIZ.getValue()).intValue() > 0) {
                    new TokenSdkPreInitTask().run(application);
                }
                new TTNetWrapTask().run(application);
            }
        }
    }
}
