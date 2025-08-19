package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964050b5M {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final List<String> LIZIZ;

    @SerializedName("tab_title")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964050b5M) {
            return CheckNpe.checkEqual(((C964050b5M) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoDetailPageRelatedRecommendExperiment$Config:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C964050b5M() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), "");
    }

    public C964050b5M(boolean z, List<String> scene, String tabTitle) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(tabTitle, "tabTitle");
        this.LIZ = z;
        this.LIZIZ = scene;
        this.LIZJ = tabTitle;
    }
}
