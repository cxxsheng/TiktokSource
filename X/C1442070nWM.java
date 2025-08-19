package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442070nWM {

    @SerializedName("mode")
    public LiveMode LIZ = LiveMode.VIDEO;

    @SerializedName("isOldAnchor")
    public boolean LIZIZ = true;

    @SerializedName("items")
    public List<String> LIZJ = new ArrayList();

    public final void LJFF() {
        this.LIZIZ = true;
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final LiveMode LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final void LIZLLL(List<String> list) {
        this.LIZJ = list;
    }

    public final void LJ(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "<set-?>");
        this.LIZ = liveMode;
    }
}
