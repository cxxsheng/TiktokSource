package com.bytedance.android.ad.security.api.adlp;

import X.InterfaceC785260UkT;
import android.graphics.Bitmap;
import com.bytedance.news.common.service.manager.IService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public interface IAdMobileAISecService extends IService {
    void checkPornScene(String str, Bitmap bitmap, Function1<? super InterfaceC785260UkT, Unit> function1);

    boolean isPitayaEnvReady();

    void release(String str);
}
