package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447870nfi extends C1447890nfk {

    @SerializedName("gesture_id_list")
    public List<Long> LIZLLL = new ArrayList();

    @SerializedName("effect_ids")
    public List<Long> LJ = new ArrayList();

    @SerializedName("lastInteractEffectMsgArg3")
    public String LJFF = "";

    public final List<Long> LJI() {
        return this.LJ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public final void LJIIIIZZ(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJ = list;
    }

    public final void LJIIIZ(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZLLL = list;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJFF = str;
    }
}
