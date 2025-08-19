package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WV2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WV2 implements C1BHR {
    public final WeakReference<View> LIZ;

    @Override // X.C1BHR
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C1BHR
    public final void LJI() {
    }

    @Override // X.C1BHR
    public final View LIZLLL() {
        return this.LIZ.get();
    }

    @Override // X.C1BHR
    public final boolean LIZ() {
        View view = this.LIZ.get();
        if (view != null) {
            return view.isAttachedToWindow();
        }
        return false;
    }

    @Override // X.C1BHR
    public final Activity getActivity() {
        Activity activity;
        View view = this.LIZ.get();
        if (view == null) {
            return null;
        }
        Context context = view.getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return ActivityStack.getTopActivity();
        }
        return activity;
    }

    @Override // X.C1BHR
    public final Bitmap LIZJ() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Activity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setDrawingCacheEnabled(true);
            Bitmap drawingCache = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getDrawingCache();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache, 0, 0, drawingCache.getWidth(), drawingCache.getHeight());
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "let(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.destroyDrawingCache();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setDrawingCacheEnabled(false);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        return null;
    }

    @Override // X.C1BHR
    public final Rect LJ() {
        View view = this.LIZ.get();
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
    }

    @Override // X.C1BHR
    public final Bitmap LJFF() {
        View view = this.LIZ.get();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        if (view == null) {
            return null;
        }
        try {
            view.setDrawingCacheEnabled(true);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getDrawingCache());
            view.destroyDrawingCache();
            view.setDrawingCacheEnabled(false);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.mo.WeakRefSlidesAnimModelProvider", "getCardBitmap", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                return ViewExtensionsKt.LJFF(view);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
    }

    public C0WV2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = new WeakReference<>(view);
    }
}
