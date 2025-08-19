package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614870s14 extends ActivityTopBannerViewIntent {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1614870s14)) {
            return false;
        }
        C1614870s14 c1614870s14 = (C1614870s14) obj;
        return Intrinsics.areEqual(this.LIZ, c1614870s14.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1614870s14.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadUrlViewIntent(originUrl=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1614870s14(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
