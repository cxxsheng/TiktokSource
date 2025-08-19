package X;

import cn.everphoto.core.cvinfo.logic.recommend.SegmentInfoBean;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.MusicEditInfo;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lr2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378010lr2 {

    @SerializedName("segment_infos")
    public final List<SegmentInfoBean> LIZ;

    @SerializedName("base_info")
    public final MergedTemplateItem LIZIZ;

    @SerializedName(MetaBox.TYPE)
    public final String LIZJ;

    @SerializedName("music_edit_info")
    public final MusicEditInfo LIZLLL;

    public final MergedTemplateItem LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final MusicEditInfo LIZJ() {
        return this.LIZLLL;
    }

    public final List<SegmentInfoBean> LIZLLL() {
        return this.LIZ;
    }

    public C1378010lr2(List<SegmentInfoBean> segmentInfos, MergedTemplateItem mergedTemplateItem, String str, MusicEditInfo musicEditInfo) {
        Intrinsics.checkNotNullParameter(segmentInfos, "segmentInfos");
        Intrinsics.checkNotNullParameter(mergedTemplateItem, "mergedTemplateItem");
        this.LIZ = segmentInfos;
        this.LIZIZ = mergedTemplateItem;
        this.LIZJ = str;
        this.LIZLLL = musicEditInfo;
    }
}
