package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.emoji.experiment.FoldScreenConfig;

@SettingsKey("emoji_fold_device_config")
/* renamed from: X.0vI0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740690vI0 {

    @Group(isDefault = true, value = "默认配置")
    public static final FoldScreenConfig LIZ = new FoldScreenConfig();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            com.im.platform.PlatformAbility r2 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r2.getApplication()
            android.content.Context r1 = r0.getApplicationContext()
            X.0vI1 r0 = r2.getApplication()
            boolean r7 = r0.LIZ(r1)
            X.0vI1 r0 = r2.getApplication()
            boolean r6 = r0.LIZJ(r1)
            boolean r5 = com.bytedance.common.utility.DeviceUtils.isFoldableScreenV2(r1)
            java.lang.String r8 = android.os.Build.MODEL
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r8)
            r4 = 1
            if (r0 == 0) goto L95
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.Class<com.ss.android.ugc.aweme.emoji.experiment.FoldScreenConfig> r2 = com.ss.android.ugc.aweme.emoji.experiment.FoldScreenConfig.class
            com.ss.android.ugc.aweme.emoji.experiment.FoldScreenConfig r1 = X.C1740690vI0.LIZ
            java.lang.String r0 = "emoji_fold_device_config"
            java.lang.Object r0 = r3.getValueSafely(r0, r2, r1)
            com.ss.android.ugc.aweme.emoji.experiment.FoldScreenConfig r0 = (com.ss.android.ugc.aweme.emoji.experiment.FoldScreenConfig) r0
            if (r0 == 0) goto L3a
            r1 = r0
        L3a:
            java.util.List r0 = r1.getFoldDevices()
            if (r0 == 0) goto L95
            java.util.Iterator r1 = r0.iterator()
        L44:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L95
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = (java.lang.String) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            boolean r0 = kotlin.text.StringsKt.startsWith(r8, r0, r4)
            if (r0 == 0) goto L44
            r3 = 1
        L5a:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vXq r2 = r0.getLogger()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "FoldScreenUtils-isFoldableDevice, isFoldScreen: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", isHwFoldScreen: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", isFoldScreenV2: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", isInFoldScreenConfig: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.log(r0)
            if (r7 != 0) goto L94
            if (r6 != 0) goto L94
            if (r5 != 0) goto L94
            if (r3 != 0) goto L94
            r4 = 0
        L94:
            return r4
        L95:
            r3 = 0
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740690vI0.LIZ():boolean");
    }
}
