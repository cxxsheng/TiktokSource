package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20985083w {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("scene_list")
    public final ArrayList<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20985083w)) {
            return false;
        }
        C20985083w c20985083w = (C20985083w) obj;
        return this.LIZ == c20985083w.LIZ && Intrinsics.areEqual(this.LIZIZ, c20985083w.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        return i + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextViewOptSceneConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", sceneList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public C20985083w() {
        this(1, new ArrayList());
    }

    public C20985083w(int i, ArrayList<String> arrayList) {
        this.LIZ = i;
        this.LIZIZ = arrayList;
    }
}
