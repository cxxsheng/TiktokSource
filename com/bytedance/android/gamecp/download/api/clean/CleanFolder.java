package com.bytedance.android.gamecp.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.gamecp.download.api.clean.CleanFolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class CleanFolder extends CleanFile {
    public static final Parcelable.Creator<CleanFolder> CREATOR = new Parcelable.Creator<CleanFolder>() { // from class: X.0Fko
        @Override // android.os.Parcelable.Creator
        public final CleanFolder[] newArray(int i) {
            return new CleanFolder[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CleanFolder createFromParcel(Parcel parcel) {
            return new CleanFolder(parcel);
        }
    };
    public final String i;
    public final Map<String, CleanFile> j;
    public final boolean k;

    @Override // com.bytedance.android.gamecp.download.api.clean.CleanFile
    public String LIZ() {
        return "clean_folder";
    }

    @Override // com.bytedance.android.gamecp.download.api.clean.CleanFile, com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CleanFolder() {
        new ArrayList();
        this.j = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CleanFolder(Parcel parcel) {
        Parcelable parcelable;
        super(parcel);
        new ArrayList();
        this.j = new HashMap();
        this.i = parcel.readString();
        this.k = parcel.readInt() == 1;
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            if ("apk_clean_file".equals(string2)) {
                parcelable = parcel.readParcelable(ApkCleanFile.class.getClassLoader());
            } else if ("clean_app_cache".equals(string2)) {
                parcelable = parcel.readParcelable(CleanAppCache.class.getClassLoader());
            } else if ("clean_folder".equals(string2)) {
                parcelable = parcel.readParcelable(CleanFolder.class.getClassLoader());
            } else {
                parcelable = parcel.readParcelable(CleanFile.class.getClassLoader());
            }
            this.j.put(string, parcelable);
        }
    }

    @Override // com.bytedance.android.gamecp.download.api.clean.CleanFile, com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.i);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(((HashMap) this.j).size());
        for (Map.Entry entry : ((HashMap) this.j).entrySet()) {
            String str = (String) entry.getKey();
            CleanFile cleanFile = (CleanFile) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(cleanFile.LIZ());
            parcel.writeParcelable(cleanFile, 0);
        }
    }
}
