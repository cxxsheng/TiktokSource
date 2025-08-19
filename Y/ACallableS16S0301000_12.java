package Y;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.PublishCommonDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragmentV2;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import java.util.concurrent.Callable;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ACallableS16S0301000_12 implements Callable {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS16S0301000_12 aCallableS16S0301000_12) {
        IAVPublishService iAVPublishService = (IAVPublishService) aCallableS16S0301000_12.l0;
        PublishModel publishModel = (PublishModel) aCallableS16S0301000_12.l1;
        ImageView imageView = (ImageView) aCallableS16S0301000_12.l2;
        TimonTransmit.android_view_View_post(imageView, new ARunnableS79S0300000_12(imageView, PublishDialogFragment.getRoundedCornerBitmap(iAVPublishService.getCover(publishModel), 4.0f), iAVPublishService, aCallableS16S0301000_12.i3, 1));
        return null;
    }

    public static final Object call$0(ACallableS16S0301000_12 aCallableS16S0301000_12) {
        int iMax;
        final PublishDialogFragmentV2 publishDialogFragmentV2 = (PublishDialogFragmentV2) aCallableS16S0301000_12.l0;
        PublishModel publishModel = (PublishModel) aCallableS16S0301000_12.l1;
        final ImageView imageView = (ImageView) aCallableS16S0301000_12.l2;
        final int i = aCallableS16S0301000_12.i3;
        Bitmap cover = publishDialogFragmentV2.l.getCover(publishModel);
        int width = cover.getWidth();
        int height = cover.getHeight();
        if (width <= (height * 3) / 4) {
            int i2 = (width * 4) / 3;
            iMax = Math.max((height - i2) / 2, 0);
            height = i2;
        } else {
            iMax = 0;
        }
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, width, height);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, 4.0f, 4.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(cover, new Rect(0, iMax, width, cover.getHeight() - iMax), rect, paint);
        TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0L2b
            @Override // java.lang.Runnable
            public final void run() {
                PublishDialogFragmentV2 publishDialogFragmentV22 = publishDialogFragmentV2;
                ImageView imageView2 = imageView;
                Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                int i3 = i;
                publishDialogFragmentV22.getClass();
                imageView2.setAlpha(1.0f);
                imageView2.setImageBitmap(bitmap);
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null) {
                    imageView2.setBackgroundResource(orNull.publishService().getPublishDialogProgressBg());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("imageView.setImageBitmap i=");
                sb.append(i3);
                StringBuilderCache.release(sb);
            }
        });
        return null;
    }

    public static final Object call$1(ACallableS16S0301000_12 aCallableS16S0301000_12) {
        int iMax;
        PublishCommonDialogFragment publishCommonDialogFragment = (PublishCommonDialogFragment) aCallableS16S0301000_12.l0;
        PublishModel publishModel = (PublishModel) aCallableS16S0301000_12.l1;
        ImageView imageView = (ImageView) aCallableS16S0301000_12.l2;
        int i = aCallableS16S0301000_12.i3;
        Bitmap cover = publishCommonDialogFragment.k.getCover(publishModel);
        int width = cover.getWidth();
        int height = cover.getHeight();
        if (width <= (height * 3) / 4) {
            int i2 = (width * 4) / 3;
            iMax = Math.max((height - i2) / 2, 0);
            height = i2;
        } else {
            iMax = 0;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, width, height);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, 4.0f, 4.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(cover, new Rect(0, iMax, width, cover.getHeight() - iMax), rect, paint);
        TimonTransmit.android_view_View_post(imageView, new ARunnableS79S0300000_12(publishCommonDialogFragment, imageView, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i, 0));
        return null;
    }

    public ACallableS16S0301000_12(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
