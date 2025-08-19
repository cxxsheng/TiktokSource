package X;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464360I2t {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.excludeFieldsWithModifiers(128, 8);
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkExpressionValueIsNotNull(gsonCreate, "GsonBuilder()\n        .e…STATIC)\n        .create()");
        LIZ = gsonCreate;
        GsonBuilder gsonBuilder2 = new GsonBuilder();
        gsonBuilder2.disableHtmlEscaping();
        gsonBuilder2.excludeFieldsWithModifiers(128, 8);
        Intrinsics.checkExpressionValueIsNotNull(gsonBuilder2.create(), "GsonBuilder()\n        .d…STATIC)\n        .create()");
    }
}
