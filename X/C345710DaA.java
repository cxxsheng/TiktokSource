package X;

import com.bytedance.android.ad.bridges.utils.BooleanTypeAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345710DaA {
    public static final Gson LIZ;

    static {
        GsonBuilder gsonBuilder = new GsonBuilder();
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "builder.create()");
        LIZ = gsonCreate;
    }
}
