package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0AXS, reason: invalid class name */
/* loaded from: classes51.dex */
public abstract class C0AXS {

    @SerializedName("duration_ms")
    public long duration;

    @SerializedName("own_emoji_duration_ms")
    public long extraDuration;

    @IgnoreProtoFieldCheck
    @SerializedName("level")
    public int level;

    @IgnoreProtoFieldCheck
    @SerializedName("offset")
    public long offset;

    @IgnoreProtoFieldCheck
    @SerializedName("offset_start")
    public int offsetStart;

    @IgnoreProtoFieldCheck
    @SerializedName("reshape")
    public boolean reshape;

    @IgnoreProtoFieldCheck
    @SerializedName("reshape_start")
    public Long reshapeStart;

    @IgnoreProtoFieldCheck
    @SerializedName("scale_up")
    public long sizeScale;

    @IgnoreProtoFieldCheck
    @SerializedName("sound_url")
    public String soundUrl;

    @SerializedName("start")
    public long start;

    @IgnoreProtoFieldCheck
    @SerializedName("time_offset")
    public int timeOffset;

    @IgnoreProtoFieldCheck
    @SerializedName("type")
    public int type;

    @IgnoreProtoFieldCheck
    @SerializedName("x")
    public int x;

    @IgnoreProtoFieldCheck
    @SerializedName("y")
    public int y;

    public abstract IImageModel dynamicImage();

    public abstract IImageModel extraDynamicImage();

    public abstract <T extends IImageModel> List<T> resources();

    public boolean isExtraValid() {
        IImageModel iImageModelExtraDynamicImage = extraDynamicImage();
        if (iImageModelExtraDynamicImage != null && iImageModelExtraDynamicImage.isValid()) {
            return true;
        }
        return false;
    }

    public boolean isValid() {
        IImageModel iImageModelDynamicImage = dynamicImage();
        List listResources = resources();
        if (iImageModelDynamicImage == null || !iImageModelDynamicImage.isValid()) {
            if (listResources != null && listResources.size() != 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractEmojiAnim{type=");
        sb.append(this.type);
        sb.append(", level=");
        sb.append(this.level);
        sb.append(", resources=");
        sb.append(resources());
        sb.append(", dynamicImage=");
        sb.append(dynamicImage());
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", start=");
        sb.append(this.start);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", sizeScale=");
        sb.append(this.sizeScale);
        sb.append(", soundUrl=");
        sb.append(this.soundUrl);
        sb.append(", x=");
        sb.append(this.x);
        sb.append(", y=");
        sb.append(this.y);
        sb.append(", timeOffset=");
        sb.append(this.timeOffset);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
