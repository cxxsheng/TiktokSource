package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.ies.ui_for_d.utils.bitmap.ImageBitmapUtils$saveBitmap$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0Erh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382060Erh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Bitmap bitmap, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImageBitmapUtils$saveBitmap$1(path, bitmap, null), 2, null);
    }
}
