package com.bytedance.android.ec.host.api.share;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public interface IECSaveQrCodeService {
    boolean checkIsWechatInstalled(Context context);

    void getGoodQRCodeScreenShotBitmap(Context context, String str, Bitmap bitmap, Function2<? super Boolean, ? super String, Unit> function2);

    void saveQrCode(Context context, String str, int i, Function2<? super Boolean, ? super String, Unit> function2);
}
