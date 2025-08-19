package X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XtM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867210XtM {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.textCopyParams != null) {
            SearchTextCopyParams searchTextCopyParams = aweme.textCopyParams;
            Intrinsics.checkNotNull(searchTextCopyParams);
            if (Intrinsics.areEqual(searchTextCopyParams.getHasTextCopy(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(final DmtTextView view, final int i) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Object parent = view.getParent();
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.04A1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    view.setEnabled(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                    rect.top -= i;
                    rect.bottom += i;
                    rect.left -= i;
                    rect.right += i;
                    TouchDelegate touchDelegate = new TouchDelegate(rect, view);
                    if (view.getParent() instanceof View) {
                        Object parent2 = view.getParent();
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                        ((View) parent2).setTouchDelegate(touchDelegate);
                    }
                }
            });
        }
    }
}
