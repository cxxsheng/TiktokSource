package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477540oRZ {

    @SerializedName("subscribeStreamType")
    public final int LIZ;

    @SerializedName("videoLayout")
    public final String LIZIZ;

    @SerializedName("audioLayout")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1477540oRZ) {
            return CheckNpe.checkEqual(((C1477540oRZ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XplayAnchorCustomServerMergeConfig$XplaySubscribeMixInfo:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1477540oRZ() {
        this(0, "", "");
    }

    public C1477540oRZ(int i, String videoLayout, String audioLayout) {
        Intrinsics.checkNotNullParameter(videoLayout, "videoLayout");
        Intrinsics.checkNotNullParameter(audioLayout, "audioLayout");
        this.LIZ = i;
        this.LIZIZ = videoLayout;
        this.LIZJ = audioLayout;
    }
}
