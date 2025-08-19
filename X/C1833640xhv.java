package X;

import android.graphics.Bitmap;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xhv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1833640xhv<T> implements Callback {
    public final /* synthetic */ SimpleDraweeView LIZ;
    public final /* synthetic */ Callback<Boolean> LIZIZ;

    public C1833640xhv(SimpleDraweeView simpleDraweeView, Callback<Boolean> callback) {
        this.LIZ = simpleDraweeView;
        this.LIZIZ = callback;
    }

    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
    public final void run(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            C1838810xqG c1838810xqG = C1838810xqG.LIZIZ;
            SimpleDraweeView imageView = this.LIZ;
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            RoundingParams roundingParams = new RoundingParams();
            C1838810xqG c1838810xqG2 = C1838810xqG.LIZIZ;
            c1838810xqG2.getClass();
            String strLIZ = C0FQE.LIZ();
            strLIZ.toString();
            Keva keva = c1838810xqG2.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append("keva_new_group_chat_avatar");
            roundingParams.setRoundAsCircle(!keva.getBoolean(StringBuilderCache.release(sb), false));
            imageView.getHierarchy().setRoundingParams(roundingParams);
            imageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
            imageView.setPadding(4, 4, 4, 4);
            C555440Ljf c555440Ljf = new C555440Ljf(imageView);
            c555440Ljf.LIZ.LIZLLL = c1838810xqG2.LIZ();
            c555440Ljf.LIZ("cause_OverturnLastShareUserHeadManager.Companion");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        Callback<Boolean> callback = this.LIZIZ;
        if (callback != null) {
            callback.run(Boolean.valueOf(zBooleanValue));
        }
    }
}
