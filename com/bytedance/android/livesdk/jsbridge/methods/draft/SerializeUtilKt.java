package com.bytedance.android.livesdk.jsbridge.methods.draft;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SerializeUtilKt {
    public static final String toJson(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return GsonProtectorUtils.toJson(new Gson(), obj);
    }
}
