package com.bytedance.android.gamecp.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.gamecp.download.api.clean.CleanAppCache;

/* loaded from: classes2.dex */
public class CleanAppCache extends BaseCleanGroup {
    public static final Parcelable.Creator<CleanAppCache> CREATOR = new Parcelable.Creator<CleanAppCache>() { // from class: X.0Fkm
        @Override // android.os.Parcelable.Creator
        public final CleanAppCache[] newArray(int i) {
            return new CleanAppCache[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CleanAppCache createFromParcel(Parcel parcel) {
            return new CleanAppCache(parcel);
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final String f5489m;

    @Override // com.bytedance.android.gamecp.download.api.clean.CleanFolder, com.bytedance.android.gamecp.download.api.clean.CleanFile
    public final String LIZ() {
        return "clean_app_cache";
    }

    @Override // com.bytedance.android.gamecp.download.api.clean.BaseCleanGroup, com.bytedance.android.gamecp.download.api.clean.CleanFolder, com.bytedance.android.gamecp.download.api.clean.CleanFile, com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public CleanAppCache() {
    }

    public CleanAppCache(Parcel parcel) {
        this.f5489m = parcel.readString();
    }

    @Override // com.bytedance.android.gamecp.download.api.clean.BaseCleanGroup, com.bytedance.android.gamecp.download.api.clean.CleanFolder, com.bytedance.android.gamecp.download.api.clean.CleanFile, com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5489m);
    }
}
