package X;

import android.content.Context;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import java.util.Locale;

/* renamed from: X.11Fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19512711Fq implements BdpI18nService {
    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final boolean doAppBundleSplitInstallAction(Context context) {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final Locale getInitLocale() {
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final boolean isEnableAppBundleMode() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final boolean isEnableI18nNetRequest() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final boolean isEnableOpenSchemaAnimation() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final boolean isMediaPlaybackRequiresUserGesture() {
        return true;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final String replaceMicroAppCallName() {
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final String replaceOpenApiDomain() {
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService
    public final String replaceSnssdkApiDomain() {
        return null;
    }
}
