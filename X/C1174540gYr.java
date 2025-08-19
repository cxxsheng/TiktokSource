package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundColorConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundImageConfig;
import com.ss.android.ugc.aweme.search.common.absettings.ECAmbientResultBackgroundImageScale;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174540gYr {
    public final ViewGroup LIZ;
    public WeakReference<C1174580gYv> LIZIZ;
    public WeakReference<C1174580gYv> LIZJ;
    public WeakReference<C1174580gYv> LIZLLL;

    public final void LIZ() {
        ViewGroup viewGroup = this.LIZ;
        viewGroup.addView(LIZLLL(this.LIZIZ));
        viewGroup.addView(LIZLLL(this.LIZJ));
        viewGroup.addView(LIZLLL(this.LIZLLL));
    }

    public static View LIZLLL(WeakReference weakReference) {
        C1174580gYv c1174580gYv;
        if (weakReference == null || (c1174580gYv = (C1174580gYv) weakReference.get()) == null) {
            return null;
        }
        return c1174580gYv.getTargetView();
    }

    public C1174540gYr(Context context, ViewGroup mContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        this.LIZ = mContainer;
    }

    public final void LIZIZ(BackgroundColorConfig backgroundColorConfig, boolean z) {
        if (backgroundColorConfig == null) {
            View viewLIZLLL = LIZLLL(this.LIZIZ);
            if (viewLIZLLL != null) {
                viewLIZLLL.setBackground(null);
                return;
            }
            return;
        }
        if (z) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            float fLIZ = C938603ev.LIZ(12);
            gradientDrawable.setCornerRadii(new float[]{fLIZ, fLIZ, fLIZ, fLIZ, 0.0f, 0.0f, 0.0f, 0.0f});
            gradientDrawable.setColor(C1174550gYs.LIZJ(backgroundColorConfig.getColor()));
            View viewLIZLLL2 = LIZLLL(this.LIZIZ);
            if (viewLIZLLL2 == null) {
                return;
            }
            viewLIZLLL2.setBackground(gradientDrawable);
            return;
        }
        View viewLIZLLL3 = LIZLLL(this.LIZIZ);
        if (viewLIZLLL3 == null) {
            return;
        }
        viewLIZLLL3.setBackgroundColor(C1174550gYs.LIZJ(backgroundColorConfig.getColor()));
    }

    public final void LIZJ(BackgroundImageConfig backgroundImageConfig, boolean z) {
        final ScaleType scaleTypeLIZIZ;
        if (LIZLLL(this.LIZIZ) == null) {
            return;
        }
        if (backgroundImageConfig == null) {
            ImageView imageView = (ImageView) LIZLLL(this.LIZLLL);
            if (imageView != null) {
                imageView.setVisibility(4);
                return;
            }
            return;
        }
        ImageView imageView2 = (ImageView) LIZLLL(this.LIZLLL);
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) backgroundImageConfig.getImageUrl());
        lightenImageRequestBuilderLoad.into((SmartImageView) LIZLLL(this.LIZLLL));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        if (z) {
            scaleTypeLIZIZ = C1174550gYs.LIZIZ(backgroundImageConfig.getImageLayoutType());
            lightenImageRequestBuilderLoad.actualImageScaleType(scaleTypeLIZIZ);
        } else {
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            scaleTypeLIZIZ = null;
        }
        if (((Boolean) ECAmbientResultBackgroundImageScale.LIZ.getValue()).booleanValue()) {
            lightenImageRequestBuilderLoad.display(new ImageDisplayListener(scaleTypeLIZIZ) { // from class: X.08aW
                public final ScaleType LIZIZ;

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                }

                {
                    this.LIZIZ = scaleTypeLIZIZ;
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, final View view, final ImageInfo imageInfo, Animatable animatable) {
                    if (view != null && this.LIZIZ == ScaleType.FIT_XY && view.getId() == R.id.g2w && imageInfo != null) {
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.08aV
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int width = (int) (view.getWidth() * (imageInfo.getHeight() / imageInfo.getWidth()));
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.height = width;
                                }
                                view.requestLayout();
                            }
                        });
                    }
                }
            });
        } else {
            lightenImageRequestBuilderLoad.display();
        }
    }

    public final void LJ(Function1 operation, boolean z) {
        List listListOf;
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (z) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.LIZ, LIZLLL(this.LIZIZ), LIZLLL(this.LIZJ), LIZLLL(this.LIZLLL)});
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LIZLLL(this.LIZIZ), LIZLLL(this.LIZJ), LIZLLL(this.LIZLLL)});
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            operation.invoke(it.next());
        }
    }
}
