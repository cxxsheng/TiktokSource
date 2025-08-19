package com.bytedance.android.ec.core.kmp;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.kmp.shopping.host.ab.IECABService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SettingImpl implements IECABService {
    public static volatile SettingImpl LIZ;

    public static SettingImpl LJJLIIJ() {
        if (LIZ == null) {
            synchronized (SettingImpl.class) {
                if (LIZ == null) {
                    LIZ = new SettingImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.kmp.shopping.host.ab.IECABService
    public final boolean LJJJ(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("ec_live_enable_pop_card_preload", boolValueOf);
        if (liveSettingsValue != 0) {
            boolValueOf = liveSettingsValue;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.kmp.shopping.host.ab.IECABService
    public final float LJJLIIIIJ(float f) {
        Float fValueOf = Float.valueOf(f);
        Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("ec_live_enable_pop_card_preload", fValueOf);
        if (liveSettingsValue != 0) {
            fValueOf = liveSettingsValue;
        }
        return fValueOf.floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.kmp.shopping.host.ab.IECABService
    public final long LJJLIIIJ(long j) {
        Long lValueOf = Long.valueOf(j);
        Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("ec_live_enable_pop_card_preload", lValueOf);
        if (liveSettingsValue != 0) {
            lValueOf = liveSettingsValue;
        }
        return lValueOf.longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.kmp.shopping.host.ab.IECABService
    public final int LJJLIIIJJI(int i) {
        Integer numValueOf = Integer.valueOf(i);
        Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("ec_live_enable_pop_card_preload", numValueOf);
        if (liveSettingsValue != 0) {
            numValueOf = liveSettingsValue;
        }
        return numValueOf.intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.kmp.shopping.host.ab.IECABService
    public final String LJJLIIIJJIZ(String defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("ec_live_enable_pop_card_preload", defaultValue);
        if (liveSettingsValue != 0) {
            defaultValue = liveSettingsValue;
        }
        return defaultValue;
    }
}
