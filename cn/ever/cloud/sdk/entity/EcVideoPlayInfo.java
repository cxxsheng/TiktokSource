package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EcVideoPlayInfo {
    public final String key;
    public final String primaryUrl;
    public final String secondaryUrl;

    private Object[] getObjects() {
        return new Object[]{this.primaryUrl, this.secondaryUrl, this.key};
    }

    public final EcVideoPlayInfo copy(String primaryUrl, String secondaryUrl, String key) {
        Intrinsics.checkNotNullParameter(primaryUrl, "primaryUrl");
        Intrinsics.checkNotNullParameter(secondaryUrl, "secondaryUrl");
        Intrinsics.checkNotNullParameter(key, "key");
        return new EcVideoPlayInfo(primaryUrl, secondaryUrl, key);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcVideoPlayInfo) {
            return CheckNpe.checkEqual(((EcVideoPlayInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcVideoPlayInfo:%s,%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPrimaryUrl() {
        return this.primaryUrl;
    }

    public final String getSecondaryUrl() {
        return this.secondaryUrl;
    }

    public EcVideoPlayInfo(String primaryUrl, String secondaryUrl, String key) {
        Intrinsics.checkNotNullParameter(primaryUrl, "primaryUrl");
        Intrinsics.checkNotNullParameter(secondaryUrl, "secondaryUrl");
        Intrinsics.checkNotNullParameter(key, "key");
        this.primaryUrl = primaryUrl;
        this.secondaryUrl = secondaryUrl;
        this.key = key;
    }
}
