package com.bytedance.android.livesdk.chatroom.ssposter.util;

import X.C1617740s5h;
import X.C1617770s5k;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PaidLiveTicketQRCodeShareHelper extends BaseQrCodeShareHelper implements ILiveQrCodeShareHelper {
    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper, X.InterfaceC1618870s7W
    public final int LJIIIZ() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIILJJIL() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final float LJIILL() {
        return 280.0f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d401b;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIIZILJ() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final int LJIJ() {
        return R.layout.__res_0x7f0d401a;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final String getRelatedReviewContent() {
        return "";
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZ(String matchSchedule) {
        Intrinsics.checkNotNullParameter(matchSchedule, "matchSchedule");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final Object LJFF(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJI(ImageModel raceLogo) {
        Intrinsics.checkNotNullParameter(raceLogo, "raceLogo");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJII(ImageModel imageModel) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LJIIIIZZ(String matchTiming) {
        Intrinsics.checkNotNullParameter(matchTiming, "matchTiming");
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void LIZLLL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        LJIL(CollectionsKt__CollectionsKt.mutableListOf(new C1617770s5k(new ImageModel(), bitmap)));
    }

    @Override // com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper
    public final void setSavePicBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        List<C1617740s5h> list = CollectionsKt__CollectionsJVMKt.listOf(new C1617740s5h(bitmap, new ALambdaS952S0100000_15(this, 26)));
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZLLL = list;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ssposter.util.BaseQrCodeShareHelper
    public final void LJIIJJI(View view, final Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ujw);
        if (imageView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0OwI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                    float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(280.0f) / bitmap.getWidth();
                    Matrix matrix = new Matrix();
                    matrix.postScale(fLJIIIZ, fLJIIIZ);
                    Bitmap bitmap2 = bitmap;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), bitmap.getHeight(), matrix, true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            });
        }
    }
}
