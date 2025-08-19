package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ePH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091720ePH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1091720ePH)) {
            return false;
        }
        C1091720ePH c1091720ePH = (C1091720ePH) obj;
        return Intrinsics.areEqual(this.LIZ, c1091720ePH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1091720ePH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1091720ePH.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneIdentifier(eventType=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", actionPage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1091720ePH(FeedParam feedParam) {
        String eventType;
        String tabName;
        if (feedParam != null) {
            eventType = feedParam.getEventType();
            tabName = feedParam.getTabName();
        } else {
            eventType = null;
            tabName = null;
        }
        this(eventType, tabName, null);
    }

    public C1091720ePH(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
