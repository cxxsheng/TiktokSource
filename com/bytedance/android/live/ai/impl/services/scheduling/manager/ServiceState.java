package com.bytedance.android.live.ai.impl.services.scheduling.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ServiceState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServiceState[] $VALUES;
    public static final ServiceState ACTIVATING;
    public static final ServiceState ACTIVE;
    public static final ServiceState DEACTIVATED;
    public static final ServiceState DEACTIVATING;
    public static final ServiceState DESTROYED;
    public static final ServiceState DESTROYING;
    public static final ServiceState ERROR;
    public static final ServiceState INITIALIZED;
    public static final ServiceState INITIALIZING;
    public static final ServiceState UNINITIALIZED;

    public static EnumEntries<ServiceState> getEntries() {
        return $ENTRIES;
    }

    public static ServiceState[] values() {
        return (ServiceState[]) $VALUES.clone();
    }

    static {
        ServiceState serviceState = new ServiceState("UNINITIALIZED", 0);
        UNINITIALIZED = serviceState;
        ServiceState serviceState2 = new ServiceState("INITIALIZING", 1);
        INITIALIZING = serviceState2;
        ServiceState serviceState3 = new ServiceState("INITIALIZED", 2);
        INITIALIZED = serviceState3;
        ServiceState serviceState4 = new ServiceState("ACTIVATING", 3);
        ACTIVATING = serviceState4;
        ServiceState serviceState5 = new ServiceState("ACTIVE", 4);
        ACTIVE = serviceState5;
        ServiceState serviceState6 = new ServiceState("DEACTIVATING", 5);
        DEACTIVATING = serviceState6;
        ServiceState serviceState7 = new ServiceState("DEACTIVATED", 6);
        DEACTIVATED = serviceState7;
        ServiceState serviceState8 = new ServiceState("DESTROYING", 7);
        DESTROYING = serviceState8;
        ServiceState serviceState9 = new ServiceState("DESTROYED", 8);
        DESTROYED = serviceState9;
        ServiceState serviceState10 = new ServiceState("ERROR", 9);
        ERROR = serviceState10;
        ServiceState[] serviceStateArr = {serviceState, serviceState2, serviceState3, serviceState4, serviceState5, serviceState6, serviceState7, serviceState8, serviceState9, serviceState10};
        $VALUES = serviceStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceStateArr);
    }

    public static ServiceState valueOf(String str) {
        return (ServiceState) Enum.valueOf(ServiceState.class, str);
    }

    public ServiceState(String str, int i) {
    }
}
