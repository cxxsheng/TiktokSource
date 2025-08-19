package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import kotlin.Lazy;

/* renamed from: X.12TC, reason: invalid class name */
/* loaded from: classes35.dex */
public final /* synthetic */ class C12TC implements C12TE {
    public final /* synthetic */ Bitmap LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ Bitmap[] LIZJ;

    public /* synthetic */ C12TC(Bitmap bitmap, Activity activity, Bitmap[] bitmapArr) {
        this.LIZ = bitmap;
        this.LIZIZ = activity;
        this.LIZJ = bitmapArr;
    }

    public final void LIZ(Bitmap bitmap) {
        Bitmap bitmap2 = this.LIZ;
        Activity activity = this.LIZIZ;
        Bitmap[] bitmapArr = this.LIZJ;
        if (bitmap != null && bitmap2 != null) {
            LogUtil.LIZ("SnapshotManager", "get gameBitmap");
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            canvas.save();
            if (!bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
            bitmap2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generatedCacheSnapshot activity:");
        sb.append(activity);
        LogUtil.LIZ("SnapshotManager", StringBuilderCache.release(sb));
        Object obj = C12TA.LIZ;
        synchronized (obj) {
            bitmapArr[0] = bitmap2;
            obj.notifyAll();
        }
    }
}
