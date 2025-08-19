package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653470PdO {

    @SerializedName("midis")
    public CopyOnWriteArrayList<C653630Pde> LIZ = new CopyOnWriteArrayList<>();
    public List<C653970PeC> LIZIZ;

    public final CopyOnWriteArrayList<C653630Pde> LIZIZ() {
        return this.LIZ;
    }

    public final void LIZ() {
        this.LIZ.clear();
    }

    public final void LIZJ(CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.LIZ = copyOnWriteArrayList;
    }
}
