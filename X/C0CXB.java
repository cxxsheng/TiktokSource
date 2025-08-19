package X;

import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.voavhs.head.base.GaussianBlurConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXB {

    @SerializedName("video_player_box")
    public final VideoModel LIZ;

    @SerializedName("background_control")
    public final GaussianBlurConfig LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXB)) {
            return false;
        }
        C0CXB c0cxb = (C0CXB) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxb.LIZIZ);
    }

    public final int hashCode() {
        VideoModel videoModel = this.LIZ;
        int iHashCode = (videoModel == null ? 0 : videoModel.hashCode()) * 31;
        GaussianBlurConfig gaussianBlurConfig = this.LIZIZ;
        return iHashCode + (gaussianBlurConfig != null ? gaussianBlurConfig.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodGoodsComment(video=");
        sb.append(this.LIZ);
        sb.append(", backgroundControl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GaussianBlurConfig LIZ() {
        return this.LIZIZ;
    }

    public final VideoModel LIZIZ() {
        return this.LIZ;
    }

    public C0CXB() {
        this(null, null);
    }

    public C0CXB(VideoModel videoModel, GaussianBlurConfig gaussianBlurConfig) {
        this.LIZ = videoModel;
        this.LIZIZ = gaussianBlurConfig;
    }
}
