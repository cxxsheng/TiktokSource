package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0iqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262390iqY {

    @SerializedName("time_interval")
    public int LIZ;

    @SerializedName("bytes")
    public int LIZLLL;

    @SerializedName("objects")
    public int LJ;

    @SerializedName("gc_type")
    public List<Integer> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("gc_cause")
    public List<Integer> LIZJ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJFF = "gc";

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZ;
    }
}
