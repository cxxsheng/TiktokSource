package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383111IAo {

    @SerializedName("new_photo_storage_time_gap")
    public final int LIZ;

    @SerializedName("guide_text")
    public final C2383121IAp LIZIZ;

    @SerializedName("auto_dismiss_time")
    public final int LIZJ;

    @SerializedName("no_click_exit_time")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2383111IAo)) {
            return false;
        }
        C2383111IAo c2383111IAo = (C2383111IAo) obj;
        return this.LIZ == c2383111IAo.LIZ && Intrinsics.areEqual(this.LIZIZ, c2383111IAo.LIZIZ) && this.LIZJ == c2383111IAo.LIZJ && this.LIZLLL == c2383111IAo.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C2383121IAp c2383121IAp = this.LIZIZ;
        return ((((i + (c2383121IAp == null ? 0 : c2383121IAp.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(newPhotoStorageTimeGap=");
        sb.append(this.LIZ);
        sb.append(", guideText=");
        sb.append(this.LIZIZ);
        sb.append(", autoDismissTime=");
        sb.append(this.LIZJ);
        sb.append(", noClickExitTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final C2383121IAp LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C2383111IAo() {
        this(300, new C2383121IAp("点击搜索图片", "点击搜图片", "点击搜图"), 7, 10000);
    }

    public C2383111IAo(int i, C2383121IAp c2383121IAp, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = c2383121IAp;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
