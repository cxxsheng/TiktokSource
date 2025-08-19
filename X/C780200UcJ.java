package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780200UcJ {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("slide_scene")
    public final int LIZIZ;

    @SerializedName("type")
    public final int LIZJ;

    @SerializedName("factor")
    public final float LIZLLL;

    @SerializedName("duration")
    public final long LJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780200UcJ) {
            return CheckNpe.checkEqual(((C780200UcJ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdSlideSettleDurationConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C780200UcJ() {
        this("", 0, 0, 0.0f, 0L);
    }

    public C780200UcJ(String scene, int i, int i2, float f, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = j;
    }
}
