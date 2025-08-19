package com.bytedance.android.gamecp.download.api.clean;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.api.clean.CleanType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class CleanType extends BaseCleanGroup {
    public static final Parcelable.Creator<CleanType> CREATOR = new Parcelable.Creator<CleanType>() { // from class: X.0Fkl
        @Override // android.os.Parcelable.Creator
        public final CleanType[] newArray(int i) {
            return new CleanType[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CleanType createFromParcel(Parcel parcel) {
            return new CleanType(parcel);
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final int f5490m;
    public final Map<String, CleanAppCache> n;

    public CleanType() {
        this.n = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CleanType(Parcel parcel) {
        super(parcel);
        this.n = new HashMap();
        this.f5490m = parcel.readInt();
        int i = parcel.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            this.n.put(parcel.readString(), parcel.readParcelable(CleanAppCache.class.getClassLoader()));
        }
    }

    @Override // com.bytedance.android.gamecp.download.api.clean.BaseCleanGroup, com.bytedance.android.gamecp.download.api.clean.CleanFolder, com.bytedance.android.gamecp.download.api.clean.CleanFile, com.bytedance.android.gamecp.download.api.clean.BaseCleanItem, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f5490m);
        parcel.writeInt(((HashMap) this.n).size());
        for (Map.Entry entry : ((HashMap) this.n).entrySet()) {
            try {
                String str = (String) entry.getKey();
                CleanAppCache cleanAppCache = (CleanAppCache) entry.getValue();
                parcel.writeString(str);
                parcel.writeParcelable(cleanAppCache, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.cle.CleanType", "writeToParcel", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
