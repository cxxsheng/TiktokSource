package com.bytedance.android.live.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.api.IFlexImageStruct;
import com.bytedance.android.live.base.model.FlexImageStruct;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.im.FlexImageStruct")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class FlexImageStruct extends FlexModelBase<IFlexImageStruct> implements Parcelable, IFlexImageStruct {
    public static final Parcelable.Creator<FlexImageStruct> CREATOR = new Parcelable.Creator<FlexImageStruct>() { // from class: X.0AFv
        @Override // android.os.Parcelable.Creator
        public final FlexImageStruct[] newArray(int i) {
            return new FlexImageStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FlexImageStruct createFromParcel(Parcel parcel) {
            return new FlexImageStruct(parcel);
        }
    };

    @SerializedName("flex_setting")
    public List<Long> flexSetting;

    @SerializedName("uri")
    public String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<Long> getFlexSetting() {
        return this.flexSetting;
    }

    @Override // com.bytedance.android.live.api.IFlexImageStruct
    public String getUri() {
        return this.uri;
    }

    @Override // com.bytedance.android.live.api.IFlexImageStruct
    public List<String> getUrlList() {
        return this.urlList;
    }

    public FlexImageStruct() {
        super(IFlexImageStruct.class);
    }

    @Override // com.bytedance.android.live.api.IFlexImageStruct
    public void setUrlList(List<String> list) {
        this.urlList = list;
    }

    public FlexImageStruct(Parcel parcel) {
        super(IFlexImageStruct.class);
        this.urlList = parcel.createStringArrayList();
        this.uri = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.flexSetting = arrayList;
        parcel.readList(arrayList, Long.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.urlList);
        parcel.writeString(this.uri);
        parcel.writeList(this.flexSetting);
    }
}
