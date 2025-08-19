package com.bytedance.android.ec.ab.opt;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OptSettingManager {
    public static final OptSettingManager INSTANCE = new OptSettingManager();
    public static final List<String> settings = new ArrayList();
    public static final Map<String, String> hitSettings = new LinkedHashMap();
    public static final List<String> dolphin = new ArrayList();
    public static final Map<String, String> hitDolphin = new LinkedHashMap();
    public static final List<String> shopSettings = new ArrayList();
    public static final Map<String, String> hitShopSettings = new LinkedHashMap();
    public static String businessName = "";
    public static int type = -1;

    @JvmStatic
    public static final boolean autoAnalysisChangedConfig() {
        if (type != -1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final <T> T getShopSetting(String key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = type;
        if (i != 0) {
            if (i == 1 && t2 != null && shopSettings.contains(key)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Django >> [OptSettingManager:getShopSetting]: key: ");
                sb.append(key);
                sb.append(", cur: ");
                sb.append(t2);
                sb.append(", default: null");
                System.out.println((Object) StringBuilderCache.release(sb));
                hitShopSettings.put(key, t2.toString());
            }
            return t2;
        }
        if (shopSettings.contains(key)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Django >> [OptSettingManager:getShopSetting]: key: ");
            sb2.append(key);
            sb2.append(", cur: ");
            sb2.append(t2);
            sb2.append(", default: null");
            System.out.println((Object) StringBuilderCache.release(sb2));
            hitShopSettings.put(key, "null");
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final <T> T getHostSettings(String key, T t2, T t3) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = type;
        if (i != 0) {
            if (i == 1 && !Intrinsics.areEqual(t2, t3) && settings.contains(key)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Django >> [OptSettingManager:getHostSettings]: key: ");
                sb.append(key);
                sb.append(", cur: ");
                sb.append(t2);
                sb.append(", default: ");
                sb.append(t3);
                System.out.println((Object) StringBuilderCache.release(sb));
                hitSettings.put(key, String.valueOf(t2));
            }
            return t2;
        }
        if (!Intrinsics.areEqual(t2, t3) && settings.contains(key)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Django >> [OptSettingManager:getHostSettings]: key: ");
            sb2.append(key);
            sb2.append(", cur: ");
            sb2.append(t2);
            sb2.append(", default: ");
            sb2.append(t3);
            System.out.println((Object) StringBuilderCache.release(sb2));
            hitSettings.put(key, String.valueOf(t3));
        }
        return t3;
    }

    @JvmStatic
    public static final <T> T getLiveSetting(String key, T t2, T t3) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = type;
        if (i != 0) {
            if (i == 1 && !Intrinsics.areEqual(t2, t3) && dolphin.contains(key)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Django >> [OptSettingManager:getLiveSetting]: key: ");
                sb.append(key);
                sb.append(", cur: ");
                sb.append(t2);
                sb.append(", default: ");
                sb.append(t3);
                System.out.println((Object) StringBuilderCache.release(sb));
                hitDolphin.put(key, String.valueOf(t2));
            }
            return t2;
        }
        if (!Intrinsics.areEqual(t2, t3) && dolphin.contains(key)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Django >> [OptSettingManager:getLiveSetting]: key: ");
            sb2.append(key);
            sb2.append(", cur: ");
            sb2.append(t2);
            sb2.append(", default: ");
            sb2.append(t3);
            System.out.println((Object) StringBuilderCache.release(sb2));
            hitDolphin.put(key, String.valueOf(t3));
        }
        return t3;
    }

    @JvmStatic
    public static final <T> T getShopSetting(String key, T t2, T t3) {
        Intrinsics.checkNotNullParameter(key, "key");
        int i = type;
        if (i != 0) {
            if (i == 1 && !Intrinsics.areEqual(t2, t3) && shopSettings.contains(key)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Django >> [OptSettingManager:getShopSetting]: key: ");
                sb.append(key);
                sb.append(", cur: ");
                sb.append(t2);
                sb.append(", default: ");
                sb.append(t3);
                System.out.println((Object) StringBuilderCache.release(sb));
                hitShopSettings.put(key, String.valueOf(t2));
            }
            return t2;
        }
        if (!Intrinsics.areEqual(t2, t3) && shopSettings.contains(key)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Django >> [OptSettingManager:getShopSetting]: key: ");
            sb2.append(key);
            sb2.append(", cur: ");
            sb2.append(t2);
            sb2.append(", default: ");
            sb2.append(t3);
            System.out.println((Object) StringBuilderCache.release(sb2));
            hitShopSettings.put(key, String.valueOf(t3));
        }
        return t3;
    }

    @JvmStatic
    public static final void transferToConfig(Map<String, String> hitSettings2, Map<String, String> hitDolphin2, Map<String, String> hitShopSettings2) {
        Intrinsics.checkNotNullParameter(hitSettings2, "hitSettings");
        Intrinsics.checkNotNullParameter(hitDolphin2, "hitDolphin");
        Intrinsics.checkNotNullParameter(hitShopSettings2, "hitShopSettings");
        Map<String, String> map = hitSettings;
        hitSettings2.putAll(map);
        Map<String, String> map2 = hitDolphin;
        hitDolphin2.putAll(map2);
        Map<String, String> map3 = hitShopSettings;
        hitShopSettings2.putAll(map3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Django >> [OptSettingManager:transferToConfig]: hitSettings >> ");
        sb.append(map);
        System.out.println((Object) StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Django >> [OptSettingManager:transferToConfig]: hitDolphin >> ");
        sb2.append(map2);
        System.out.println((Object) StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Django >> [OptSettingManager:transferToConfig]: hitShopSettings >> ");
        sb3.append(map3);
        System.out.println((Object) StringBuilderCache.release(sb3));
    }

    @JvmStatic
    public static final void getFromConfig(String businessName2, int i, List<String> settings2, List<String> dolphin2, List<String> shopSettings2) {
        Intrinsics.checkNotNullParameter(businessName2, "businessName");
        Intrinsics.checkNotNullParameter(settings2, "settings");
        Intrinsics.checkNotNullParameter(dolphin2, "dolphin");
        Intrinsics.checkNotNullParameter(shopSettings2, "shopSettings");
        businessName = businessName2;
        type = i;
        List<String> list = settings;
        list.addAll(settings2);
        List<String> list2 = dolphin;
        list2.addAll(dolphin2);
        List<String> list3 = shopSettings;
        list3.addAll(shopSettings2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Django >> [OptSettingManager:getFromConfig]: ");
        sb.append(businessName);
        sb.append(' ');
        sb.append(type);
        System.out.println((Object) StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Django >> [OptSettingManager:getFromConfig]: settings >> ");
        sb2.append(list);
        System.out.println((Object) StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Django >> [OptSettingManager:getFromConfig]: dolphin >> ");
        sb3.append(list2);
        System.out.println((Object) StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Django >> [OptSettingManager:getFromConfig]: shopSettings >> ");
        sb4.append(list3);
        System.out.println((Object) StringBuilderCache.release(sb4));
    }
}
