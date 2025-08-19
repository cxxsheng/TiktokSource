package com.bytedance.android.btm.impl.page.lifecycle.layer2;

import android.app.Dialog;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS215S1100000_39;

/* loaded from: classes47.dex */
public final class DialogFilter extends BaseFilter<Dialog> {
    public static final String LJII;
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final DialogFilter LJIIJ = new DialogFilter();

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogFilter_");
        sb.append("onCreated");
        LJII = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DialogFilter_");
        sb2.append("buildPageTree");
        LJIIIIZZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DialogFilter_");
        sb3.append("isResumeFiltered");
        LJIIIZ = StringBuilderCache.release(sb3);
    }

    @Override // com.bytedance.android.btm.impl.page.lifecycle.layer2.BaseFilter
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final ResumeFilterReason LIZIZ(Dialog dialog, ResumeFuncOrigin resumeFuncOrigin) {
        String name = dialog.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        String str = LJIIIZ;
        aLogger.btmLayer2(str, false, new ALambdaS215S1100000_39(name, resumeFuncOrigin, 8));
        ResumeFilterReason resumeFilterReasonLIZIZ = super.LIZIZ(dialog, resumeFuncOrigin);
        if (resumeFilterReasonLIZIZ != null) {
            aLogger.btmLayer2(str, false, new ALambdaS105S1000000_7(name, 20));
            return resumeFilterReasonLIZIZ;
        }
        if (dialog.isShowing()) {
            return null;
        }
        aLogger.btmLayer2(str, false, new ALambdaS105S1000000_7(name, 21));
        return ResumeFilterReason.DialogNotShowing;
    }
}
