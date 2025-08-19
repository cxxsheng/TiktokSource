package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005107mY {

    @SerializedName("loading_style")
    public final int LIZ;

    @SerializedName("loading_scene_regex")
    public final List<String> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2005107mY) {
            return CheckNpe.checkEqual(((C2005107mY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoadingConfig:%s,%s", LIZJ());
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2005107mY() {
        this(0, CollectionsKt__CollectionsKt.emptyList());
    }

    public C2005107mY(int i, List<String> loadingSceneRegexs) {
        Intrinsics.checkNotNullParameter(loadingSceneRegexs, "loadingSceneRegexs");
        this.LIZ = i;
        this.LIZIZ = loadingSceneRegexs;
    }
}
