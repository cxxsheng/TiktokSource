package com.bytedance.android.live.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ImageModel extends FlexModelBase<IImageModel> implements Parcelable, IImageModel {
    public static final Parcelable.Creator<ImageModel> CREATOR = new Parcelable.Creator<ImageModel>() { // from class: X.0AQa
        @Override // android.os.Parcelable.Creator
        public final ImageModel[] newArray(int i) {
            return new ImageModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageModel createFromParcel(Parcel parcel) {
            return new ImageModel(parcel);
        }
    };

    @SerializedName("avg_color")
    public String avgColor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Content content;

    @SerializedName("height")
    public int height;
    public String iconStub;

    @SerializedName("image_type")
    public int imageType;

    @SerializedName("is_animated")
    public boolean isAnimated;
    public boolean isFeedCandidate;
    public boolean isLoaded;
    public boolean isMonitored;
    public boolean isNinePatch;
    public boolean isResizableImg;

    @SerializedName("uri")
    public String mUri;

    @SerializedName("url_list")
    public List<String> mUrls;

    @SerializedName("open_web_url")
    public String schema;

    @SerializedName("width")
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class Content extends FlexModelBase<IImageModel.IContent> implements Parcelable, IImageModel.IContent {
        public static final Parcelable.Creator<Content> CREATOR = new Parcelable.Creator<Content>() { // from class: X.0AQY
            @Override // android.os.Parcelable.Creator
            public final ImageModel.Content[] newArray(int i) {
                return new ImageModel.Content[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ImageModel.Content createFromParcel(Parcel parcel) {
                return new ImageModel.Content(parcel);
            }
        };

        @SerializedName("alternative_text")
        public String accessibilityText;

        @SerializedName("font_color")
        public String fontColor;

        @SerializedName("level")
        public long level;

        @SerializedName("name")
        public String name;

        @Override // android.os.Parcelable, com.bytedance.android.live.api.IImageModel.IContent
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public String getFontColor() {
            return this.fontColor;
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public long getLevel() {
            return this.level;
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public String getName() {
            return this.name;
        }

        public Content() {
            super(IImageModel.IContent.class);
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public void setAccessibilityText(String str) {
            this.accessibilityText = str;
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public void setFontColor(String str) {
            this.fontColor = str;
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public void setLevel(long j) {
            this.level = j;
        }

        @Override // com.bytedance.android.live.api.IImageModel.IContent
        public void setName(String str) {
            this.name = str;
        }

        public Content(Parcel parcel) {
            super(IImageModel.IContent.class);
            this.name = parcel.readString();
            this.fontColor = parcel.readString();
            this.level = parcel.readLong();
            this.accessibilityText = parcel.readString();
        }

        public static boolean isValid(Content content) {
            if (content != null && !TextUtils.isEmpty(content.getName()) && !TextUtils.isEmpty(content.getFontColor())) {
                return true;
            }
            return false;
        }

        @Override // android.os.Parcelable, com.bytedance.android.live.api.IImageModel.IContent
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.name);
            parcel.writeString(this.fontColor);
            parcel.writeLong(this.level);
            parcel.writeString(this.accessibilityText);
        }
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public String getAvgColor() {
        return this.avgColor;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public int getHeight() {
        return this.height;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public String getIconStub() {
        return this.iconStub;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName(MiPushMessage.KEY_CONTENT)
    public Content getImageContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName("image_type")
    public int getImageType() {
        return this.imageType;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName("open_web_url")
    public String getSchema() {
        return this.schema;
    }

    @Override // com.bytedance.android.live.api.IImageModel, com.bytedance.android.live.api.IImageModelBase
    @SerializedName("uri")
    public String getUri() {
        return this.mUri;
    }

    @Override // com.bytedance.android.live.api.IImageModel, com.bytedance.android.live.api.IImageModelBase
    @SerializedName("url_list")
    public List<String> getUrls() {
        return this.mUrls;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public int getWidth() {
        return this.width;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName("is_animated")
    public boolean isAnimated() {
        return this.isAnimated;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public boolean isFeedCandidate() {
        return this.isFeedCandidate;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public boolean isLoaded() {
        return this.isLoaded;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public boolean isMonitored() {
        return this.isMonitored;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public boolean isResizableImg() {
        return this.isResizableImg;
    }

    public ImageModel copy() {
        return fromJson(toJsonString(this));
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public boolean isValid() {
        List<String> list = this.mUrls;
        if (list != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return hash(this.avgColor, this.mUri, this.mUrls, Integer.valueOf(this.width), Integer.valueOf(this.height));
    }

    public ImageModel() {
        super(IImageModel.class);
        this.mUrls = new ArrayList();
        this.isNinePatch = false;
        this.isResizableImg = false;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public String toString() {
        StringBuilder sb = new StringBuilder("{\"uri\":\"");
        String str = this.mUri;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\",\"image_type\":\"");
        String str3 = this.schema;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        sb.append("\",\"url_list\":[");
        List<String> list = this.mUrls;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append("\"");
                sb.append(this.mUrls.get(i));
                sb.append("\"");
                if (i != size - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        sb.append("]}");
        return sb.toString();
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName("is_animated")
    public void setAnimated(boolean z) {
        this.isAnimated = z;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public void setAvgColor(String str) {
        this.avgColor = str;
    }

    public void setFeedCandidate(boolean z) {
        this.isFeedCandidate = z;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public void setHeight(int i) {
        this.height = i;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public void setIconStub(String str) {
        this.iconStub = str;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName("image_type")
    public void setImageType(int i) {
        this.imageType = i;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public void setIsResizableImg(boolean z) {
        this.isResizableImg = z;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public void setLoaded(boolean z) {
        this.isLoaded = z;
    }

    public void setMonitored(boolean z) {
        this.isMonitored = z;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName("open_web_url")
    public void setSchema(String str) {
        this.schema = str;
    }

    @Override // com.bytedance.android.live.api.IImageModel, com.bytedance.android.live.api.IImageModelBase
    @SerializedName("uri")
    public void setUri(String str) {
        this.mUri = str;
    }

    @Override // com.bytedance.android.live.api.IImageModel, com.bytedance.android.live.api.IImageModelBase
    @SerializedName("url_list")
    public void setUrls(List<String> list) {
        this.mUrls = list;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public void setWidth(int i) {
        this.width = i;
    }

    public static ImageModel fromJson(String str) {
        return (ImageModel) GsonProtectorUtils.fromJson(GsonHelper.get(), str, ImageModel.class);
    }

    public static ImageModel genBy(String str) {
        ImageModel imageModel = new ImageModel();
        imageModel.setUrls(Collections.singletonList(str));
        return imageModel;
    }

    public static String toJsonString(ImageModel imageModel) {
        if (imageModel == null) {
            return "";
        }
        return GsonProtectorUtils.toJson(GsonHelper.get(), imageModel);
    }

    @Override // com.bytedance.android.live.api.IImageModel
    @SerializedName(MiPushMessage.KEY_CONTENT)
    public void setContent(IImageModel.IContent iContent) {
        this.content = (Content) ModelUtilsKt.LIZ(Content.class, iContent);
    }

    public static ImageModel fromJson(JSONObject jSONObject) {
        return (ImageModel) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), ImageModel.class);
    }

    public static int hash(Object... objArr) {
        int iHashCode;
        if (objArr == null) {
            return 0;
        }
        int i = 1;
        for (Object obj : objArr) {
            int i2 = i * 31;
            if (obj == null) {
                iHashCode = 0;
            } else {
                iHashCode = obj.hashCode();
            }
            i = i2 + iHashCode;
        }
        return i;
    }

    @Override // com.bytedance.android.live.api.IImageModel
    public boolean equalsOnlyUri(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return equals(this.mUri, ((ImageModel) obj).mUri);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageModel imageModel = (ImageModel) obj;
        if (this.width == imageModel.width && this.height == imageModel.height && equals(this.avgColor, imageModel.avgColor) && equals(this.mUri, imageModel.mUri) && equals(this.mUrls, imageModel.mUrls)) {
            return true;
        }
        return false;
    }

    public ImageModel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        super(IImageModel.class);
        this.mUrls = new ArrayList();
        this.isNinePatch = false;
        this.isResizableImg = false;
        this.mUri = parcel.readString();
        this.mUrls = parcel.createStringArrayList();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.schema = parcel.readString();
        this.imageType = parcel.readInt();
        this.content = (Content) parcel.readParcelable(Content.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isAnimated = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isLoaded = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isMonitored = z3;
        this.isFeedCandidate = parcel.readByte() != 0;
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public ImageModel(String str, List<String> list) {
        super(IImageModel.class);
        new ArrayList();
        this.isNinePatch = false;
        this.isResizableImg = false;
        this.mUri = str;
        this.mUrls = list;
    }

    public static ImageModel genBy(String str, List<String> list) {
        ImageModel imageModel = new ImageModel();
        imageModel.setUri(str);
        imageModel.setUrls(list);
        return imageModel;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mUri);
        parcel.writeStringList(this.mUrls);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.schema);
        parcel.writeInt(this.imageType);
        parcel.writeParcelable(this.content, i);
        parcel.writeByte(this.isAnimated ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isLoaded ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isMonitored ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFeedCandidate ? (byte) 1 : (byte) 0);
    }

    public ImageModel(String str, List<String> list, String str2) {
        super(IImageModel.class);
        new ArrayList();
        this.isNinePatch = false;
        this.isResizableImg = false;
        this.mUri = str;
        this.mUrls = list;
        this.schema = str2;
    }
}
