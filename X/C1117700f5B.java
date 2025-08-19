package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117700f5B {
    public static final C1117700f5B LIZJ = new C1117700f5B("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/widget_guide_cover.png", "widget_guide_cover.png");

    @SerializedName("video_cover_url")
    public final String LIZ;

    @SerializedName("video_name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1117700f5B)) {
            return false;
        }
        C1117700f5B c1117700f5B = (C1117700f5B) obj;
        return Intrinsics.areEqual(this.LIZ, c1117700f5B.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1117700f5B.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideVideoCoverModel(videoPath=");
        sb.append(this.LIZ);
        sb.append(", videoName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1117700f5B() {
        this("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/growth/taskpage/widgetguide/task_page_widget_guide_video/widget_guide_cover.png", "widget_guide_cover.png");
    }

    public C1117700f5B(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
