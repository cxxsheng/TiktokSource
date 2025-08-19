package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EcVideoInfo {
    public final String assetId;
    public final EcVideoPlayInfo p360;
    public final EcVideoPlayInfo p480;
    public final EcVideoPlayInfo p720;
    public final int status;

    private Object[] getObjects() {
        return new Object[]{this.assetId, Integer.valueOf(this.status), this.p360, this.p480, this.p720};
    }

    public final EcVideoInfo copy(String assetId, int i, EcVideoPlayInfo ecVideoPlayInfo, EcVideoPlayInfo ecVideoPlayInfo2, EcVideoPlayInfo ecVideoPlayInfo3) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        return new EcVideoInfo(assetId, i, ecVideoPlayInfo, ecVideoPlayInfo2, ecVideoPlayInfo3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcVideoInfo) {
            return CheckNpe.checkEqual(((EcVideoInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcVideoInfo:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final EcVideoPlayInfo getP360() {
        return this.p360;
    }

    public final EcVideoPlayInfo getP480() {
        return this.p480;
    }

    public final EcVideoPlayInfo getP720() {
        return this.p720;
    }

    public final int getStatus() {
        return this.status;
    }

    public EcVideoInfo(String assetId, int i, EcVideoPlayInfo ecVideoPlayInfo, EcVideoPlayInfo ecVideoPlayInfo2, EcVideoPlayInfo ecVideoPlayInfo3) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.assetId = assetId;
        this.status = i;
        this.p360 = ecVideoPlayInfo;
        this.p480 = ecVideoPlayInfo2;
        this.p720 = ecVideoPlayInfo3;
    }
}
