package cn.everphoto.template_panel.model;

import android.os.Parcel;
import android.os.Parcelable;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.SegmentInfo;
import cn.everphoto.model.TemplateResponseItem;
import cn.everphoto.template_panel.model.EpTemplateWrapper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EpTemplateWrapper implements Parcelable {
    public static final Parcelable.Creator<EpTemplateWrapper> CREATOR = new Parcelable.Creator<EpTemplateWrapper>() { // from class: X.0lqx
        @Override // android.os.Parcelable.Creator
        public final EpTemplateWrapper[] newArray(int i) {
            return new EpTemplateWrapper[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EpTemplateWrapper createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            EpTemplate epTemplate = (EpTemplate) parcel.readSerializable();
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new EpTemplateWrapper(epTemplate, string, z, i, z2, parcel.readString());
        }
    };
    public EpTemplate epTemplate;
    public boolean hasReportEvent;
    public boolean isSelected;
    public final String logId;
    public int showType;
    public String title;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.epTemplate);
        dest.writeString(this.title);
        dest.writeInt(this.hasReportEvent ? 1 : 0);
        dest.writeInt(this.showType);
        dest.writeInt(this.isSelected ? 1 : 0);
        dest.writeString(this.logId);
    }

    public final EpTemplate getEpTemplate() {
        return this.epTemplate;
    }

    public final boolean getHasReportEvent() {
        return this.hasReportEvent;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public EpTemplateWrapper() {
        this(null, "", false, 0, false, null);
    }

    public final MergedTemplateItem getMergedTemplateItem() {
        EpTemplate epTemplate = this.epTemplate;
        if (epTemplate != null) {
            return epTemplate.getMergedTemplateItem();
        }
        return null;
    }

    public final String getMeta() {
        String meta;
        EpTemplate epTemplate = this.epTemplate;
        if (epTemplate == null || (meta = epTemplate.getMeta()) == null) {
            return "";
        }
        return meta;
    }

    public final List<SegmentInfo> getSegmentInfoS() {
        EpTemplate epTemplate = this.epTemplate;
        if (epTemplate != null) {
            return epTemplate.getSegmentInfoS();
        }
        return null;
    }

    public final long getId() {
        MergedTemplateItem mergedTemplateItem;
        EpTemplate epTemplate = this.epTemplate;
        if (epTemplate != null && (mergedTemplateItem = epTemplate.getMergedTemplateItem()) != null) {
            return mergedTemplateItem.getTemplateId();
        }
        return -1L;
    }

    public final String getTemplateUrl() {
        MergedTemplateItem mergedTemplateItem;
        TemplateResponseItem cutSameInfo;
        String templateUrl;
        EpTemplate epTemplate = this.epTemplate;
        if (epTemplate == null || (mergedTemplateItem = epTemplate.getMergedTemplateItem()) == null || (cutSameInfo = mergedTemplateItem.getCutSameInfo()) == null || (templateUrl = cutSameInfo.getTemplateUrl()) == null) {
            return "";
        }
        return templateUrl;
    }

    public final String getTemplateVersion() {
        MergedTemplateItem mergedTemplateItem;
        TemplateResponseItem cutSameInfo;
        String templateVersion;
        EpTemplate epTemplate = this.epTemplate;
        if (epTemplate == null || (mergedTemplateItem = epTemplate.getMergedTemplateItem()) == null || (cutSameInfo = mergedTemplateItem.getCutSameInfo()) == null || (templateVersion = cutSameInfo.getTemplateVersion()) == null) {
            return "";
        }
        return templateVersion;
    }

    public final String getCoverUrl() {
        MergedTemplateItem mergedTemplateItem;
        TemplateResponseItem cutSameInfo;
        Video video;
        UrlModel cover;
        String uri;
        EpTemplate epTemplate = this.epTemplate;
        if (epTemplate == null || (mergedTemplateItem = epTemplate.getMergedTemplateItem()) == null || (cutSameInfo = mergedTemplateItem.getCutSameInfo()) == null || (video = cutSameInfo.getVideo()) == null || (cover = video.getCover()) == null || (uri = cover.getUri()) == null) {
            return "";
        }
        return uri;
    }

    public final void setEpTemplate(EpTemplate epTemplate) {
        this.epTemplate = epTemplate;
    }

    public final void setHasReportEvent(boolean z) {
        this.hasReportEvent = z;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public EpTemplateWrapper(EpTemplate epTemplate, String str, boolean z, int i, boolean z2, String str2) {
        this.epTemplate = epTemplate;
        this.title = str;
        this.hasReportEvent = z;
        this.showType = i;
        this.isSelected = z2;
        this.logId = str2;
    }
}
