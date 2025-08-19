package com.bytedance.android.livesdk.gecko.offline;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResourceLoaderHelper {
    public static final ResourceLoaderHelper INSTANCE = new ResourceLoaderHelper();

    public final boolean isNeedUseXResource(String str) {
        Object objCreateFailure;
        if (str == null || !new SettingKey<Boolean>() { // from class: X.07zF
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return false;
        }
        ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
        Uri uri = Uri.parse(str);
        resourceLoaderUtils.getClass();
        if (uri == null || uri.getPath() == null) {
            return false;
        }
        try {
            Pattern pattern = ResourceLoaderUtils.LIZ;
            String path = uri.getPath();
            Intrinsics.checkNotNull(path);
            objCreateFailure = Boolean.valueOf(pattern.matcher(path).find());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.res15", "chgecur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            return false;
        }
        return true;
    }
}
