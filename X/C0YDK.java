package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeDetailAwemeType;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.xsearch.photosalbum.SearchPhotosAlbumForLynx;
import com.ss.android.ugc.aweme.xsearch.video.SearchVideoForLynx;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDK, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDK {
    public static final WeakHashMap<Activity, Boolean> LIZ = new WeakHashMap<>();

    public static Context LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof AppCompatActivity) {
                return context;
            }
        }
        return null;
    }

    public static boolean LJII(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        return ArraysKt___ArraysKt.contains((int[]) SearchBackGestureOptimizeDetailAwemeType.LIZIZ.getValue(), aweme.getAwemeType());
    }

    public static ViewGroup LJIIIIZZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchEnable()) {
            return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wjc);
        }
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tb4);
    }

    public static void LIZLLL(Bundle bundle, Aweme aweme, C0YD0 c0yd0) {
        View view;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (c0yd0 == null) {
            return;
        }
        WeakReference<View> weakReference = c0yd0.LJ;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        LIZJ(bundle, aweme, view);
    }

    public static void LJI(Bundle bundle, Aweme aweme, final TextureView view) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(view, "view");
        LIZIZ(bundle, aweme.getAid(), new C1BHR(view) { // from class: X.0WVA
            public final WeakReference<TextureView> LIZ;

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
                TextureView textureView = this.LIZ.get();
                if (textureView != null) {
                    return textureView.isAttachedToWindow();
                }
                return false;
            }

            @Override // X.C1BHR
            public final Activity getActivity() {
                Activity activity;
                TextureView textureView = this.LIZ.get();
                if (textureView == null) {
                    return null;
                }
                Context context = textureView.getContext();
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
                if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, android.R.id.content)) != null) {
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
                TextureView textureView = this.LIZ.get();
                if (textureView == null) {
                    return null;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(textureView, iArr);
                int i = iArr[0];
                return new Rect(i, iArr[1], textureView.getWidth() + i, iArr[1] + textureView.getHeight());
            }

            @Override // X.C1BHR
            public final Bitmap LJFF() {
                TextureView textureView = this.LIZ.get();
                if (textureView == null) {
                    return null;
                }
                Matrix matrix = new Matrix();
                textureView.getTransform(matrix);
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap == null) {
                    return null;
                }
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(textureView.getWidth(), textureView.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                canvas.setMatrix(matrix);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }

            {
                Intrinsics.checkNotNullParameter(view, "view");
                this.LIZ = new WeakReference<>(view);
            }
        }, view, Integer.valueOf(aweme.getSearchPosition()), false, false, true);
    }

    public static void LIZJ(Bundle bundle, Aweme aweme, View view) {
        TextureView textureView;
        SearchVideoForLynx searchVideoForLynx;
        SearchPhotosAlbumForLynx searchPhotosAlbumForLynx;
        ViewGroup slidesPhotosContainer;
        ViewGroup viewGroupLJIIIIZZ;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (view == null) {
            return;
        }
        Object core = null;
        if (C21629519e6.LJJJIL(aweme)) {
            if ((view instanceof SearchPhotosAlbumForLynx) && (searchPhotosAlbumForLynx = (SearchPhotosAlbumForLynx) view) != null && (slidesPhotosContainer = searchPhotosAlbumForLynx.getSlidesPhotosContainer()) != null && (viewGroupLJIIIIZZ = LJIIIIZZ(slidesPhotosContainer)) != null) {
                LJ(bundle, aweme, viewGroupLJIIIIZZ, false, true, true);
                return;
            }
            return;
        }
        if (!LJII(aweme)) {
            return;
        }
        if ((view instanceof SearchVideoForLynx) && (searchVideoForLynx = (SearchVideoForLynx) view) != null) {
            core = searchVideoForLynx.getCore();
        }
        if (!(core instanceof TextureView) || (textureView = (TextureView) core) == null) {
            return;
        }
        LJI(bundle, aweme, textureView);
    }

    public static void LJ(Bundle bundle, Aweme aweme, View view, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(view, "view");
        LIZIZ(bundle, aweme.getAid(), new C0WV2(view), view, Integer.valueOf(aweme.getSearchPosition()), z, z3, z2);
    }

    public static void LIZIZ(Bundle bundle, String str, C1BHR c1bhr, View view, Integer num, boolean z, boolean z2, boolean z3) {
        int iIntValue;
        SlidesStaggerScaleAnimStore.LIZLLL(str, view, false, true, c1bhr);
        bundle.putBoolean("drag_to_exit", true);
        bundle.putBoolean("extra_need_in_out_sync", false);
        bundle.putString("detail_drag_swipe_type", "ZOOM");
        bundle.putBoolean("search_drag_swipe_enable", true);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        bundle.putInt("search_drag_swipe_enter_position", iIntValue);
        bundle.putBoolean("search_drag_swipe_is_two_column", z);
        bundle.putBoolean("search_drag_swipe_is_photo", z2);
        bundle.putBoolean("search_drag_swipe_pre_scroll", z3);
        bundle.putBoolean("search_drag_swipe_lazy_scroll", SearchBackGestureOptimize.LIZJ().getAnchorPerformanceFix());
    }
}
