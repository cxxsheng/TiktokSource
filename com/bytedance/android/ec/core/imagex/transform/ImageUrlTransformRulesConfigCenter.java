package com.bytedance.android.ec.core.imagex.transform;

import X.C1886380z4z;
import X.C317470CPu;
import X.C336040Czf;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ImageUrlTransformRulesConfigCenter {
    public static final ImageUrlTransformRulesConfigCenter LIZ = new ImageUrlTransformRulesConfigCenter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImageUrlTransformRulesConfigCenter$defaultTransformFixedWidthOptions$2) new Function0<int[]>() { // from class: com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter$defaultTransformFixedWidthOptions$2
        /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ int[] invoke() {
            /*
                r10 = this;
                java.lang.String r7 = "1"
                java.lang.String r6 = "java/lang/Throwable"
                java.lang.String r5 = "inv1"
                java.lang.String r4 = "c.b.a.e.co.ima2.tra5.ImageUrlTransformRulesConfigCenter$defaultTransformFixedWidthOptions$2"
                r3 = 0
                r9 = 0
                java.lang.String r8 = "ec_image_url_transform_width_options"
                java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> La1
                r2.<init>()     // Catch: java.lang.Throwable -> La1
                boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L40
                if (r0 == 0) goto L2d
                com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L40
                java.lang.Class<java.util.HashMap> r1 = java.util.HashMap.class
                boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L40
                java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r8, r1, r2, r0)     // Catch: java.lang.Throwable -> L40
                if (r0 != 0) goto L28
                kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L40
            L28:
                java.lang.Object r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r8, r0, r2)     // Catch: java.lang.Throwable -> L40
                goto L3e
            L2d:
                com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L40
                java.lang.Class<java.util.HashMap> r1 = java.util.HashMap.class
                boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L40
                java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r8, r1, r2, r0)     // Catch: java.lang.Throwable -> L40
                if (r0 != 0) goto L3e
                kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L40
            L3e:
                r2 = r0
                goto L44
            L40:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> La1
            L44:
                java.util.HashMap r2 = (java.util.HashMap) r2     // Catch: java.lang.Throwable -> La1
                java.lang.String r0 = "fixed_width_options"
                java.lang.Object r1 = r2.get(r0)     // Catch: java.lang.Throwable -> La1
                boolean r0 = r1 instanceof java.util.List     // Catch: java.lang.Throwable -> La1
                if (r0 == 0) goto L53
                java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> La1
                goto L54
            L53:
                r1 = r9
            L54:
                if (r1 == 0) goto L8d
                boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> La1
                r0 = r0 ^ 1
                if (r0 != 0) goto L5f
                r1 = r9
            L5f:
                if (r1 == 0) goto L8d
                java.util.ArrayList r8 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La1
                r0 = 10
                int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Throwable -> La1
                r8.<init>(r0)     // Catch: java.lang.Throwable -> La1
                java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> La1
            L70:
                boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> La1
                if (r0 == 0) goto L8f
                java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> La1
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.Number"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> La1
                java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> La1
                int r0 = r1.intValue()     // Catch: java.lang.Throwable -> La1
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> La1
                r8.add(r0)     // Catch: java.lang.Throwable -> La1
                goto L70
            L8d:
                r1 = r9
                goto L9d
            L8f:
                java.lang.Integer[] r0 = new java.lang.Integer[r3]     // Catch: java.lang.Throwable -> La1
                java.lang.Object[] r0 = r8.toArray(r0)     // Catch: java.lang.Throwable -> La1
                java.lang.Integer[] r0 = (java.lang.Integer[]) r0     // Catch: java.lang.Throwable -> La1
                if (r0 == 0) goto L8d
                int[] r1 = kotlin.collections.ArraysKt.toIntArray(r0)     // Catch: java.lang.Throwable -> La1
            L9d:
                kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> La1
                goto Lac
            La1:
                r0 = move-exception
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
                kotlin.Result.m1866constructorimpl(r1)
            Lac:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                if (r0 == 0) goto Lb3
                r1 = r9
            Lb3:
                int[] r1 = (int[]) r1
                if (r1 == 0) goto Lc0
                int r0 = r1.length
                if (r0 != 0) goto Lbb
                r3 = 1
            Lbb:
                r0 = r3 ^ 1
                if (r0 == 0) goto Lc0
                return r1
            Lc0:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter$defaultTransformFixedWidthOptions$2.invoke():java.lang.Object");
        }
    });
    public static final ImageUrlTransformRulesConfig LIZJ = new ImageUrlTransformRulesConfig();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((ImageUrlTransformRulesConfigCenter$configKeyFinder$2) new Function0<ConfigKeyFinder>() { // from class: com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter$configKeyFinder$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ImageUrlTransformRulesConfigCenter.ConfigKeyFinder invoke() {
            Object shopSetting;
            Object configKeyFinder = new ImageUrlTransformRulesConfigCenter.ConfigKeyFinder();
            if (!C336040Czf.LIZ()) {
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj = ExperimentEntityUtiilKt.setting("ec_image_url_transform_setting_map", ImageUrlTransformRulesConfigCenter.ConfigKeyFinder.class, configKeyFinder, Setting.INSTANCE.isSticky());
                        if (obj == null) {
                            Intrinsics.throwNpe();
                        }
                        configKeyFinder = OptSettingManager.getShopSetting("ec_image_url_transform_setting_map", obj, configKeyFinder);
                    } else {
                        shopSetting = ExperimentEntityUtiilKt.setting("ec_image_url_transform_setting_map", ImageUrlTransformRulesConfigCenter.ConfigKeyFinder.class, configKeyFinder, Setting.INSTANCE.isSticky());
                        if (shopSetting == null) {
                            Intrinsics.throwNpe();
                        }
                        configKeyFinder = shopSetting;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.tra5.ImageUrlTransformRulesConfigCenter$configKeyFinder$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                try {
                    shopSetting = C336040Czf.LIZLLL.get("ec_image_url_transform_setting_map");
                    if (shopSetting == null || !(shopSetting instanceof ImageUrlTransformRulesConfigCenter.ConfigKeyFinder)) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_url_transform_setting_map", ImageUrlTransformRulesConfigCenter.ConfigKeyFinder.class, configKeyFinder, Setting.INSTANCE.isSticky());
                                if (obj2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting = OptSettingManager.getShopSetting("ec_image_url_transform_setting_map", obj2, configKeyFinder);
                            } else {
                                shopSetting = ExperimentEntityUtiilKt.setting("ec_image_url_transform_setting_map", ImageUrlTransformRulesConfigCenter.ConfigKeyFinder.class, configKeyFinder, Setting.INSTANCE.isSticky());
                                if (shopSetting == null) {
                                    Intrinsics.throwNpe();
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ima2.tra5.ImageUrlTransformRulesConfigCenter$configKeyFinder$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            shopSetting = configKeyFinder;
                        }
                        C336040Czf.LIZLLL.put("ec_image_url_transform_setting_map", shopSetting);
                    }
                    configKeyFinder = shopSetting;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.tra5.ImageUrlTransformRulesConfigCenter$configKeyFinder$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return (ImageUrlTransformRulesConfigCenter.ConfigKeyFinder) configKeyFinder;
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((ImageUrlTransformRulesConfigCenter$defaultConfig$2) new Function0<ImageUrlTransformRulesConfig>() { // from class: com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter$defaultConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ImageUrlTransformRulesConfig invoke() {
            Object shopSetting = ImageUrlTransformRulesConfigCenter.LIZJ;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_url_transform_rules_default", ImageUrlTransformRulesConfig.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_image_url_transform_rules_default", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_url_transform_rules_default", ImageUrlTransformRulesConfig.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.tra5.ImageUrlTransformRulesConfigCenter$defaultConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ImageUrlTransformRulesConfig imageUrlTransformRulesConfig = (ImageUrlTransformRulesConfig) shopSetting;
            imageUrlTransformRulesConfig.setName("ec_image_url_transform_rules_default");
            return imageUrlTransformRulesConfig;
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ImageUrlTransformRulesConfigCenter$configMap$2) new Function0<Map<String, ImageUrlTransformRulesConfig>>() { // from class: com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter$configMap$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ImageUrlTransformRulesConfig> invoke() {
            return new LinkedHashMap();
        }
    });

    public static final class ConfigKeyFinder implements Serializable {
        public static final C317470CPu Companion = new Object() { // from class: X.0CPu
        };
        public static final long serialVersionUID = 1;

        @SerializedName("block_map")
        public Map<String, String> blockMap;

        @SerializedName("setting_map")
        public Map<String, String> settingMap;

        public final Map<String, String> getBlockMap() {
            return this.blockMap;
        }

        public final Map<String, String> getSettingMap() {
            return this.settingMap;
        }

        public final void setBlockMap(Map<String, String> map) {
            this.blockMap = map;
        }

        public final void setSettingMap(Map<String, String> map) {
            this.settingMap = map;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[PHI: r1
          0x0082: PHI (r1v10 java.lang.String) = (r1v9 java.lang.String), (r1v11 java.lang.String) binds: [B:30:0x0080, B:26:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String keyOf(X.C1886380z4z r8) {
            /*
                r7 = this;
                java.lang.String r0 = "callerContext"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                r8.getClass()
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = r8.LIZ
                r1.append(r0)
                r0 = 95
                r1.append(r0)
                java.lang.String r0 = r8.LIZIZ
                r1.append(r0)
                java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r4 = r8.LIZ
                boolean r0 = kotlin.text.StringsKt.isBlank(r4)
                java.lang.String r3 = "ec_image_url_transform_rules_default"
                java.lang.String r2 = "setting_key"
                if (r0 != 0) goto Ld4
                java.lang.String r0 = "ec_default"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                if (r0 != 0) goto Ld4
                java.util.Map<java.lang.String, java.lang.String> r0 = r7.blockMap
                r6 = 1
                if (r0 == 0) goto L4d
                boolean r0 = r0.containsKey(r4)
                if (r0 != r6) goto L4d
                r0 = 1
            L3f:
                r1 = 0
                if (r0 != 0) goto L4c
                java.util.Map<java.lang.String, java.lang.String> r0 = r7.blockMap
                if (r0 == 0) goto L4f
                boolean r0 = r0.containsKey(r5)
                if (r0 != r6) goto L4f
            L4c:
                return r1
            L4d:
                r0 = 0
                goto L3f
            L4f:
                com.bytedance.android.ec.core.imagex.ImageExperiments r0 = com.bytedance.android.ec.core.imagex.ImageExperiments.LIZ
                r0.getClass()
                kotlin.Lazy r0 = com.bytedance.android.ec.core.imagex.ImageExperiments.LIZLLL
                java.lang.Object r6 = r0.getValue()
                java.util.HashMap r6 = (java.util.HashMap) r6
                boolean r0 = r6.isEmpty()
                r0 = r0 ^ 1
                if (r0 == 0) goto L8e
                java.lang.Object r1 = r6.get(r5)
                boolean r0 = r1 instanceof java.lang.String
                if (r0 == 0) goto L76
                java.lang.String r1 = (java.lang.String) r1
                if (r1 == 0) goto L76
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                if (r0 == 0) goto L82
            L76:
                java.lang.Object r1 = r6.get(r4)
                boolean r0 = r1 instanceof java.lang.String
                if (r0 == 0) goto L8e
                java.lang.String r1 = (java.lang.String) r1
                if (r1 == 0) goto L8e
            L82:
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                if (r0 != 0) goto L8e
                java.lang.String r0 = "abtest_key"
                r8.LJFF(r1, r0)
                return r1
            L8e:
                java.util.Map<java.lang.String, java.lang.String> r0 = r7.settingMap
                if (r0 == 0) goto Ld0
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Ld0
                java.util.Map<java.lang.String, java.lang.String> r0 = r7.settingMap
                if (r0 == 0) goto Lb2
                java.lang.Object r1 = r0.get(r5)
                java.lang.String r1 = (java.lang.String) r1
                if (r1 == 0) goto Lb2
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                r0 = r0 ^ 1
                if (r0 == 0) goto Lb2
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                if (r0 == 0) goto Lc6
            Lb2:
                java.util.Map<java.lang.String, java.lang.String> r0 = r7.settingMap
                if (r0 == 0) goto Ld0
                java.lang.Object r1 = r0.get(r4)
                java.lang.String r1 = (java.lang.String) r1
                if (r1 == 0) goto Ld0
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                r0 = r0 ^ 1
                if (r0 == 0) goto Ld0
            Lc6:
                boolean r0 = kotlin.text.StringsKt.isBlank(r1)
                if (r0 != 0) goto Ld0
                r8.LJFF(r1, r2)
                return r1
            Ld0:
                r8.LJFF(r3, r2)
                return r3
            Ld4:
                r8.LJFF(r3, r2)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.transform.ImageUrlTransformRulesConfigCenter.ConfigKeyFinder.keyOf(X.0z4z):java.lang.String");
        }
    }

    public static ImageUrlTransformRulesConfig LIZ(C1886380z4z c1886380z4z) {
        boolean z;
        ImageUrlTransformRulesConfig imageUrlTransformRulesConfig = (ImageUrlTransformRulesConfig) LJ.getValue();
        if (c1886380z4z == null) {
            return imageUrlTransformRulesConfig;
        }
        String strKeyOf = ((ConfigKeyFinder) LIZLLL.getValue()).keyOf(c1886380z4z);
        if (strKeyOf != null && !StringsKt__StringsKt.isBlank(strKeyOf)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (Intrinsics.areEqual(strKeyOf, "ec_image_url_transform_rules_default")) {
            return imageUrlTransformRulesConfig;
        }
        ImageUrlTransformRulesConfig imageUrlTransformRulesConfig2 = (ImageUrlTransformRulesConfig) ((Map) LJFF.getValue()).get(strKeyOf);
        if (imageUrlTransformRulesConfig2 == null) {
            Object shopSetting = LIZJ;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting(strKeyOf, ImageUrlTransformRulesConfig.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting(strKeyOf, obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting(strKeyOf, ImageUrlTransformRulesConfig.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.tra5.ima101", "finw", "java/lang/Throwable", ProfileManager.VERSION);
            }
            imageUrlTransformRulesConfig2 = (ImageUrlTransformRulesConfig) shopSetting;
            Map map = (Map) LJFF.getValue();
            imageUrlTransformRulesConfig2.setName(strKeyOf);
            map.put(strKeyOf, imageUrlTransformRulesConfig2);
        }
        if (!(!Intrinsics.areEqual(imageUrlTransformRulesConfig2, LIZJ))) {
            return null;
        }
        return imageUrlTransformRulesConfig2;
    }
}
