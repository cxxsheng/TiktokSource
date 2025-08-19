package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0E3Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E3Z {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view, boolean z) {
        if (view == null) {
            return false;
        }
        boolean zIsAttachedToWindow = view.isAttachedToWindow();
        if (view.getParent() == null || !zIsAttachedToWindow || view.getVisibility() == 8 || !view.isShown()) {
            return false;
        }
        if (view.getWidth() != 0 && view.getHeight() != 0) {
            return view.getGlobalVisibleRect(new Rect());
        }
        if (z) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int width = view.getWidth() + i;
        int height = view.getHeight() + i2;
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        C362290E2e c362290E2eLIZ = C362280E2d.LIZ(context);
        int i3 = c362290E2eLIZ.LIZ;
        int i4 = c362290E2eLIZ.LIZIZ;
        if (width <= 0 || i >= i3 || height <= 0 || i2 >= i4) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(final View view, final InterfaceC362520E3b interfaceC362520E3b, final int i, final int i2, final Function0 function0) {
        if (interfaceC362520E3b.LIZ()) {
            return;
        }
        if (i > i2) {
            function0.invoke();
        } else if (view.isLayoutRequested()) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0E3a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0E3Z.LIZIZ(view, interfaceC362520E3b, i + 1, i2, function0);
                }
            });
        } else {
            function0.invoke();
        }
    }
}
