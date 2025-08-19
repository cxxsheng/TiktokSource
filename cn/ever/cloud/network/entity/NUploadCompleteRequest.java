package cn.ever.cloud.network.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NUploadCompleteRequest {
    public static final Companion Companion = new Companion();

    @SerializedName("created_at_utc")
    public final Long createdAtUtc;

    @SerializedName("duration")
    public final Long duration;

    @SerializedName("height")
    public final Long height;

    @SerializedName("ios_id")
    public final String iosId;

    @SerializedName("latitude")
    public final Double latitude;

    @SerializedName("live_photo_md5")
    public final String livePhotoMd5;

    @SerializedName("longitude")
    public final Double longitude;

    @SerializedName("md5")
    public final String md5;

    @SerializedName("orientation")
    public final Long orientation;

    @SerializedName("predefine_album_edit")
    public final Boolean predefineAlbumEdit;

    @SerializedName("preview")
    public final String preview;

    @SerializedName("source_path")
    public final String sourcePath;

    @SerializedName("tag")
    public final Long tag;

    @SerializedName("tag_added_at_utc")
    public final Long tagAddedAtUtc;

    @SerializedName("tag_link")
    public final Long tagLink;

    @SerializedName("taken_utc")
    public final Long takenUtc;

    @SerializedName("width")
    public final Long width;

    public static final class Companion {
    }

    public final Long getCreatedAtUtc() {
        return this.createdAtUtc;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Long getHeight() {
        return this.height;
    }

    public final String getIosId() {
        return this.iosId;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final String getLivePhotoMd5() {
        return this.livePhotoMd5;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final Long getOrientation() {
        return this.orientation;
    }

    public final Boolean getPredefineAlbumEdit() {
        return this.predefineAlbumEdit;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getSourcePath() {
        return this.sourcePath;
    }

    public final Long getTag() {
        return this.tag;
    }

    public final Long getTagAddedAtUtc() {
        return this.tagAddedAtUtc;
    }

    public final Long getTagLink() {
        return this.tagLink;
    }

    public final Long getTakenUtc() {
        return this.takenUtc;
    }

    public final Long getWidth() {
        return this.width;
    }

    public NUploadCompleteRequest(String md5, Long l, Long l2, String str, Long l3, Long l4, Long l5, Double d, Double d2, Long l6, String str2, String str3, Long l7, Long l8, Long l9, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.md5 = md5;
        this.takenUtc = l;
        this.createdAtUtc = l2;
        this.sourcePath = str;
        this.width = l3;
        this.height = l4;
        this.orientation = l5;
        this.latitude = d;
        this.longitude = d2;
        this.duration = l6;
        this.preview = str2;
        this.iosId = str3;
        this.tag = l7;
        this.tagLink = l8;
        this.tagAddedAtUtc = l9;
        this.livePhotoMd5 = str4;
        this.predefineAlbumEdit = bool;
    }
}
