package com.bytedance.android.livesdk.font;

import X.C15ES;
import X.C442650HHg;
import android.app.Application;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.business.depend.elder.LiveElderModeConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LargeFontHelper {
    public static final LargeFontHelper INSTANCE = new LargeFontHelper();

    public final float getFontScale() {
        LiveElderModeConfig liveElderModeConfigElderModeConfig;
        float f;
        Resources resources;
        Configuration configuration;
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        if (iMiddlewareHostBusiness == null || (liveElderModeConfigElderModeConfig = iMiddlewareHostBusiness.elderModeConfig()) == null || !liveElderModeConfigElderModeConfig.LIZ()) {
            return 1.0f;
        }
        if (liveElderModeConfigElderModeConfig.LIZIZ() == LiveElderModeConfig.FontScale.FONT_SCALE_BY_RESOURCE) {
            Application applicationLIZ = C442650HHg.LIZ();
            if (applicationLIZ != null && (resources = applicationLIZ.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                f = configuration.fontScale;
            } else {
                f = 1.0f;
            }
            double d = f;
            if (d <= 1.0d) {
                return 1.0f;
            }
            if (d >= 1.25d) {
                return 1.25f;
            }
        } else {
            LiveElderModeConfig.FontScale fontScaleLIZIZ = liveElderModeConfigElderModeConfig.LIZIZ();
            Intrinsics.checkNotNullParameter(fontScaleLIZIZ, "<this>");
            int i = C15ES.LIZ[fontScaleLIZIZ.ordinal()];
            if (i == 1) {
                return 1.0f;
            }
            if (i != 2) {
                if (i != 3) {
                    return 1.0f;
                }
                return 1.25f;
            }
        }
        return 1.15f;
    }
}
