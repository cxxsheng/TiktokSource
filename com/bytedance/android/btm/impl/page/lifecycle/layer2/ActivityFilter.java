package com.bytedance.android.btm.impl.page.lifecycle.layer2;

import android.app.Activity;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS215S1100000_39;

/* loaded from: classes47.dex */
public final class ActivityFilter extends BaseFilter<Activity> {
    public static final String LJII;
    public static final String LJIIIIZZ;
    public static final String LJIIIZ;
    public static final ActivityFilter LJIIJ = new ActivityFilter();

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityFilter_");
        sb.append("onCreated");
        LJII = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ActivityFilter_");
        sb2.append("buildPageTree");
        LJIIIIZZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ActivityFilter_");
        sb3.append("isResumeFiltered");
        LJIIIZ = StringBuilderCache.release(sb3);
    }

    @Override // com.bytedance.android.btm.impl.page.lifecycle.layer2.BaseFilter
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final ResumeFilterReason LIZIZ(Activity activity, ResumeFuncOrigin resumeFuncOrigin) {
        BtmPageLifecycle.State nativeState;
        String name = activity.getClass().getName();
        ALogger aLogger = ALogger.INSTANCE;
        String str = LJIIIZ;
        aLogger.btmLayer2(str, false, new ALambdaS215S1100000_39(name, resumeFuncOrigin, 1));
        ResumeFilterReason resumeFilterReasonLIZIZ = super.LIZIZ(activity, resumeFuncOrigin);
        if (resumeFilterReasonLIZIZ != null) {
            aLogger.btmLayer2(str, false, new ALambdaS215S1100000_39(name, resumeFilterReasonLIZIZ, 2));
            return resumeFilterReasonLIZIZ;
        }
        String str2 = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(activity);
        if (pageInfoStackLJIIIIZZ != null) {
            nativeState = pageInfoStackLJIIIIZZ.getNativeState();
        } else {
            nativeState = null;
        }
        if (nativeState == BtmPageLifecycle.State.RESUMED) {
            return null;
        }
        aLogger.btmLayer2(str, false, new ALambdaS132S1000000_39(name, 3));
        return ResumeFilterReason.NativeStateError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015c  */
    /* JADX WARN: Type inference failed for: r0v54, types: [T, com.bytedance.android.btm.impl.page.model.PageInfoStack] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, com.bytedance.android.btm.impl.page.model.PageInfoStack] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(android.app.Activity r19, final android.os.Bundle r20, com.bytedance.android.btm.api.PageProp r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.page.lifecycle.layer2.ActivityFilter.LJII(android.app.Activity, android.os.Bundle, com.bytedance.android.btm.api.PageProp):void");
    }
}
