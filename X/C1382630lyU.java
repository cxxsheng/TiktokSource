package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382630lyU extends C1382710lyc {

    @SerializedName("bundle")
    public final C1382410ly8 LIZIZ;

    public final C1382410ly8 LIZIZ() {
        return this.LIZIZ;
    }

    public C1382630lyU() {
        this("", new C1382410ly8("", -1, "android"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382630lyU(String action, C1382410ly8 bundle) {
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZIZ = bundle;
    }
}
