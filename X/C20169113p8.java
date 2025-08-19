package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20169113p8 {

    @SerializedName("exit")
    public final float LIZ;

    @SerializedName("min_vv")
    public final int LIZIZ;

    @SerializedName("exit_service")
    public final String LIZJ;

    @SerializedName("ramin_count")
    public final int LIZLLL;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJ;

    @SerializedName("only_normal_video")
    public final int LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20169113p8) {
            return CheckNpe.checkEqual(((C20169113p8) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckExitAppFeedReplaceConfigBean:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C20169113p8() {
        this(0.8f, 3, "smart_app_exit_predict", 0, "exit_app_feed_replace", 0);
    }

    public C20169113p8(float f, int i, String exitService, int i2, String scene, int i3) {
        Intrinsics.checkNotNullParameter(exitService, "exitService");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = exitService;
        this.LIZLLL = i2;
        this.LJ = scene;
        this.LJFF = i3;
    }
}
