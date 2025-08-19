package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393470FOc {
    public static final String LIZ(Context context, View view) throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ConstraintLayout.LayoutParams(-2, -2));
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getPath());
        sb.append("/cache/share_story");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(UUID.randomUUID());
        sb2.append(".png");
        String absolutePath = new File(file, StringBuilderCache.release(sb2)).getAbsolutePath();
        UGFileUtilsKt.saveBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, absolutePath, Bitmap.CompressFormat.PNG, UGPermissionsCert.LIZ.getProviderQrcodeCert());
        Intrinsics.checkNotNull(absolutePath);
        return absolutePath;
    }
}
