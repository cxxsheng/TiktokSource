package com.byted.cast.proxy;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* loaded from: classes16.dex */
public enum CastProxyOutputResolution {
    RESOLUTION_540P("540p"),
    RESOLUTION_720P("720p"),
    RESOLUTION_1080P("1080p"),
    RESOLUTION_4K("4K");

    public final String resolution;

    public String getResolution() {
        return this.resolution;
    }

    public static int getResolutionHeight(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (RESOLUTION_540P.getResolution().equals(str)) {
            return 540;
        }
        if (RESOLUTION_720P.getResolution().equals(str)) {
            return OpenOptimizeTakePhotoMaxW.OPTION_W;
        }
        if (RESOLUTION_1080P.getResolution().equals(str)) {
            return 1080;
        }
        if (!RESOLUTION_4K.getResolution().equals(str)) {
            return 0;
        }
        return 2160;
    }

    CastProxyOutputResolution(String str) {
        this.resolution = str;
    }
}
