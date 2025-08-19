package X;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283081EHv {
    public static View LIZ(View view) {
        if (view.getId() == R.id.sij) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                if (R.id.sij == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId()) {
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.ss.android.ugc.aweme.app.event.EventMapBuilder] */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static void LIZIZ(final View viewContainer, final DialogShowingManager dialogManager, final boolean z, final boolean z2, boolean z3, boolean z4, int i) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ?? r9 = z3;
        if ((i & 16) != 0) {
            r9 = 0;
        }
        if ((i & 32) != 0) {
            z4 = false;
        }
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(dialogManager, "dialogManager");
        String str2 = null;
        if (dialogManager.isOlderGuideShowing(true)) {
            if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                TimonTransmit.android_view_View_post(viewContainer, new Runnable() { // from class: X.1EHx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2283081EHv.LIZIZ(viewContainer, dialogManager, z, z2, false, false, 48);
                    }
                });
                return;
            }
            View rootView = viewContainer.getRootView();
            if (((rootView == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, android.R.id.content)) == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) == null) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id.sij)) == null) || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 8 || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.hasTransientState()) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: X.1EHw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
                    ViewTreeObserver viewTreeObserver;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    dialogManager.setOlderGuideShowing(false);
                    Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id.u_o);
                    if ((tag instanceof ViewTreeObserver.OnScrollChangedListener) && (onScrollChangedListener = (ViewTreeObserver.OnScrollChangedListener) tag) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, onScrollChangedListener);
                    }
                }
            };
            if (z) {
                runnable.run();
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().alpha(0.0f).setDuration(300L).withEndAction(runnable).start();
            }
            ?? NewBuilder = EventMapBuilder.newBuilder();
            if (z2) {
                str = "auto";
            } else {
                str = "manual";
            }
            NewBuilder.appendParamIfNotNull("type", str);
            NewBuilder.appendParam("is_highlight", r9);
            if (!z2) {
                if (z4) {
                    str2 = "scroll";
                } else if (r9 != 0) {
                    Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getTag(R.id._3p9_res_0x7f0ac0eb);
                    if (tag instanceof String) {
                        str2 = (String) tag;
                    }
                } else {
                    str2 = "others";
                }
                NewBuilder.appendParamIfNotNull("action", str2);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("guide_masking_end", NewBuilder.builder(), "com.ss.android.ugc.aweme.feed.older_guide.OlderGuidePanel", "com.ss.android.ugc.aweme.feed.older_guide.OlderGuidePanel$Companion", "trueDismiss$common_feed_release", "(Landroid/view/View;Lcom/ss/android/ugc/aweme/share/viewmodel/DialogShowingManager;ZZZZ)V", "0");
        }
    }
}
