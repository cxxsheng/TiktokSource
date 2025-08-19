package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.033D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033D {

    @SerializedName("bundle_blacklist")
    public final Map<String, Integer> LIZ;

    @SerializedName("channel_blacklist")
    public final Map<String, Integer> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C033D) {
            return CheckNpe.checkEqual(((C033D) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAsyncRenderBlacklist$SearchAsyncRenderBlacklistConfig:%s,%s", LIZJ());
    }

    public final Map<String, Integer> LIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C033D() {
        this(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public C033D(Map<String, Integer> bundleBlacklist, Map<String, Integer> channelBlacklist) {
        Intrinsics.checkNotNullParameter(bundleBlacklist, "bundleBlacklist");
        Intrinsics.checkNotNullParameter(channelBlacklist, "channelBlacklist");
        this.LIZ = bundleBlacklist;
        this.LIZIZ = channelBlacklist;
    }
}
