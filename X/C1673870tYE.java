package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673870tYE {

    @SerializedName("open")
    public boolean LIZ;

    @SerializedName("affect_scene")
    public String LIZIZ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C1673870tYE() {
        this.LIZIZ = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1673870tYE(boolean z, String affectScene) {
        this();
        Intrinsics.checkNotNullParameter(affectScene, "affectScene");
        this.LIZ = z;
        this.LIZIZ = affectScene;
    }
}
