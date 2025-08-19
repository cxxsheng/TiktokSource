package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.view.RoundedImageView;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726460SUv implements C0SV7 {
    public static final C726460SUv LIZ = new C726460SUv();

    @Override // X.C0SV7
    public final Bitmap LIZIZ(Context context, Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        C0SV7 c0sv7LIZIZ = C723210SIi.LIZ().LIZIZ();
        if (c0sv7LIZIZ != null) {
            return c0sv7LIZIZ.LIZIZ(context, bitmap, i, i2);
        }
        return null;
    }

    @Override // X.C0SV7
    public final Object LIZJ(Context context, String str, C0LW2 c0lw2, ContinuationImpl continuationImpl) {
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        C0SV7 c0sv7LIZIZ = C723210SIi.LIZ().LIZIZ();
        if (c0sv7LIZIZ != null) {
            return c0sv7LIZIZ.LIZJ(context, str, c0lw2, continuationImpl);
        }
        return null;
    }

    @Override // X.C0SV7
    public final void LIZ(Context context, Bitmap bitmap, RoundedImageView imageView, C0LW2 option) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(option, "option");
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        C0SV7 c0sv7LIZIZ = C723210SIi.LIZ().LIZIZ();
        if (c0sv7LIZIZ != null) {
            c0sv7LIZIZ.LIZ(context, bitmap, imageView, option);
        }
    }

    @Override // X.C0SV7
    public final void LIZLLL(Context context, String path, ImageView imageView, C0LW2 option) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(option, "option");
        try {
            Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
            C0SV7 c0sv7LIZIZ = C723210SIi.LIZ().LIZIZ();
            if (c0sv7LIZIZ != null) {
                c0sv7LIZIZ.LIZLLL(context, path, imageView, option);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.ba.ima49.ima50", "lobit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
