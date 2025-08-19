package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WV3, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WV3 implements C1BHR {
    public final View LIZ;

    @Override // X.C1BHR
    public boolean LIZIZ() {
        return false;
    }

    @Override // X.C1BHR
    public void LJI() {
    }

    @Override // X.C1BHR
    public final View LIZLLL() {
        return this.LIZ;
    }

    @Override // X.C1BHR
    public final boolean LIZ() {
        return this.LIZ.isAttachedToWindow();
    }

    @Override // X.C1BHR
    public final Activity getActivity() {
        Activity activity;
        Context context = this.LIZ.getContext();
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
    public Rect LJ() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZ, iArr);
        int i = iArr[0];
        return new Rect(i, iArr[1], this.LIZ.getWidth() + i, iArr[1] + this.LIZ.getHeight());
    }

    @Override // X.C1BHR
    public Bitmap LJFF() {
        this.LIZ.setDrawingCacheEnabled(true);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.LIZ.getDrawingCache());
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        this.LIZ.destroyDrawingCache();
        this.LIZ.setDrawingCacheEnabled(false);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public C0WV3(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }
}
