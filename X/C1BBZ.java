package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BBZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BBZ {

    @SerializedName("type")
    public final InterfaceC2201071AyU LIZ;

    @SerializedName("text")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final InterfaceC2201071AyU LIZIZ() {
        return this.LIZ;
    }

    public C1BBZ(InterfaceC2201071AyU type, String text) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = type;
        this.LIZIZ = text;
    }
}
