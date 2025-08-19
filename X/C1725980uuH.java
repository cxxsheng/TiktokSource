package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uuH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725980uuH {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("duration")
    public final Long LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final ArrayList<String> LIZJ;

    @SerializedName("dimension")
    public final String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return Intrinsics.areEqual("conversation", this.LIZLLL);
    }

    public final long LIZIZ() {
        long jLongValue;
        Long l = this.LIZIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return jLongValue * 60 * 1000;
    }

    public final boolean LJ() {
        Long l;
        ArrayList<String> arrayList;
        if (!IMExtensionsKt.isNonNullOrEmpty(this.LIZ) || (l = this.LIZIZ) == null || l.longValue() <= 0 || (arrayList = this.LIZJ) == null || !(!arrayList.isEmpty()) || !IMExtensionsKt.isNonNullOrEmpty(this.LIZLLL)) {
            return false;
        }
        return true;
    }
}
