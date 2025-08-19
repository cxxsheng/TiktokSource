package com.bytedance.android.live.ai.impl.services.scheduling.manager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ServiceError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServiceError[] $VALUES;
    public static final ServiceError ACTIVATION_FAILED;
    public static final ServiceError CONFIGURATION_ERROR;
    public static final ServiceError DEACTIVATION_FAILED;
    public static final ServiceError DEPENDENCY_NOT_AVAILABLE;
    public static final ServiceError DESTRUCTION_FAILED;
    public static final ServiceError INITIALIZATION_FAILED;
    public static final ServiceError INVALID_STATE;
    public static final ServiceError MODEL_LOAD_FAILED;
    public static final ServiceError NETWORK_ERROR;
    public static final ServiceError PERMISSION_DENIED;
    public static final ServiceError RESOURCE_INSUFFICIENT;
    public static final ServiceError UNKNOWN;

    public static EnumEntries<ServiceError> getEntries() {
        return $ENTRIES;
    }

    public static ServiceError[] values() {
        return (ServiceError[]) $VALUES.clone();
    }

    static {
        ServiceError serviceError = new ServiceError("INITIALIZATION_FAILED", 0);
        INITIALIZATION_FAILED = serviceError;
        ServiceError serviceError2 = new ServiceError("ACTIVATION_FAILED", 1);
        ACTIVATION_FAILED = serviceError2;
        ServiceError serviceError3 = new ServiceError("DEACTIVATION_FAILED", 2);
        DEACTIVATION_FAILED = serviceError3;
        ServiceError serviceError4 = new ServiceError("DESTRUCTION_FAILED", 3);
        DESTRUCTION_FAILED = serviceError4;
        ServiceError serviceError5 = new ServiceError("DEPENDENCY_NOT_AVAILABLE", 4);
        DEPENDENCY_NOT_AVAILABLE = serviceError5;
        ServiceError serviceError6 = new ServiceError("RESOURCE_INSUFFICIENT", 5);
        RESOURCE_INSUFFICIENT = serviceError6;
        ServiceError serviceError7 = new ServiceError("MODEL_LOAD_FAILED", 6);
        MODEL_LOAD_FAILED = serviceError7;
        ServiceError serviceError8 = new ServiceError("NETWORK_ERROR", 7);
        NETWORK_ERROR = serviceError8;
        ServiceError serviceError9 = new ServiceError("PERMISSION_DENIED", 8);
        PERMISSION_DENIED = serviceError9;
        ServiceError serviceError10 = new ServiceError("INVALID_STATE", 9);
        INVALID_STATE = serviceError10;
        ServiceError serviceError11 = new ServiceError("CONFIGURATION_ERROR", 10);
        CONFIGURATION_ERROR = serviceError11;
        ServiceError serviceError12 = new ServiceError("UNKNOWN", 11);
        UNKNOWN = serviceError12;
        ServiceError[] serviceErrorArr = {serviceError, serviceError2, serviceError3, serviceError4, serviceError5, serviceError6, serviceError7, serviceError8, serviceError9, serviceError10, serviceError11, serviceError12};
        $VALUES = serviceErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serviceErrorArr);
    }

    public static ServiceError valueOf(String str) {
        return (ServiceError) Enum.valueOf(ServiceError.class, str);
    }

    public ServiceError(String str, int i) {
    }
}
