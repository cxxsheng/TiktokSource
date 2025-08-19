package Y;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ui.ScanLightView;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes14.dex */
public class ACallableS10S0102000_20 implements Callable {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS10S0102000_20 aCallableS10S0102000_20) {
        ScanLightView scanLightView = (ScanLightView) aCallableS10S0102000_20.l0;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(aCallableS10S0102000_20.i1, aCallableS10S0102000_20.i2, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawRect(0.0f, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), ((ScanLightView) aCallableS10S0102000_20.l0).a);
        scanLightView.b = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS10S0102000_20 aCallableS10S0102000_20) {
        com.ss.android.ugc.pendant_base.view.base.ScanLightView scanLightView = (com.ss.android.ugc.pendant_base.view.base.ScanLightView) aCallableS10S0102000_20.l0;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(aCallableS10S0102000_20.i1, aCallableS10S0102000_20.i2, Bitmap.Config.ARGB_8888);
        com.ss.android.ugc.pendant_base.view.base.ScanLightView scanLightView2 = (com.ss.android.ugc.pendant_base.view.base.ScanLightView) aCallableS10S0102000_20.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged, createBitmap width=");
        sb.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
        sb.append(", height=");
        sb.append(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
        ALog.i("ScanLightView", StringBuilderCache.release(sb));
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight() > 0 && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth() > 0) {
            new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawRect(0.0f, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), scanLightView2.a);
        }
        scanLightView.b = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        return Unit.INSTANCE;
    }

    public ACallableS10S0102000_20(Object obj, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }
}
