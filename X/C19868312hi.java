package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19868312hi {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final DistributeType LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19868312hi) {
            return CheckNpe.checkEqual(((C19868312hi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DistributeSceneParam:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final Map<String, String> LIZIZ() {
        boolean z;
        Pair[] pairArr = new Pair[9];
        String originScene = this.LIZ;
        Intrinsics.checkNotNullParameter(originScene, "originScene");
        if (originScene.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String strLIZ = C19868412hj.LIZ();
            if (strLIZ.length() != 0 && originScene.length() >= 2) {
                String strSubstring = originScene.substring(0, 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (!Intrinsics.areEqual(strSubstring, strLIZ)) {
                    String strSubstring2 = originScene.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append(strSubstring2);
                    originScene = StringBuilderCache.release(sb);
                }
            }
        }
        pairArr[0] = new Pair(Scene.SCENE_SERVICE, originScene);
        pairArr[1] = new Pair("location", this.LIZIZ);
        pairArr[2] = new Pair("launch_from", this.LIZJ);
        pairArr[3] = new Pair("entrance_form", this.LIZLLL);
        pairArr[4] = new Pair("enter_from_merge", this.LJ);
        pairArr[5] = new Pair("enter_position", this.LJFF);
        pairArr[6] = new Pair("enter_position", this.LJFF);
        pairArr[7] = new Pair("distribute_type", this.LJI.getTypeName());
        pairArr[8] = new Pair("distribute_auto_fix", "0");
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public C19868312hi(String scene, String location, String launchFrom, String entranceFrom, String enterFromMerge, String enterPosition, DistributeType distributeType) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        Intrinsics.checkNotNullParameter(distributeType, "distributeType");
        this.LIZ = scene;
        this.LIZIZ = location;
        this.LIZJ = launchFrom;
        this.LIZLLL = entranceFrom;
        this.LJ = enterFromMerge;
        this.LJFF = enterPosition;
        this.LJI = distributeType;
    }
}
