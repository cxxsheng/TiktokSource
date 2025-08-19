package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.global.config.settings.pojo.SideBarCaption;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20303914Py {

    @SerializedName("capsule_text")
    public final String LIZ;

    @SerializedName("side_bar_caption")
    public final SideBarCaption LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20303914Py)) {
            return false;
        }
        C20303914Py c20303914Py = (C20303914Py) obj;
        return Intrinsics.areEqual(this.LIZ, c20303914Py.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20303914Py.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SideBarCaption sideBarCaption = this.LIZIZ;
        return iHashCode + (sideBarCaption != null ? sideBarCaption.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityStageData(capsuleText=");
        sb.append(this.LIZ);
        sb.append(", sideBarCaption=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final SideBarCaption LIZIZ() {
        return this.LIZIZ;
    }

    public C20303914Py() {
        this(null, null);
    }

    public C20303914Py(String str, SideBarCaption sideBarCaption) {
        this.LIZ = str;
        this.LIZIZ = sideBarCaption;
    }
}
