package X;

import com.bytedance.geckox.gson.BooleanTypeAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345870DaQ {
    public static final C345870DaQ LIZIZ = new C345870DaQ();
    public final Gson LIZ;

    public C345870DaQ() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
        gsonBuilder.registerTypeAdapter(cls, new BooleanTypeAdapter());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkExpressionValueIsNotNull(gsonCreate, "builder.create()");
        this.LIZ = gsonCreate;
    }
}
