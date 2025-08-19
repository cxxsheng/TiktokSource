package com.bytedance.android.live.broadcastgame.opengame.cloud;

import X.C1475990oP4;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class CloudConstant$Method {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloudConstant$Method[] $VALUES;
    public static final C1475990oP4 Companion;
    public static final CloudConstant$Method DELETE;
    public static final CloudConstant$Method GET;
    public static final CloudConstant$Method HEAD;
    public static final CloudConstant$Method OPTIONS;
    public static final CloudConstant$Method POST;
    public static final CloudConstant$Method PUT;

    public static EnumEntries<CloudConstant$Method> getEntries() {
        return $ENTRIES;
    }

    public static CloudConstant$Method[] values() {
        return (CloudConstant$Method[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0oP4] */
    static {
        CloudConstant$Method cloudConstant$Method = new CloudConstant$Method("GET", 0);
        GET = cloudConstant$Method;
        CloudConstant$Method cloudConstant$Method2 = new CloudConstant$Method("POST", 1);
        POST = cloudConstant$Method2;
        CloudConstant$Method cloudConstant$Method3 = new CloudConstant$Method("PUT", 2);
        PUT = cloudConstant$Method3;
        CloudConstant$Method cloudConstant$Method4 = new CloudConstant$Method("DELETE", 3);
        DELETE = cloudConstant$Method4;
        CloudConstant$Method cloudConstant$Method5 = new CloudConstant$Method("HEAD", 4);
        HEAD = cloudConstant$Method5;
        CloudConstant$Method cloudConstant$Method6 = new CloudConstant$Method("OPTIONS", 5);
        OPTIONS = cloudConstant$Method6;
        CloudConstant$Method[] cloudConstant$MethodArr = {cloudConstant$Method, cloudConstant$Method2, cloudConstant$Method3, cloudConstant$Method4, cloudConstant$Method5, cloudConstant$Method6};
        $VALUES = cloudConstant$MethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudConstant$MethodArr);
        Companion = new Object() { // from class: X.0oP4
        };
    }

    public static CloudConstant$Method valueOf(String str) {
        return (CloudConstant$Method) Enum.valueOf(CloudConstant$Method.class, str);
    }

    public CloudConstant$Method(String str, int i) {
    }
}
