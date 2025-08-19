package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.bytedance.android.livesdk.preinflate.LiveNitaViewInfo;
import com.bytedance.android.livesdk.utils.LiveInflateUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0798, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0798 implements AsyncLayoutInflater.OnInflateFinishedListener {
    public static final AnonymousClass0798 LIZ = new AnonymousClass0798();
    public static View LIZIZ;
    public static AsyncLayoutInflater LIZJ;
    public static boolean LIZLLL;

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onCancel(int i) {
        LIZLLL = false;
    }

    public static View LIZ(Context context, ViewGroup viewGroup) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LiveNitaViewInfo liveNitaViewInfo = LiveNitaViewInfo.TTLIVE_FRAGMENT_PORTRAIT_INTERACTION;
        Activity activityLIZ = C1295704vQ.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type android.app.Activity");
        View viewLIZIZ = LiveInflateUtil.LIZIZ("AudiencePortraitInteractionFragment", liveNitaViewInfo, activityLIZ, viewGroup);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create view, use time: ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        return viewLIZIZ;
    }

    public static void LIZIZ(Context context, ViewGroup viewGroup) throws InterruptedException {
        if (LIZLLL) {
            return;
        }
        C284470Ayg.LJI("start async inflate interaction view");
        if (LIZJ == null) {
            LIZJ = new AsyncLayoutInflater(context);
        }
        AsyncLayoutInflater asyncLayoutInflater = LIZJ;
        if (asyncLayoutInflater != null) {
            LIZLLL = true;
            asyncLayoutInflater.LIZ(R.layout.__res_0x7f0d3bdc, viewGroup, LIZ);
        }
    }

    public static View LIZJ(Context context, ViewGroup container) throws InterruptedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        if (C284470Ayg.LIZIZ()) {
            View view = LIZIZ;
            if (view != null) {
                Intrinsics.checkNotNull(view);
                LIZIZ = null;
                LIZIZ(context, container);
                C284470Ayg.LJI("used preload view");
                return view;
            }
            LIZIZ(context, container);
            return LIZ(context, container);
        }
        return LIZ(context, container);
    }

    @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
    public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZLLL = false;
        LIZIZ = view;
        C284470Ayg.LJI("async inflate interaction view success");
    }
}
