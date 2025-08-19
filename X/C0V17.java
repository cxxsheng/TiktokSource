package X;

import X.C0V0Q;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V17, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0V17<T extends C0V0Q> {

    @SerializedName("message")
    public String LIZ;

    @SerializedName("data")
    public T LIZIZ;

    public final T LIZ() {
        return this.LIZIZ;
    }

    public C0V17() {
        this("", null);
    }

    public final boolean LIZIZ() {
        return Intrinsics.areEqual(this.LIZ, "success");
    }

    public C0V17(String str, T t2) {
        this.LIZ = str;
        this.LIZIZ = t2;
    }
}
