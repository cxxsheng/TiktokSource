package Y;

import X.C530810Kl2;
import X.C530840Kl5;
import X.C530930KlE;
import X.C619602Nb;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.video.FileHelper;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AOSubscribeS194S0300000_12 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Bitmap> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS194S0300000_12 aOSubscribeS194S0300000_12, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NativeBlurFilter.iterativeBoxBlur((Bitmap) aOSubscribeS194S0300000_12.l0, 5, 50);
        if (!((VideoPublishEditModel) aOSubscribeS194S0300000_12.l1).isVertical) {
            XiguaPublishFragment xiguaPublishFragment = (XiguaPublishFragment) aOSubscribeS194S0300000_12.l2;
            Bitmap bitmap = (Bitmap) aOSubscribeS194S0300000_12.l0;
            xiguaPublishFragment.getClass();
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            float fDip2Px = UIUtils.dip2Px(xiguaPublishFragment.getContext(), 192.0f);
            try {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Paint paint = new Paint();
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                RectF rectF = new RectF(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
                float fDip2Px2 = (UIUtils.dip2Px(xiguaPublishFragment.getContext(), 8.0f) * bitmap.getWidth()) / fDip2Px;
                paint.setAntiAlias(true);
                canvas.drawColor(0);
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawRoundRect(rectF, fDip2Px2, fDip2Px2, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), rect, paint);
                bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.xig", "grou3cor3bit", "java/lang/Exception", ProfileManager.VERSION);
            }
            it.onNext(bitmap);
            return;
        }
        it.onNext((Bitmap) aOSubscribeS194S0300000_12.l0);
    }

    public static final void subscribe$1(AOSubscribeS194S0300000_12 aOSubscribeS194S0300000_12, ObservableEmitter observableEmitter) {
        int size;
        HostUploadMultiFileWithProgressAbility hostUploadMultiFileWithProgressAbility = (HostUploadMultiFileWithProgressAbility) aOSubscribeS194S0300000_12.l0;
        ArrayList arrayList = (ArrayList) aOSubscribeS194S0300000_12.l1;
        ArrayList arrayList2 = (ArrayList) aOSubscribeS194S0300000_12.l2;
        hostUploadMultiFileWithProgressAbility.getClass();
        String strLIZJ = HostUploadMultiFileWithProgressAbility.LIZJ();
        ArrayList arrayList3 = new ArrayList();
        if (C619602Nb.LIZIZ(arrayList)) {
            size = arrayList.size();
            for (int i = 0; i < size; i++) {
                String strMediaUriToPath = UGFileUtilsKt.mediaUriToPath(Uri.parse((String) arrayList.get(i)));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZJ);
                sb.append(File.separator);
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (FileHelper.LIZIZ(strMediaUriToPath, strRelease)) {
                    arrayList3.add(new C530930KlE(C530810Kl2.LIZ(strRelease), C530810Kl2.LIZ(strMediaUriToPath), System.currentTimeMillis() - jCurrentTimeMillis, C530810Kl2.LIZJ((String) arrayList.get(i)), strRelease, "", false, false));
                }
            }
        } else {
            size = 0;
        }
        ArrayList arrayList4 = new ArrayList();
        if (C619602Nb.LIZIZ(arrayList2)) {
            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                String strMediaUriToPath2 = UGFileUtilsKt.mediaUriToPath(Uri.parse((String) arrayList2.get(i2)));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZJ);
                sb2.append(File.separator);
                sb2.append(size + i2);
                String strRelease2 = StringBuilderCache.release(sb2);
                if (FileHelper.LIZIZ(strMediaUriToPath2, strRelease2)) {
                    arrayList4.add(strRelease2);
                }
            }
        }
        observableEmitter.onNext(new C530840Kl5(arrayList3, arrayList4));
        observableEmitter.onComplete();
    }

    public AOSubscribeS194S0300000_12(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
