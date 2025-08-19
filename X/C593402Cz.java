package X;

import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;

/* renamed from: X.02Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C593402Cz implements IBaseBundleVersionInfo {
    public static final /* synthetic */ int LJ = 0;
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL = "";

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public final long getDownloadFinishTime() {
        return 0L;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public final long getDownloadStartTime() {
        return 0L;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public final boolean isUrgent() {
        return false;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public final String getAnnieUpdateVersionStr() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public final String getExternalVersionStr() {
        return this.LIZJ;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public final long getUpdateVersionInt() {
        return this.LIZ;
    }

    @Override // com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo
    public final String getUpdateVersionStr() {
        return this.LIZIZ;
    }

    public C593402Cz(long j, String str, String str2) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
