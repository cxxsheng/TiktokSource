package cn.everphoto.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EpTemplate implements Serializable {
    public final String logId;
    public final String lokiId;
    public final MergedTemplateItem mergedTemplateItem;
    public final String meta;
    public final MusicEditInfo musicEditInfo;
    public final List<SegmentInfo> segmentInfoS;

    public final String getLogId() {
        return this.logId;
    }

    public final String getLokiId() {
        return this.lokiId;
    }

    public final MergedTemplateItem getMergedTemplateItem() {
        return this.mergedTemplateItem;
    }

    public final String getMeta() {
        return this.meta;
    }

    public final MusicEditInfo getMusicEditInfo() {
        return this.musicEditInfo;
    }

    public final List<SegmentInfo> getSegmentInfoS() {
        return this.segmentInfoS;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpTemplate(mergedTemplateItem=");
        sb.append(this.mergedTemplateItem);
        sb.append(", segmentInfoS=");
        sb.append(this.segmentInfoS);
        sb.append(", musicEditInfo=");
        sb.append(this.musicEditInfo);
        sb.append(", meta=");
        sb.append(this.meta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public EpTemplate(MergedTemplateItem mergedTemplateItem, List<SegmentInfo> segmentInfoS, MusicEditInfo musicEditInfo, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(mergedTemplateItem, "mergedTemplateItem");
        Intrinsics.checkNotNullParameter(segmentInfoS, "segmentInfoS");
        this.mergedTemplateItem = mergedTemplateItem;
        this.segmentInfoS = segmentInfoS;
        this.musicEditInfo = musicEditInfo;
        this.meta = str;
        this.logId = str2;
        this.lokiId = str3;
    }
}
