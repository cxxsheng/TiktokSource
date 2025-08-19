package com.android.ttcjpaysdk.base.ktextension;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJPayColorHelper {
    public static final CJPayColorHelper INSTANCE = new CJPayColorHelper();

    public interface OnColorParseFailure {
        void onFailure();
    }

    public interface OnColorParseSuccess {
        void onSuccess(int i);
    }

    @JvmStatic
    public static final int safeParseColor(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        return safeParseColor(colorString, 0);
    }

    @JvmStatic
    public static final int safeParseColor(String colorString, int i) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        try {
            i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(colorString);
            return i;
        } catch (Exception e) {
            ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
            if (aLogService != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("safeParseColor ");
                sb.append(e.getMessage());
                aLogService.e("CJPayColorHelper", StringBuilderCache.release(sb));
            }
            return i;
        }
    }

    @JvmStatic
    public static final void safeParseColor(String str, OnColorParseSuccess onColorParseSuccess, OnColorParseFailure onColorParseFailure) {
        if (str != null && str.length() != 0) {
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                if (onColorParseSuccess != null) {
                    onColorParseSuccess.onSuccess(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    return;
                }
                return;
            } catch (Exception e) {
                if (onColorParseFailure != null) {
                    onColorParseFailure.onFailure();
                }
                ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
                if (aLogService != null) {
                    aLogService.e("CJPayColorHelper", O.C("safeParseColor ", e.getMessage()));
                    return;
                }
                return;
            }
        }
        if (onColorParseFailure != null) {
            onColorParseFailure.onFailure();
        }
    }
}
