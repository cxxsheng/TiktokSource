package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHighlightMaskBitmap;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0bwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997040bwZ {
    public static boolean LIZ;
    public static InterfaceC997110bwg LIZIZ;
    public static ViewOnLayoutChangeListenerC997070bwc LIZJ;
    public static WeakReference<View> LIZLLL;
    public static NearbyPageType LJ;
    public static RunnableC997100bwf LJFF;
    public static Rect LJI;

    public static ViewGroup LIZ(Context context) {
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return null;
        }
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
    }

    public static Rect LIZIZ(View view) {
        int[] iArr = new int[2];
        int i = 0;
        do {
            iArr[i] = 0;
            i++;
        } while (i < 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        if (i2 <= 0 && i3 <= 0) {
            return null;
        }
        return new Rect(i2, i3, view.getWidth() + i2, view.getHeight() + i3);
    }

    public static void LIZJ(NearbyPageType pageType) {
        WeakReference<View> weakReference;
        View view;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == LJ && (weakReference = LIZLLL) != null && (view = weakReference.get()) != null) {
            RunnableC997100bwf runnableC997100bwf = LJFF;
            if (runnableC997100bwf != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, runnableC997100bwf);
                LJFF = null;
            }
            ViewOnLayoutChangeListenerC997070bwc viewOnLayoutChangeListenerC997070bwc = LIZJ;
            if (viewOnLayoutChangeListenerC997070bwc != null) {
                view.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC997070bwc);
                LIZJ = null;
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ViewGroup viewGroupLIZ = LIZ(context);
            if (viewGroupLIZ == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZ, view);
            LIZ = false;
            InterfaceC997110bwg interfaceC997110bwg = LIZIZ;
            if (interfaceC997110bwg != null) {
                interfaceC997110bwg.onHide();
            }
            LIZIZ = null;
            LJI = null;
            LJ = null;
        }
    }

    public static void LIZLLL(View view, Rect rect, float f) {
        int i;
        int i2;
        int i3;
        int i4;
        View view2;
        Rect rect2;
        Rect rect3 = new Rect();
        if (view.getLocalVisibleRect(rect3) && (i = rect3.right) >= 0 && (i2 = rect3.left) >= 0 && i - i2 == view.getWidth() && (i3 = rect3.bottom) >= 0 && (i4 = rect3.top) >= 0 && i3 - i4 == view.getHeight()) {
            WeakReference<View> weakReference = LIZLLL;
            if (weakReference != null && (view2 = weakReference.get()) != null) {
                InterfaceC997110bwg interfaceC997110bwg = LIZIZ;
                if (interfaceC997110bwg != null) {
                    interfaceC997110bwg.LIZIZ();
                    rect2 = new Rect(rect);
                    rect2.left++;
                    rect2.top++;
                    rect2.right--;
                    rect2.bottom--;
                } else {
                    rect2 = rect;
                }
                Context context = view2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int i5 = (int) f;
                view2.setBackground(new BitmapDrawable(view2.getContext().getResources(), new NearbyHighlightMaskBitmap(context).LIZJ(rect2.left, rect2.top, rect2.right, rect2.bottom, i5, i5)));
            }
            LJI = rect;
            return;
        }
        NearbyPageType nearbyPageType = LJ;
        if (nearbyPageType != null) {
            LIZJ(nearbyPageType);
        }
    }
}
