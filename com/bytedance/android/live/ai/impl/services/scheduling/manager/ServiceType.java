package com.bytedance.android.live.ai.impl.services.scheduling.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ServiceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServiceType[] $VALUES;
    public static final ServiceType AI_ASR;
    public static final ServiceType AI_CV;
    public static final ServiceType AI_NLP;
    public static final ServiceType UNKNOWN;

    public static EnumEntries<ServiceType> getEntries() {
        return $ENTRIES;
    }

    public static ServiceType[] values() {
        return (ServiceType[]) $VALUES.clone();
    }

    static {
        ServiceType serviceType = new ServiceType("AI_ASR", 0);
        AI_ASR = serviceType;
        ServiceType serviceType2 = new ServiceType("AI_CV", 1);
        AI_CV = serviceType2;
        ServiceType serviceType3 = new ServiceType("AI_NLP", 2);
        AI_NLP = serviceType3;
        ServiceType serviceType4 = new ServiceType("UNKNOWN", 3);
        UNKNOWN = serviceType4;
        ServiceType[] serviceTypeArr = {serviceType, serviceType2, serviceType3, serviceType4};
        $VALUES = serviceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceTypeArr);
    }

    public static ServiceType valueOf(String str) {
        return (ServiceType) Enum.valueOf(ServiceType.class, str);
    }

    public ServiceType(String str, int i) {
    }
}
