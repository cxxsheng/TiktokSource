package com.bytedance.android.btm.impl.page.unknown;

import X.C1F0Y;
import X.C2302881EyJ;
import X.C2303881Ezv;
import X.C438700H2b;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.page.lifecycle.IBtmUnknownPageCallback;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes47.dex */
public final class UnknownActivityLifecycleCallback implements Application.ActivityLifecycleCallbacks {
    public static final UnknownActivityLifecycleCallback b = new UnknownActivityLifecycleCallback();
    public static final Set<IBtmUnknownPageCallback> a = new LinkedHashSet();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public static boolean LIZ(Activity activity) {
        return BtmHostDependManager.INSTANCE.getUnknownWhiteSet().contains(activity.getClass().getName());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIL() == 1 && !LIZ(activity)) {
            if (!Intrinsics.areEqual(((LinkedHashMap) BtmPageRecorder.LJIIZILJ).get(new C438700H2b(activity)), Boolean.TRUE)) {
                UnknownPageInfo unknownPageInfoLIZJ = C2302881EyJ.LIZJ(activity);
                Iterator<IBtmUnknownPageCallback> it = a.iterator();
                while (it.hasNext()) {
                    it.next().onUnknownPageDestroyed(unknownPageInfoLIZJ);
                }
            }
            C2302881EyJ.LIZ.remove(activity);
            BtmPageRecorder.LJIIZILJ.remove(new C438700H2b(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJIL() == 1 && !LIZ(activity)) {
            if (Intrinsics.areEqual(((LinkedHashMap) BtmPageRecorder.LJIIZILJ).get(new C438700H2b(activity)), Boolean.TRUE)) {
                return;
            }
            UnknownPageInfo unknownPageInfoLIZJ = C2302881EyJ.LIZJ(activity);
            ALogger.INSTANCE.btmUnknown("UnknownActivity_Paused", false, new ALambdaS872S0100000_41(unknownPageInfoLIZJ, 3));
            UnionBufferQueue.LIZIZ(unknownPageInfoLIZJ, unknownPageInfoLIZJ.getBufferBtm());
            if (btmSetting.LIZIZ().LIZIZ().LJJJJIZL() == 1) {
                String str = BufferQueue.LIZ;
                BufferQueue.LJIIJ(unknownPageInfoLIZJ.getBufferBtm());
            }
            Iterator<IBtmUnknownPageCallback> it = a.iterator();
            while (it.hasNext()) {
                it.next().onUnknownPagePause(unknownPageInfoLIZJ);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
        PageInfo pageInfo;
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJIL() == 1 && !LIZ(activity)) {
            if (Intrinsics.areEqual(((LinkedHashMap) BtmPageRecorder.LJIIZILJ).get(new C438700H2b(activity)), Boolean.TRUE)) {
                return;
            }
            UnknownPageInfo unknownPageInfoLIZ = C2302881EyJ.LIZ(activity);
            C2303881Ezv c2303881Ezv = BtmPageLifecycleCallbackV2.LJII;
            if (c2303881Ezv != null) {
                pageInfo = c2303881Ezv.LIZIZ;
            } else {
                pageInfo = null;
            }
            ALogger.INSTANCE.btmUnknown("UnknownActivity_PostResumed", false, new ALambdaS566S0200000_41(unknownPageInfoLIZ, c2303881Ezv, 2));
            if (pageInfo != null && !c2303881Ezv.LIZLLL) {
                if (unknownPageInfoLIZ.getUnionStep() > pageInfo.getUnionStep() && (btmSetting.LIZIZ().LIZIZ().LJJJJI() & 1) != 0) {
                    PageShowLog.LIZLLL.getClass();
                    PageShowLog.LJIIIZ(pageInfo, false, null, null);
                    pageInfo.resetDataAfterPageShow();
                    c2303881Ezv.LIZLLL = true;
                } else if (unknownPageInfoLIZ.getUnionStep() < pageInfo.getUnionStep() && (btmSetting.LIZIZ().LIZIZ().LJJJJI() & 2) != 0) {
                    PageShowLog.LIZLLL.getClass();
                    PageShowLog.LJIIIZ(pageInfo, true, null, null);
                    pageInfo.resetDataAfterPageShow();
                    c2303881Ezv.LIZLLL = true;
                }
            }
            if (btmSetting.LIZIZ().LIZIZ().LJJJJJ() == 1) {
                String str = BufferQueue.LIZ;
                BufferQueue.LJIIJ(unknownPageInfoLIZ.getBufferBtm());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIL() == 1 && !LIZ(activity)) {
            Serializable serializable = null;
            if (bundle != null) {
                serializable = bundle.getSerializable("unknown_page_info");
            }
            if ((serializable instanceof UnknownPageInfo) && serializable != null) {
                Map<Object, UnknownPageInfo> unknownMap = C2302881EyJ.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(unknownMap, "unknownMap");
                unknownMap.put(activity, serializable);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIL() == 1 && !LIZ(activity)) {
            if (Intrinsics.areEqual(((LinkedHashMap) BtmPageRecorder.LJIIZILJ).get(new C438700H2b(activity)), Boolean.TRUE)) {
                return;
            }
            bundle.putSerializable("unknown_page_info", C2302881EyJ.LIZJ(activity));
        }
    }

    public static void LIZIZ(View view, String str) {
        Activity activityLIZIZ;
        View viewPeekDecorView;
        ALogger.INSTANCE.btmUnknown("UnknownActivity_onSchemaLoadSucceed", false, new ALambdaS105S1000000_7(str, 32));
        if (str.length() != 0 && BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJIIJIL() == 1 && (activityLIZIZ = C1F0Y.LIZIZ(view)) != null && (viewPeekDecorView = activityLIZIZ.getWindow().peekDecorView()) != null) {
            viewPeekDecorView.setTag(R.id.cdf, str);
            UnknownPageInfo unknownPageInfoLIZJ = C2302881EyJ.LIZJ(activityLIZIZ);
            String strSubstring = str.substring(0, RangesKt___RangesKt.coerceAtMost(100, str.length() - 1));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            unknownPageInfoLIZJ.setSchema(strSubstring);
        }
    }
}
