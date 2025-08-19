package com.bytedance.android.annie.bridge.method.permission;

import X.C1518560pVj;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes26.dex */
public enum Permission {
    CAMERA(CollectionsKt__CollectionsJVMKt.listOf("android.permission.CAMERA")),
    MICROPHONE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.RECORD_AUDIO")),
    PHOTOALBUM(CollectionsKt__CollectionsKt.emptyList()),
    READ_PHOTOALBUM(CollectionsKt__CollectionsKt.emptyList()),
    WRITE_PHOTOALBUM(CollectionsKt__CollectionsKt.emptyList()),
    VIBRATE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.VIBRATE")),
    CALENDAR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"})),
    READ_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CALENDAR")),
    WRITE_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_CALENDAR")),
    NOTIFICATION(CollectionsKt__CollectionsJVMKt.listOf("")),
    LOCATION(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})),
    UNKNOWN(CollectionsKt__CollectionsJVMKt.listOf(null));

    public static final C1518560pVj Companion = new C1518560pVj();
    public final List<String> permission;

    public final List<String> getPermission() {
        return this.permission;
    }

    Permission(List list) {
        this.permission = list;
    }
}
