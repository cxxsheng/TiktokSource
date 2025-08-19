package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Az7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201461Az7 {

    @SerializedName("old_foreground_api")
    public final C963240b43 LIZ;

    @SerializedName("old_notification_style")
    public final C963240b43 LIZIZ;

    @SerializedName("old_notification_intent")
    public final C963240b43 LIZJ;

    @SerializedName("use_notification_large_icon")
    public final C963240b43 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2201461Az7)) {
            return false;
        }
        C2201461Az7 c2201461Az7 = (C2201461Az7) obj;
        return Intrinsics.areEqual(this.LIZ, c2201461Az7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2201461Az7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2201461Az7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2201461Az7.LIZLLL);
    }

    public final int hashCode() {
        C963240b43 c963240b43 = this.LIZ;
        int iHashCode = (c963240b43 == null ? 0 : c963240b43.hashCode()) * 31;
        C963240b43 c963240b432 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c963240b432 == null ? 0 : c963240b432.hashCode())) * 31;
        C963240b43 c963240b433 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c963240b433 == null ? 0 : c963240b433.hashCode())) * 31;
        C963240b43 c963240b434 = this.LIZLLL;
        return iHashCode3 + (c963240b434 != null ? c963240b434.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Target34DeviceConfig(ruleOldForegroundApi=");
        sb.append(this.LIZ);
        sb.append(", ruleOldNotificationStyle=");
        sb.append(this.LIZIZ);
        sb.append(", ruleOldNotificationIntent=");
        sb.append(this.LIZJ);
        sb.append(", ruleUseNotificationLargeIcon=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C963240b43 LIZ() {
        return this.LIZ;
    }

    public final C963240b43 LIZIZ() {
        return this.LIZJ;
    }

    public final C963240b43 LIZJ() {
        return this.LIZIZ;
    }

    public final C963240b43 LIZLLL() {
        return this.LIZLLL;
    }

    public C2201461Az7() {
        this(null, null, null, null);
    }

    public C2201461Az7(C963240b43 c963240b43, C963240b43 c963240b432, C963240b43 c963240b433, C963240b43 c963240b434) {
        this.LIZ = c963240b43;
        this.LIZIZ = c963240b432;
        this.LIZJ = c963240b433;
        this.LIZLLL = c963240b434;
    }
}
