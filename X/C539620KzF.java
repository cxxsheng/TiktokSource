package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539620KzF {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C539620KzF)) {
            return false;
        }
        C539620KzF c539620KzF = (C539620KzF) obj;
        return Intrinsics.areEqual(this.LIZ, c539620KzF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c539620KzF.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarUploadParam(avatarFilePath=");
        sb.append(this.LIZ);
        sb.append(", avatarSecureFrameFilePath=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C539620KzF(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
