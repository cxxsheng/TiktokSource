package X;

import com.bytedance.android.ug.expore.widget.minigame.GamePromotion;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C425901eQ {

    @SerializedName("game")
    public final List<GamePromotion> LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C425901eQ) {
            return CheckNpe.checkEqual(((C425901eQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetPromotionInfoReq:%s,%s", LIZ());
    }

    public C425901eQ() {
        this(CollectionsKt__CollectionsKt.emptyList(), 0);
    }

    public C425901eQ(List<GamePromotion> games, int i) {
        Intrinsics.checkNotNullParameter(games, "games");
        this.LIZ = games;
        this.LIZIZ = i;
    }
}
