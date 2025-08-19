package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.155y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205067155y {

    @SerializedName("toast_config")
    public final ImSecurityInterventionConfig LIZ;

    @SerializedName("biz_scene")
    public final String LIZIZ;

    @SerializedName("toast_code")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C205067155y)) {
            return false;
        }
        C205067155y c205067155y = (C205067155y) obj;
        return Intrinsics.areEqual(this.LIZ, c205067155y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c205067155y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c205067155y.LIZJ);
    }

    public final int hashCode() {
        ImSecurityInterventionConfig imSecurityInterventionConfig = this.LIZ;
        int iHashCode = (imSecurityInterventionConfig == null ? 0 : imSecurityInterventionConfig.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSecurityInterventionConfigWrapper(config=");
        sb.append(this.LIZ);
        sb.append(", bizScene=");
        sb.append(this.LIZIZ);
        sb.append(", interventionCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final ImSecurityInterventionConfig LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C205067155y() {
        this(null, null, null);
    }

    public C205067155y(ImSecurityInterventionConfig imSecurityInterventionConfig, String str, String str2) {
        this.LIZ = imSecurityInterventionConfig;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
