package Y;

import X.C0KY8;
import X.C538540KxV;
import android.graphics.Bitmap;
import android.os.Handler;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.PublishCommonDialogFragment;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ARunnableS79S0300000_12 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS79S0300000_12 aRunnableS79S0300000_12) {
        ImageView imageView = (ImageView) aRunnableS79S0300000_12.l0;
        Bitmap bitmap = (Bitmap) aRunnableS79S0300000_12.l1;
        IAVPublishService iAVPublishService = (IAVPublishService) aRunnableS79S0300000_12.l2;
        imageView.setAlpha(1.0f);
        imageView.setImageBitmap(bitmap);
        imageView.setBackgroundResource(iAVPublishService.getPublishDialogProgressBg());
    }

    public static final void run$0(ARunnableS79S0300000_12 aRunnableS79S0300000_12) {
        PublishCommonDialogFragment publishCommonDialogFragment = (PublishCommonDialogFragment) aRunnableS79S0300000_12.l0;
        ImageView imageView = (ImageView) aRunnableS79S0300000_12.l1;
        Bitmap bitmap = (Bitmap) aRunnableS79S0300000_12.l2;
        publishCommonDialogFragment.getClass();
        imageView.setAlpha(1.0f);
        imageView.setImageBitmap(bitmap);
        imageView.setBackgroundResource(((IExternalService) AsyncService.from(IExternalService.class).ensureReady()).publishService().getPublishDialogProgressBg());
    }

    public static final void run$2(ARunnableS79S0300000_12 aRunnableS79S0300000_12) {
        Function0 work = (Function0) aRunnableS79S0300000_12.l0;
        Handler handler = (Handler) aRunnableS79S0300000_12.l1;
        Function1 callback = (Function1) aRunnableS79S0300000_12.l2;
        Intrinsics.checkNotNullParameter(work, "$work");
        Intrinsics.checkNotNullParameter(handler, "$handler");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        handler.post(new ARunnableS151S0200000_12(callback, work.invoke(), 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$3(ARunnableS79S0300000_12 aRunnableS79S0300000_12) {
        Ref.ObjectRef fragment = (Ref.ObjectRef) aRunnableS79S0300000_12.l0;
        C0KY8 callback = (C0KY8) aRunnableS79S0300000_12.l1;
        List permissions = (List) aRunnableS79S0300000_12.l2;
        Intrinsics.checkNotNullParameter(fragment, "$fragment");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        C538540KxV c538540KxV = (C538540KxV) fragment.element;
        c538540KxV.getClass();
        c538540KxV.c = callback;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(c538540KxV, (String[]) permissions.toArray(new String[0]), c538540KxV.hashCode());
    }

    public ARunnableS79S0300000_12(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ARunnableS79S0300000_12(ImageView imageView, Bitmap bitmap, IAVPublishService iAVPublishService, int i, int i2) {
        this.$t = i2;
        this.l0 = imageView;
        this.l1 = bitmap;
        this.l2 = iAVPublishService;
    }

    public ARunnableS79S0300000_12(PublishCommonDialogFragment publishCommonDialogFragment, ImageView imageView, Bitmap bitmap, int i, int i2) {
        this.$t = i2;
        this.l0 = publishCommonDialogFragment;
        this.l1 = imageView;
        this.l2 = bitmap;
    }
}
