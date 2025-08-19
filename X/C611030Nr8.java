package X;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611030Nr8 {
    public static final C611170NrM LIZJ = new Object() { // from class: X.0NrM
    };
    public static final Type LIZLLL;
    public static final Gson LJ;

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("expire_time")
    public final Long LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C611030Nr8() {
        this(null, 0L);
    }

    public final long LIZIZ() {
        return C337620D5h.LJII(this.LIZIZ) * 1000;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0NrM] */
    static {
        Type type = new TypeToken<Map<String, ? extends C611030Nr8>>() { // from class: X.0NrD
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        LIZLLL = type;
        LJ = new Gson();
    }

    public C611030Nr8(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
