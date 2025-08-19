package com.aweme.im.platform.host.model.memories;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class IMMemoriesThemeVideoServerInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<IMMemoriesThemeVideoServerInfo> CREATOR = new C445510HSg(IMMemoriesThemeVideoServerInfo.class);

    @SerializedName("material_id_list")
    public List<String> assetIDs;

    @SerializedName("id")
    public String id;

    @SerializedName("music_id")
    public String musicID;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("tag_id")
    public String tagID;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeStringList(this.assetIDs);
        parcel.writeString(this.tagID);
        parcel.writeString(this.musicID);
    }

    public IMMemoriesThemeVideoServerInfo() {
    }

    public final List<String> getAssetIDs() {
        return this.assetIDs;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMusicID() {
        return this.musicID;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTagID() {
        return this.tagID;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode;
        List<String> list = this.assetIDs;
        int iHashCode2 = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            iHashCode = 0;
            while (it.hasNext()) {
                iHashCode = (iHashCode * 31) + ((String) it.next()).hashCode();
            }
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.id;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return i + iHashCode2;
    }

    public final void setAssetIDs(List<String> list) {
        this.assetIDs = list;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMusicID(String str) {
        this.musicID = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTagID(String str) {
        this.tagID = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public IMMemoriesThemeVideoServerInfo(Parcel parcel) {
        this.id = parcel.readString();
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.assetIDs = parcel.createStringArrayList();
        this.tagID = parcel.readString();
        this.musicID = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IMMemoriesThemeVideoServerInfo)) {
            return false;
        }
        IMMemoriesThemeVideoServerInfo iMMemoriesThemeVideoServerInfo = (IMMemoriesThemeVideoServerInfo) obj;
        if (!LIZ(this.id, iMMemoriesThemeVideoServerInfo.id) || !LIZ(this.title, iMMemoriesThemeVideoServerInfo.title) || !LIZ(this.subTitle, iMMemoriesThemeVideoServerInfo.subTitle)) {
            return false;
        }
        List<String> list = iMMemoriesThemeVideoServerInfo.assetIDs;
        List<String> list2 = this.assetIDs;
        if (list != null && !list.isEmpty()) {
            return !list.isEmpty() ? false : false;
        }
        if (list2 != null && !list2.isEmpty()) {
            if (list == null) {
                return false;
            }
            if (!list.isEmpty() || list2 == null || list2.isEmpty() || list2.size() != list.size()) {
                return false;
            }
            int i = 0;
            for (Object obj2 : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (!Intrinsics.areEqual(obj2, list.get(i))) {
                    return false;
                }
                i = i2;
            }
        }
        if (!LIZ(this.tagID, iMMemoriesThemeVideoServerInfo.tagID) || !LIZ(this.musicID, iMMemoriesThemeVideoServerInfo.musicID)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str, String str2) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }
}
