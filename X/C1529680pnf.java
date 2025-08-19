package X;

import com.bytedance.forest.model.GeckoConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0pnf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529680pnf {
    public static final GeckoConfig LIZ(com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig geckoConfig, String appId, String appVersion, String did, String region) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(geckoConfig, "<this>");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(region, "region");
        String accessKey = geckoConfig.getAccessKey();
        String offlineDir = geckoConfig.getOfflineDir();
        boolean zIsRelativePath = geckoConfig.isRelativePath();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(appId);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        return new GeckoConfig(jLongValue, accessKey, offlineDir, appVersion, did, region, zIsRelativePath);
    }
}
