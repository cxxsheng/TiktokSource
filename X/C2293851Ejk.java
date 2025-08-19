package X;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ejk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2293851Ejk extends BasePostprocessor {
    public final int LIZ = 80;

    public static void LIZ(Bitmap bitmap, float f) {
        RenderScript renderScriptCreate = null;
        try {
            Application application = C440190H7u.LIZ;
            if (application == null) {
                return;
            }
            renderScriptCreate = RenderScript.create(application);
            renderScriptCreate.setMessageHandler(new RenderScript.RSMessageHandler());
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap, Allocation.MipmapControl.MIPMAP_NONE, 1);
            Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.setRadius(f);
            scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
            allocationCreateTyped.copyTo(bitmap);
            renderScriptCreate.destroy();
        } catch (Throwable th) {
            if (renderScriptCreate != null) {
                renderScriptCreate.destroy();
            }
            throw th;
        }
    }

    @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
    public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
        if (bitmap == null) {
            EnsureManager.ensureNotReachHere("sourceBitmap is null");
            return null;
        }
        if (platformBitmapFactory == null) {
            EnsureManager.ensureNotReachHere("bitmapFactory is null");
            return null;
        }
        CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap((bitmap.getWidth() / this.LIZ) * 25, (bitmap.getHeight() / this.LIZ) * 25);
        Intrinsics.checkNotNullExpressionValue(closeableReferenceCreateBitmap, "createBitmap(...)");
        try {
            Bitmap bitmap2 = closeableReferenceCreateBitmap.get();
            new Canvas(bitmap2).drawBitmap(bitmap, (Rect) null, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), (Paint) null);
            Intrinsics.checkNotNull(bitmap2);
            LIZ(bitmap2, 25);
            return CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
        } finally {
            CloseableReference.closeSafely(closeableReferenceCreateBitmap);
        }
    }
}
