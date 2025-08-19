package X;

import com.google.gson.annotations.SerializedName;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653480PdP {

    @SerializedName("audio_paths")
    public CopyOnWriteArrayList<C653460PdN> LIZ = new CopyOnWriteArrayList<>();

    public final CopyOnWriteArrayList<C653460PdN> LIZIZ() {
        return this.LIZ;
    }

    public final void LIZ() {
        this.LIZ.clear();
    }

    public final void LIZJ(CopyOnWriteArrayList<C653460PdN> copyOnWriteArrayList) {
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<set-?>");
        this.LIZ = copyOnWriteArrayList;
    }
}
