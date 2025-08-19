package X;

import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;

/* renamed from: X.12VQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12VQ {
    public final AppLinkEventConfig LIZ = new AppLinkEventConfig();

    public final AppLinkEventConfig LIZ() {
        AppLinkEventConfig appLinkEventConfig = this.LIZ;
        if (appLinkEventConfig.LIZ == null) {
            appLinkEventConfig.LIZ = "deeplink_success";
        }
        if (appLinkEventConfig.LIZIZ == null) {
            appLinkEventConfig.LIZIZ = "deeplink_failed";
        }
        if (appLinkEventConfig.LIZJ == null) {
            appLinkEventConfig.LIZJ = "open_url_app";
        }
        if (appLinkEventConfig.LIZLLL == null) {
            appLinkEventConfig.LIZLLL = "embeded_ad";
        }
        return appLinkEventConfig;
    }
}
