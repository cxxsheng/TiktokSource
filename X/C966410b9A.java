package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966410b9A {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("desktop_widget")
    public final C966400b99 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966410b9A)) {
            return false;
        }
        C966410b9A c966410b9A = (C966410b9A) obj;
        return Intrinsics.areEqual(this.LIZ, c966410b9A.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966410b9A.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C966400b99 c966400b99 = this.LIZIZ;
        return iHashCode + (c966400b99 != null ? c966400b99.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FloatTipsRequestBody(scene=");
        sb.append(this.LIZ);
        sb.append(", desktopWidget=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C966410b9A() {
        this(null, null);
    }

    public C966410b9A(String str, C966400b99 c966400b99) {
        this.LIZ = str;
        this.LIZIZ = c966400b99;
    }
}
