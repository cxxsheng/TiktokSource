package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.lang.ref.SoftReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388450m7s {
    public static SoftReference<Bitmap> LIZ;

    public static Bitmap LIZ(final Function1 function1) {
        Bitmap bitmap;
        SoftReference<Bitmap> softReference = LIZ;
        if (softReference != null) {
            bitmap = softReference.get();
            if (bitmap != null) {
                if (function1 != null) {
                    function1.invoke(bitmap);
                }
            }
            return bitmap;
        }
        bitmap = null;
        String strLJIILLIIL = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIILLIIL();
        if (StringExtKt.isNotNullOrEmpty(strLJIILLIIL)) {
            Lighten.load(strLJIILLIIL).loadBitmap(new ImageLoadListener() { // from class: X.0m7r
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap2) {
                    C1275970jCS.LIZ(bitmap2);
                    C1388450m7s.LIZ = new SoftReference<>(bitmap2);
                    Function1<Bitmap, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(bitmap2);
                    }
                }
            });
            return bitmap;
        }
        return bitmap;
    }

    public static boolean LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (Intrinsics.areEqual("personal_homepage", str) || Intrinsics.areEqual("trends", str) || Intrinsics.areEqual("collection_video", str) || Intrinsics.areEqual("privacy_album", str) || Intrinsics.areEqual("message", str) || Intrinsics.areEqual("close_friends_moment", str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
