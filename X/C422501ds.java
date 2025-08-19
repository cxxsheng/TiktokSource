package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422501ds {

    @SerializedName("push_open")
    public final int LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZIZ;

    @SerializedName("no_disappear")
    public final Boolean LIZJ;

    @SerializedName("suggest_items")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C422501ds)) {
            return false;
        }
        C422501ds c422501ds = (C422501ds) obj;
        return this.LIZ == c422501ds.LIZ && Intrinsics.areEqual(this.LIZIZ, c422501ds.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c422501ds.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c422501ds.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IAuthSuccessRequest(isPushOpen=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", noDisappear=");
        sb.append(this.LIZJ);
        sb.append(", suggestItems=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C422501ds(int i, String scene, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = i;
        this.LIZIZ = scene;
        this.LIZJ = bool;
        this.LIZLLL = str;
    }
}
