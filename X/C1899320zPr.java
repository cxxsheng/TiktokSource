package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899320zPr extends AsyncDrawableLoader {
    public final C1899330zPs LIZ = new Drawable() { // from class: X.0zPs
        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(ColorFilter colorFilter) {
        }
    };
    public final Context LIZIZ = AppContextManager.INSTANCE.getApplicationContext();

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final void cancel(AsyncDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final Drawable placeholder(AsyncDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        return this.LIZ;
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final void load(final AsyncDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(drawable.getDestination());
        lightenImageRequestBuilderLoad.with(this.LIZIZ);
        lightenImageRequestBuilderLoad.callerId("shopping_ai_guide_render_image");
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0zPq
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
                super.onCanceled();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    C1899320zPr c1899320zPr = this.a;
                    AsyncDrawable asyncDrawable = drawable;
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(c1899320zPr.LIZIZ.getResources(), bitmap);
                    bitmapDrawable.setBounds(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
                    asyncDrawable.setResult(bitmapDrawable);
                }
            }
        });
    }
}
