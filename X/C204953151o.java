package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalSettings;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogSettingsManager;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.151o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204953151o extends AnonymousClass1523 {
    public C204953151o() {
        boolean zIsEnableDogSettingsDelayRequest;
        boolean z;
        if (C204946151h.LJII) {
            z = C204946151h.LJI;
        } else {
            C204946151h.LJII = true;
            AppExtraConfig appExtraConfig = LuckyDogApiConfigManager.INSTANCE.getAppExtraConfig();
            boolean z2 = false;
            if (appExtraConfig != null) {
                zIsEnableDogSettingsDelayRequest = appExtraConfig.isEnableDogSettingsDelayRequest();
            } else {
                zIsEnableDogSettingsDelayRequest = false;
            }
            if (zIsEnableDogSettingsDelayRequest) {
                LuckyDogLocalSettings localSettings = LuckyDogSettingsManager.getLocalSettings();
                Intrinsics.checkExpressionValueIsNotNull(localSettings, "LuckyDogSettingsManager.getLocalSettings()");
                if (!TextUtils.isEmpty(localSettings.getStaticSettings())) {
                    LuckyDogLocalSettings localSettings2 = LuckyDogSettingsManager.getLocalSettings();
                    Intrinsics.checkExpressionValueIsNotNull(localSettings2, "LuckyDogSettingsManager.getLocalSettings()");
                    if (!TextUtils.isEmpty(localSettings2.getDynamicSettings())) {
                        LuckyDogLocalSettings localSettings3 = LuckyDogSettingsManager.getLocalSettings();
                        Intrinsics.checkExpressionValueIsNotNull(localSettings3, "LuckyDogSettingsManager.getLocalSettings()");
                        LinkedHashSet<String> popupSet = localSettings3.getPopupSet();
                        if (popupSet == null || popupSet.isEmpty()) {
                            LuckyDogLocalSettings localSettings4 = LuckyDogSettingsManager.getLocalSettings();
                            Intrinsics.checkExpressionValueIsNotNull(localSettings4, "LuckyDogSettingsManager.getLocalSettings()");
                            if (TextUtils.isEmpty(localSettings4.getColdPopupSet())) {
                                z2 = true;
                            }
                        }
                    }
                }
            }
            C204946151h.LJI = z2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableDogSettingsDelayRequest: ");
            sb.append(C204946151h.LJI);
            sb.append(" has static settings?: ");
            Intrinsics.checkExpressionValueIsNotNull(LuckyDogSettingsManager.getLocalSettings(), "LuckyDogSettingsManager.getLocalSettings()");
            sb.append(!TextUtils.isEmpty(r0.getStaticSettings()));
            sb.append(", has dynamic settings?: ");
            LuckyDogLocalSettings localSettings5 = LuckyDogSettingsManager.getLocalSettings();
            Intrinsics.checkExpressionValueIsNotNull(localSettings5, "LuckyDogSettingsManager.getLocalSettings()");
            sb.append(true ^ TextUtils.isEmpty(localSettings5.getDynamicSettings()));
            sb.append(" has polling settings?: ");
            LuckyDogLocalSettings localSettings6 = LuckyDogSettingsManager.getLocalSettings();
            Intrinsics.checkExpressionValueIsNotNull(localSettings6, "LuckyDogSettingsManager.getLocalSettings()");
            sb.append(TextUtils.isEmpty(localSettings6.getPollSettingsDg()));
            LuckyDogALog.i("AppLaunchOptimizeManager", StringBuilderCache.release(sb));
            z = C204946151h.LJI;
        }
        if (z) {
            InterfaceC204979152o interfaceC204979152o = new InterfaceC204979152o() { // from class: X.152D
                @Override // X.InterfaceC204979152o
                public final void LIZ() {
                    this.LIZ.postValue("cold_start");
                }
            };
            if (C152N.LIZIZ) {
                interfaceC204979152o.LIZ();
                return;
            } else {
                ((ArrayList) C152N.LIZ).add(interfaceC204979152o);
                return;
            }
        }
        postValue("cold_start");
    }
}
